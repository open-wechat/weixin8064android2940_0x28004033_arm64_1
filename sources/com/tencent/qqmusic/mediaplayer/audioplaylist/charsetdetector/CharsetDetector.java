package com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector;

import com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecog_2022;
import com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecog_Unicode;
import com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecog_mbcs;
import com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecog_sbcs;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes15.dex */
public class CharsetDetector {
    private static final List<CSRecognizerInfo> ALL_CS_RECOGNIZERS;
    private static final int kBufSize = 8000;
    String fDeclaredEncoding;
    private boolean[] fEnabledRecognizers;
    int fInputLen;
    InputStream fInputStream;
    byte[] fRawInput;
    int fRawLength;
    byte[] fInputBytes = new byte[8000];
    short[] fByteStats = new short[256];
    boolean fC1Bytes = false;
    private boolean fStripTags = false;

    public static class CSRecognizerInfo {
        boolean isDefaultEnabled;
        CharsetRecognizer recognizer;

        public CSRecognizerInfo(CharsetRecognizer charsetRecognizer, boolean z16) {
            this.recognizer = charsetRecognizer;
            this.isDefaultEnabled = z16;
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CSRecognizerInfo(new CharsetRecog_UTF8(), true));
        arrayList.add(new CSRecognizerInfo(new CharsetRecog_Unicode.CharsetRecog_UTF_16_BE(), true));
        arrayList.add(new CSRecognizerInfo(new CharsetRecog_Unicode.CharsetRecog_UTF_16_LE(), true));
        arrayList.add(new CSRecognizerInfo(new CharsetRecog_Unicode.CharsetRecog_UTF_32_BE(), true));
        arrayList.add(new CSRecognizerInfo(new CharsetRecog_Unicode.CharsetRecog_UTF_32_LE(), true));
        arrayList.add(new CSRecognizerInfo(new CharsetRecog_mbcs.CharsetRecog_sjis(), true));
        arrayList.add(new CSRecognizerInfo(new CharsetRecog_2022.CharsetRecog_2022JP(), true));
        arrayList.add(new CSRecognizerInfo(new CharsetRecog_2022.CharsetRecog_2022CN(), true));
        arrayList.add(new CSRecognizerInfo(new CharsetRecog_2022.CharsetRecog_2022KR(), true));
        arrayList.add(new CSRecognizerInfo(new CharsetRecog_mbcs.CharsetRecog_gb_18030(), true));
        arrayList.add(new CSRecognizerInfo(new CharsetRecog_mbcs.CharsetRecog_euc.CharsetRecog_euc_jp(), true));
        arrayList.add(new CSRecognizerInfo(new CharsetRecog_mbcs.CharsetRecog_euc.CharsetRecog_euc_kr(), true));
        arrayList.add(new CSRecognizerInfo(new CharsetRecog_mbcs.CharsetRecog_big5(), true));
        arrayList.add(new CSRecognizerInfo(new CharsetRecog_sbcs.CharsetRecog_8859_1(), true));
        arrayList.add(new CSRecognizerInfo(new CharsetRecog_sbcs.CharsetRecog_8859_2(), true));
        arrayList.add(new CSRecognizerInfo(new CharsetRecog_sbcs.CharsetRecog_8859_5_ru(), true));
        arrayList.add(new CSRecognizerInfo(new CharsetRecog_sbcs.CharsetRecog_8859_6_ar(), true));
        arrayList.add(new CSRecognizerInfo(new CharsetRecog_sbcs.CharsetRecog_8859_7_el(), true));
        arrayList.add(new CSRecognizerInfo(new CharsetRecog_sbcs.CharsetRecog_8859_8_I_he(), true));
        arrayList.add(new CSRecognizerInfo(new CharsetRecog_sbcs.CharsetRecog_8859_8_he(), true));
        arrayList.add(new CSRecognizerInfo(new CharsetRecog_sbcs.CharsetRecog_windows_1251(), true));
        arrayList.add(new CSRecognizerInfo(new CharsetRecog_sbcs.CharsetRecog_windows_1256(), true));
        arrayList.add(new CSRecognizerInfo(new CharsetRecog_sbcs.CharsetRecog_KOI8_R(), true));
        arrayList.add(new CSRecognizerInfo(new CharsetRecog_sbcs.CharsetRecog_8859_9_tr(), true));
        arrayList.add(new CSRecognizerInfo(new CharsetRecog_sbcs.CharsetRecog_IBM424_he_rtl(), false));
        arrayList.add(new CSRecognizerInfo(new CharsetRecog_sbcs.CharsetRecog_IBM424_he_ltr(), false));
        arrayList.add(new CSRecognizerInfo(new CharsetRecog_sbcs.CharsetRecog_IBM420_ar_rtl(), false));
        arrayList.add(new CSRecognizerInfo(new CharsetRecog_sbcs.CharsetRecog_IBM420_ar_ltr(), false));
        ALL_CS_RECOGNIZERS = Collections.unmodifiableList(arrayList);
    }

