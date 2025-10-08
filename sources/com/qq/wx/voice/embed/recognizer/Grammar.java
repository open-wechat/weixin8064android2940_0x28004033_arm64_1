package com.qq.wx.voice.embed.recognizer;

import android.content.Context;
import com.tencent.cso.CsoLoader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import mb.a;
import mb.e;
import mb.h;
import org.chromium.net.NetError;

/* loaded from: classes11.dex */
public class Grammar {
    public static String mData;
    public static String mDataPath;
    public static String mSo;

    /* renamed from: b, reason: collision with root package name */
    private a f27439b = new a();

    /* renamed from: c, reason: collision with root package name */
    private boolean f27440c = false;

    /* renamed from: d, reason: collision with root package name */
    private boolean f27441d = false;

    /* renamed from: e, reason: collision with root package name */
    private ArrayList f27442e = null;

    /* renamed from: a, reason: collision with root package name */
    private h f27438a = new h();

    private String a() {
        for (int i16 = 0; i16 < this.f27442e.size(); i16++) {
            ((e) this.f27442e.get(i16)).f303724d = a(((e) this.f27442e.get(i16)).f303721a);
            ((e) this.f27442e.get(i16)).f303725e = a(((e) this.f27442e.get(i16)).f303722b);
            ((e) this.f27442e.get(i16)).f303726f = a(((e) this.f27442e.get(i16)).f303723c);
        }
        StringBuffer stringBuffer = new StringBuffer("");
        for (int i17 = 0; i17 < this.f27442e.size(); i17++) {
            String str = ((e) this.f27442e.get(i17)).f303724d;
            if (!str.isEmpty()) {
                if (stringBuffer.length() > 0) {
                    stringBuffer.append("\n");
                }
                stringBuffer.append(str);
            }
            String str2 = ((e) this.f27442e.get(i17)).f303725e;
            if (!str2.isEmpty()) {
                if (stringBuffer.length() > 0) {
                    stringBuffer.append("\n");
                }
                stringBuffer.append(str2);
            }
            String str3 = ((e) this.f27442e.get(i17)).f303726f;
            if (!str3.isEmpty()) {
                if (stringBuffer.length() > 0) {
                    stringBuffer.append("\n");
                }
                stringBuffer.append(str3);
            }
        }
        return stringBuffer.toString();
    }

    public int begin() {
        return GrammarNative.begin();
    }

    public int checkFiles(Context context, String str, String str2, String str3) throws Throwable {
        int i16;
        int i17;
        String strC;
        if (this.f27440c) {
            return 0;
        }
        if (context == null || str == null || str2 == null || str3 == null) {
            return NetError.ERR_INVALID_REDIRECT;
        }
        h hVar = this.f27438a;
        if (hVar.f303733a) {
            i16 = 0;
        } else if (!h.a("libwxvoiceembed.so", "/vendor/lib/")) {
            i16 = -201;
        } else if (h.a("libwxvoiceembed.bin", "/vendor/lib/")) {
            try {
            } catch (FileNotFoundException unused) {
            }
            if (h.b(h.c("libwxvoiceembed.so", "/vendor/lib/"), str2.split(";"))) {
                try {
                    if (h.b(h.c("libwxvoiceembed.bin", "/vendor/lib/"), str3.split(";"))) {
                        hVar.f303734b = "/vendor/lib/";
                        hVar.f303733a = true;
                        i16 = 0;
                    }
                } catch (FileNotFoundException unused2) {
                }
                i16 = -204;
            } else {
                i16 = -203;
            }
        } else {
            i16 = -202;
        }
        if (i16 < 0) {
            h hVar2 = this.f27438a;
            if (hVar2.f303733a) {
                i17 = 0;
            } else if (!h.a("libwxvoiceembed.so", str)) {
                i17 = -201;
            } else if (h.a("libwxvoiceembed.bin", str)) {
                String strConcat = String.valueOf(context.getFilesDir().getAbsolutePath()).concat("/NamesSearch/");
                File file = new File(strConcat);
                if (!file.exists()) {
                    file.mkdirs();
                }
                if (!h.a("libwxvoiceembed.so", strConcat)) {
                    h.d("libwxvoiceembed.so", str, strConcat);
                }
                if (!h.a("libwxvoiceembed.bin", strConcat)) {
                    h.d("libwxvoiceembed.bin", str, strConcat);
                }
                try {
                    strC = h.c("libwxvoiceembed.so", strConcat);
                    if (strC.compareTo(h.c("libwxvoiceembed.so", str)) != 0) {
                        h.d("libwxvoiceembed.so", str, strConcat);
                    }
                } catch (FileNotFoundException unused3) {
                }
                if (h.b(strC, str2.split(";"))) {
                    try {
                        String strC2 = h.c("libwxvoiceembed.bin", strConcat);
                        if (strC2.compareTo(h.c("libwxvoiceembed.bin", str)) != 0) {
                            h.d("libwxvoiceembed.bin", str, strConcat);
                        }
                        if (h.b(strC2, str3.split(";"))) {
                            hVar2.f303734b = strConcat;
                            hVar2.f303733a = true;
                            i17 = 0;
                        }
                    } catch (FileNotFoundException unused4) {
                    }
                    i17 = -204;
                } else {
                    i17 = -203;
                }
            } else {
                i17 = -202;
            }
        } else {
            i17 = i16;
        }
        if (i17 < 0) {
            return i17;
        }
        mDataPath = this.f27438a.f303734b;
        mData = "libwxvoiceembed.bin";
        mSo = "libwxvoiceembed.so";
        this.f27440c = true;
        return 0;
    }

