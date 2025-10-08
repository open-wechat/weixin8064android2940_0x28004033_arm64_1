package rz0;

import android.content.ContentValues;
import gl.d4;

/* loaded from: classes7.dex */
public class n0 {

    /* renamed from: g, reason: collision with root package name */
    public int f350981g = -1;

    /* renamed from: a, reason: collision with root package name */
    public String f350975a = "";

    /* renamed from: b, reason: collision with root package name */
    public int f350976b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f350977c = 0;

    /* renamed from: d, reason: collision with root package name */
    public String f350978d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f350979e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f350980f = "";

    public ContentValues a() {
        ContentValues contentValues = new ContentValues();
        if ((this.f350981g & 1) != 0) {
            String str = this.f350975a;
            if (str == null) {
                str = "";
            }
            contentValues.put(d4.COL_USERNAME, str);
        }
        if ((this.f350981g & 2) != 0) {
            contentValues.put("sex", Integer.valueOf(this.f350976b));
        }
        if ((this.f350981g & 4) != 0) {
            contentValues.put("personalcard", Integer.valueOf(this.f350977c));
        }
        if ((this.f350981g & 8) != 0) {
            String str2 = this.f350978d;
            if (str2 == null) {
                str2 = "";
            }
            contentValues.put("province", str2);
        }
        if ((this.f350981g & 16) != 0) {
            String str3 = this.f350979e;
            if (str3 == null) {
                str3 = "";
            }
            contentValues.put("city", str3);
        }
        if ((this.f350981g & 32) != 0) {
            String str4 = this.f350980f;
            contentValues.put("signature", str4 != null ? str4 : "");
        }
        return contentValues;
    }
}
