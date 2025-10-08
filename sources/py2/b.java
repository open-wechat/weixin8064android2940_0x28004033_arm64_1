package py2;

import android.graphics.BitmapFactory;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public String f331849a;

    /* renamed from: b, reason: collision with root package name */
    public String f331850b;

    /* renamed from: c, reason: collision with root package name */
    public int f331851c;

    /* renamed from: d, reason: collision with root package name */
    public int f331852d;

    /* renamed from: e, reason: collision with root package name */
    public int f331853e;

    /* renamed from: f, reason: collision with root package name */
    public int f331854f;

    /* renamed from: g, reason: collision with root package name */
    public int f331855g;

    /* renamed from: h, reason: collision with root package name */
    public int f331856h;

    /* renamed from: i, reason: collision with root package name */
    public String f331857i;

    public String a(String str) {
        return x8.K0(str) ? "" : str.replace(",", ";");
    }

    public int b(String str) {
        String str2;
        int i16 = 0;
        try {
            BitmapFactory.Options optionsJ0 = x.j0(str);
            if (optionsJ0 != null && (str2 = optionsJ0.outMimeType) != null) {
                String lowerCase = str2.toLowerCase();
                if (lowerCase.indexOf("png") >= 0) {
                    i16 = 1;
                } else if (lowerCase.indexOf("jpg") >= 0 || lowerCase.indexOf("jpeg") >= 0) {
                    i16 = 2;
                } else if (lowerCase.indexOf("wxam") >= 0) {
                    i16 = 4;
                }
            }
        } catch (Exception unused) {
        }
        if (str.indexOf("png") >= 0) {
            return 1;
        }
        if (str.indexOf("jpg") >= 0 || str.indexOf("jpeg") >= 0) {
            return 2;
        }
        if (str.indexOf("mp4") >= 0) {
            return 3;
        }
        if (str.indexOf("wxam") >= 0) {
            return 4;
        }
        return i16;
    }
}