    public int end() {
        return GrammarNative.end();
    }

    public int getResult(a aVar) {
        int result = GrammarNative.getResult(this);
        if (result < 0) {
            return result;
        }
        a aVar2 = this.f27439b;
        aVar.f303717a = aVar2.f303717a;
        if (aVar2.f303718b == null) {
            aVar.f303718b = null;
            return 0;
        }
        for (int i16 = 0; i16 < this.f27442e.size(); i16++) {
            if (((e) this.f27442e.get(i16)).f303724d.compareTo(this.f27439b.f303718b) == 0 || ((e) this.f27442e.get(i16)).f303725e.compareTo(this.f27439b.f303718b) == 0 || ((e) this.f27442e.get(i16)).f303726f.compareTo(this.f27439b.f303718b) == 0) {
                aVar.f303718b = ((e) this.f27442e.get(i16)).f303721a;
                break;
            }
        }
        return 0;
    }

    public int init(ArrayList arrayList) {
        if (this.f27441d) {
            return 0;
        }
        if (arrayList == null) {
            return NetError.ERR_INVALID_REDIRECT;
        }
        try {
            CsoLoader.g(String.valueOf(mDataPath) + "/" + mSo);
            this.f27442e = arrayList;
            try {
                if (GrammarNative.init(mDataPath.getBytes(), mData.getBytes(), a().toString().getBytes("GBK")) < 0) {
                    return -101;
                }
                this.f27441d = true;
                return 0;
            } catch (UnsupportedEncodingException unused) {
                return -101;
            }
        } catch (Exception unused2) {
            return -205;
        }
    }

    public void onGetResult(int i16, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        try {
            if (bArr != null) {
                this.f27439b.f303717a = new String(bArr, "GBK");
            } else {
                this.f27439b.f303717a = null;
            }
            if (bArr3 == null) {
                this.f27439b.f303718b = null;
            } else {
                this.f27439b.f303718b = new String(bArr3, "GBK");
            }
        } catch (UnsupportedEncodingException unused) {
        }
    }

    public int recognize(byte[] bArr, int i16) {
        return GrammarNative.recognize(bArr, i16);
    }

    public int update(ArrayList arrayList) {
        if (arrayList == null) {
            return NetError.ERR_INVALID_REDIRECT;
        }
        this.f27442e = arrayList;
        try {
            return GrammarNative.update(a().getBytes("GBK")) < 0 ? -106 : 0;
        } catch (UnsupportedEncodingException unused) {
            return -106;
        }
    }

    private static String a(String str) {
        return new String(str).replaceAll("[^(a-zA-Z0-9\\u4e00-\\u9fa5)]", "").replaceAll("0", "\u96f6").replaceAll("1", "\u4e00").replaceAll("2", "\u4e8c").replaceAll("3", "\u4e09").replaceAll("4", "\u56db").replaceAll("5", "\u4e94").replaceAll("6", "\u516d").replaceAll("7", "\u4e03").replaceAll("8", "\u516b").replaceAll("9", "\u4e5d");
    }
}