    private void MungeInput() {
        int i16;
        int i17;
        if (this.fStripTags) {
            int i18 = 0;
            i16 = 0;
            i17 = 0;
            boolean z16 = false;
            for (int i19 = 0; i19 < this.fRawLength; i19++) {
                byte[] bArr = this.fInputBytes;
                if (i18 >= bArr.length) {
                    break;
                }
                byte b16 = this.fRawInput[i19];
                if (b16 == 60) {
                    if (z16) {
                        i17++;
                    }
                    i16++;
                    z16 = true;
                }
                if (!z16) {
                    bArr[i18] = b16;
                    i18++;
                }
                if (b16 == 62) {
                    z16 = false;
                }
            }
            this.fInputLen = i18;
        } else {
            i16 = 0;
            i17 = 0;
        }
        if (i16 < 5 || i16 / 5 < i17 || (this.fInputLen < 100 && this.fRawLength > 600)) {
            int i26 = this.fRawLength;
            if (i26 > 8000) {
                i26 = 8000;
            }
            int i27 = 0;
            while (i27 < i26) {
                this.fInputBytes[i27] = this.fRawInput[i27];
                i27++;
            }
            this.fInputLen = i27;
        }
        Arrays.fill(this.fByteStats, (short) 0);
        for (int i28 = 0; i28 < this.fInputLen; i28++) {
            int i29 = this.fInputBytes[i28] & 255;
            short[] sArr = this.fByteStats;
            sArr[i29] = (short) (sArr[i29] + 1);
        }
        this.fC1Bytes = false;
        for (int i36 = 128; i36 <= 159; i36++) {
            if (this.fByteStats[i36] != 0) {
                this.fC1Bytes = true;
                return;
            }
        }
    }

    public static String[] getAllDetectableCharsets() {
        int size = ALL_CS_RECOGNIZERS.size();
        String[] strArr = new String[size];
        for (int i16 = 0; i16 < size; i16++) {
            strArr[i16] = ALL_CS_RECOGNIZERS.get(i16).recognizer.getName();
        }
        return strArr;
    }

    public CharsetMatch detect() {
        CharsetMatch[] charsetMatchArrDetectAll = detectAll();
        if (charsetMatchArrDetectAll == null || charsetMatchArrDetectAll.length == 0) {
            return null;
        }
        return charsetMatchArrDetectAll[0];
    }

    public CharsetMatch[] detectAll() {
        CharsetMatch charsetMatchMatch;
        ArrayList arrayList = new ArrayList();
        MungeInput();
        int i16 = 0;
        while (true) {
            List<CSRecognizerInfo> list = ALL_CS_RECOGNIZERS;
            if (i16 >= list.size()) {
                Collections.sort(arrayList);
                Collections.reverse(arrayList);
                return (CharsetMatch[]) arrayList.toArray(new CharsetMatch[arrayList.size()]);
            }
            CSRecognizerInfo cSRecognizerInfo = list.get(i16);
            boolean[] zArr = this.fEnabledRecognizers;
            if ((zArr != null ? zArr[i16] : cSRecognizerInfo.isDefaultEnabled) && (charsetMatchMatch = cSRecognizerInfo.recognizer.match(this)) != null) {
                arrayList.add(charsetMatchMatch);
            }
            i16++;
        }
    }

