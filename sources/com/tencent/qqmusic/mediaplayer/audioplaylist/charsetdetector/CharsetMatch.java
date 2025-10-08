package com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;

/* loaded from: classes11.dex */
public class CharsetMatch implements Comparable<CharsetMatch> {
    private String fCharsetName;
    private int fConfidence;
    private InputStream fInputStream;
    private String fLang;
    private byte[] fRawInput;
    private int fRawLength;

    public CharsetMatch(CharsetDetector charsetDetector, CharsetRecognizer charsetRecognizer, int i16) {
        this.fRawInput = null;
        this.fInputStream = null;
        this.fConfidence = i16;
        InputStream inputStream = charsetDetector.fInputStream;
        if (inputStream == null) {
            this.fRawInput = charsetDetector.fRawInput;
            this.fRawLength = charsetDetector.fRawLength;
        }
        this.fInputStream = inputStream;
        this.fCharsetName = charsetRecognizer.getName();
        this.fLang = charsetRecognizer.getLanguage();
    }

    public int getConfidence() {
        return this.fConfidence;
    }

    public String getLanguage() {
        return this.fLang;
    }

    public String getName() {
        return this.fCharsetName;
    }

    public Reader getReader() throws IOException {
        InputStream byteArrayInputStream = this.fInputStream;
        if (byteArrayInputStream == null) {
            byteArrayInputStream = new ByteArrayInputStream(this.fRawInput, 0, this.fRawLength);
        }
        try {
            byteArrayInputStream.reset();
            return new InputStreamReader(byteArrayInputStream, getName());
        } catch (IOException unused) {
            return null;
        }
    }

    public String getString() {
        return getString(-1);
    }

    @Override // java.lang.Comparable
    public int compareTo(CharsetMatch charsetMatch) {
        int i16 = this.fConfidence;
        int i17 = charsetMatch.fConfidence;
        if (i16 > i17) {
            return 1;
        }
        return i16 < i17 ? -1 : 0;
    }

    public String getString(int i16) throws IOException {
        if (this.fInputStream == null) {
            String name = getName();
            int iIndexOf = name.indexOf(name.indexOf("_rtl") < 0 ? "_ltr" : "_rtl");
            if (iIndexOf > 0) {
                name = name.substring(0, iIndexOf);
            }
            return new String(this.fRawInput, name);
        }
        StringBuilder sb6 = new StringBuilder();
        char[] cArr = new char[1024];
        Reader reader = getReader();
        if (i16 < 0) {
            i16 = Integer.MAX_VALUE;
        }
        while (true) {
            int i17 = reader.read(cArr, 0, Math.min(i16, 1024));
            if (i17 < 0) {
                reader.close();
                return sb6.toString();
            }
            sb6.append(cArr, 0, i17);
            i16 -= i17;
        }
    }

    public CharsetMatch(CharsetDetector charsetDetector, CharsetRecognizer charsetRecognizer, int i16, String str, String str2) {
        this.fRawInput = null;
        this.fInputStream = null;
        this.fConfidence = i16;
        InputStream inputStream = charsetDetector.fInputStream;
        if (inputStream == null) {
            this.fRawInput = charsetDetector.fRawInput;
            this.fRawLength = charsetDetector.fRawLength;
        }
        this.fInputStream = inputStream;
        this.fCharsetName = str;
        this.fLang = str2;
    }
}
