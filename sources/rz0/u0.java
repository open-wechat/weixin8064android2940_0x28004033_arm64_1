package rz0;

import android.content.ContentValues;
import gl.d4;

/* loaded from: classes7.dex */
public class u0 {

    /* renamed from: f, reason: collision with root package name */
    public int f351025f = -1;

    /* renamed from: a, reason: collision with root package name */
    public String f351020a = "";

    /* renamed from: b, reason: collision with root package name */
    public int f351021b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f351022c = 0;

    /* renamed from: d, reason: collision with root package name */
    public String f351023d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f351024e = "";

    public ContentValues a() {
        ContentValues contentValues = new ContentValues();
        if ((this.f351025f & 1) != 0) {
            String str = this.f351020a;
            if (str == null) {
                str = "";
            }
            contentValues.put(d4.COL_USERNAME, str);
        }
        if ((this.f351025f & 2) != 0) {
            contentValues.put("friendtype", Integer.valueOf(this.f351021b));
        }
        if ((this.f351025f & 4) != 0) {
            contentValues.put("updatetime", Integer.valueOf(this.f351022c));
        }
        if ((this.f351025f & 8) != 0) {
            contentValues.put("reserved1", (Integer) 0);
        }
        if ((this.f351025f & 16) != 0) {
            contentValues.put("reserved2", (Integer) 0);
        }
        if ((this.f351025f & 32) != 0) {
            String str2 = this.f351023d;
            if (str2 == null) {
                str2 = "";
            }
            contentValues.put("reserved3", str2);
        }
        if ((this.f351025f & 64) != 0) {
            String str3 = this.f351024e;
            contentValues.put("reserved4", str3 != null ? str3 : "");
        }
        return contentValues;
    }
}