    public boolean enableInputFilter(boolean z16) {
        boolean z17 = this.fStripTags;
        this.fStripTags = z16;
        return z17;
    }

    @Deprecated
    public String[] getDetectableCharsets() {
        ArrayList arrayList = new ArrayList(ALL_CS_RECOGNIZERS.size());
        int i16 = 0;
        while (true) {
            List<CSRecognizerInfo> list = ALL_CS_RECOGNIZERS;
            if (i16 >= list.size()) {
                return (String[]) arrayList.toArray(new String[arrayList.size()]);
            }
            CSRecognizerInfo cSRecognizerInfo = list.get(i16);
            boolean[] zArr = this.fEnabledRecognizers;
            if (zArr == null ? cSRecognizerInfo.isDefaultEnabled : zArr[i16]) {
                arrayList.add(cSRecognizerInfo.recognizer.getName());
            }
            i16++;
        }
    }

    public Reader getReader(InputStream inputStream, String str) {
        this.fDeclaredEncoding = str;
        try {
            setText(inputStream);
            CharsetMatch charsetMatchDetect = detect();
            if (charsetMatchDetect == null) {
                return null;
            }
            return charsetMatchDetect.getReader();
        } catch (IOException unused) {
            return null;
        }
    }

    public String getString(byte[] bArr, String str) {
        this.fDeclaredEncoding = str;
        try {
            setText(bArr);
            CharsetMatch charsetMatchDetect = detect();
            if (charsetMatchDetect == null) {
                return null;
            }
            return charsetMatchDetect.getString(-1);
        } catch (IOException unused) {
            return null;
        }
    }

    public boolean inputFilterEnabled() {
        return this.fStripTags;
    }

    public CharsetDetector setDeclaredEncoding(String str) {
        this.fDeclaredEncoding = str;
        return this;
    }

    @Deprecated
    public CharsetDetector setDetectableCharset(String str, boolean z16) {
        List<CSRecognizerInfo> list;
        boolean z17;
        int i16 = 0;
        int i17 = 0;
        while (true) {
            list = ALL_CS_RECOGNIZERS;
            if (i17 >= list.size()) {
                i17 = -1;
                break;
            }
            CSRecognizerInfo cSRecognizerInfo = list.get(i17);
            if (!cSRecognizerInfo.recognizer.getName().equals(str)) {
                i17++;
            } else if (cSRecognizerInfo.isDefaultEnabled == z16) {
                z17 = true;
            }
        }
        z17 = false;
        if (i17 < 0) {
            throw new IllegalArgumentException("Invalid encoding: \"" + str + "\"");
        }
        if (this.fEnabledRecognizers == null && !z17) {
            this.fEnabledRecognizers = new boolean[list.size()];
            while (true) {
                List<CSRecognizerInfo> list2 = ALL_CS_RECOGNIZERS;
                if (i16 >= list2.size()) {
                    break;
                }
                this.fEnabledRecognizers[i16] = list2.get(i16).isDefaultEnabled;
                i16++;
            }
        }
        boolean[] zArr = this.fEnabledRecognizers;
        if (zArr != null) {
            zArr[i17] = z16;
        }
        return this;
    }

    public CharsetDetector setText(byte[] bArr) {
        this.fRawInput = bArr;
        this.fRawLength = bArr.length;
        return this;
    }

    public CharsetDetector setText(InputStream inputStream) throws IOException {
        this.fInputStream = inputStream;
        int i16 = 8000;
        inputStream.mark(8000);
        this.fRawInput = new byte[8000];
        this.fRawLength = 0;
        while (i16 > 0) {
            int i17 = this.fInputStream.read(this.fRawInput, this.fRawLength, i16);
            if (i17 <= 0) {
                break;
            }
            this.fRawLength += i17;
            i16 -= i17;
        }
        this.fInputStream.reset();
        return this;
    }
}
