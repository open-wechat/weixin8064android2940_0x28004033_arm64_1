package rz0;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.common.Scopes;
import gl.d4;

/* loaded from: classes7.dex */
public class d0 {

    /* renamed from: q, reason: collision with root package name */
    public int f350910q = -1;

    /* renamed from: a, reason: collision with root package name */
    public long f350894a = 0;

    /* renamed from: b, reason: collision with root package name */
    public String f350895b = "";

    /* renamed from: c, reason: collision with root package name */
    public int f350896c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f350897d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f350898e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f350899f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f350900g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f350901h = "";

    /* renamed from: i, reason: collision with root package name */
    public int f350902i = 0;

    /* renamed from: j, reason: collision with root package name */
    public int f350903j = 0;

    /* renamed from: k, reason: collision with root package name */
    public String f350904k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f350905l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f350906m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f350907n = "";

    /* renamed from: o, reason: collision with root package name */
    public int f350908o = 0;

    /* renamed from: p, reason: collision with root package name */
    public String f350909p = "";

    public void a(Cursor cursor) {
        this.f350894a = cursor.getLong(0);
        this.f350895b = cursor.getString(1);
        this.f350896c = cursor.getInt(2);
        this.f350897d = cursor.getInt(3);
        this.f350898e = cursor.getString(4);
        this.f350899f = cursor.getString(5);
        this.f350900g = cursor.getString(6);
        this.f350901h = cursor.getString(7);
        this.f350902i = cursor.getInt(8);
        this.f350903j = cursor.getInt(9);
        this.f350904k = cursor.getString(10);
        this.f350905l = cursor.getString(11);
        this.f350906m = cursor.getString(12);
        this.f350907n = cursor.getString(13);
        this.f350908o = cursor.getInt(14);
        this.f350909p = cursor.getString(15);
    }

    public ContentValues b() {
        ContentValues contentValues = new ContentValues();
        if ((this.f350910q & 1) != 0) {
            contentValues.put("fbid", Long.valueOf(this.f350894a));
        }
        if ((this.f350910q & 2) != 0) {
            String str = this.f350895b;
            if (str == null) {
                str = "";
            }
            contentValues.put("fbname", str);
        }
        if ((this.f350910q & 4) != 0) {
            contentValues.put("fbimgkey", Integer.valueOf(this.f350896c));
        }
        if ((this.f350910q & 8) != 0) {
            contentValues.put("status", Integer.valueOf(this.f350897d));
        }
        if ((this.f350910q & 16) != 0) {
            String str2 = this.f350898e;
            if (str2 == null) {
                str2 = "";
            }
            contentValues.put(d4.COL_USERNAME, str2);
        }
        if ((this.f350910q & 32) != 0) {
            String str3 = this.f350899f;
            if (str3 == null) {
                str3 = "";
            }
            contentValues.put("nickname", str3);
        }
        if ((this.f350910q & 64) != 0) {
            String str4 = this.f350900g;
            if (str4 == null) {
                str4 = "";
            }
            contentValues.put("nicknamepyinitial", str4);
        }
        if ((this.f350910q & 128) != 0) {
            String str5 = this.f350901h;
            if (str5 == null) {
                str5 = "";
            }
            contentValues.put("nicknamequanpin", str5);
        }
        if ((this.f350910q & 256) != 0) {
            contentValues.put("sex", Integer.valueOf(this.f350902i));
        }
        if ((this.f350910q & 512) != 0) {
            contentValues.put("personalcard", Integer.valueOf(this.f350903j));
        }
        if ((this.f350910q & 1024) != 0) {
            String str6 = this.f350904k;
            if (str6 == null) {
                str6 = "";
            }
            contentValues.put("province", str6);
        }
        if ((this.f350910q & 2048) != 0) {
            String str7 = this.f350905l;
            if (str7 == null) {
                str7 = "";
            }
            contentValues.put("city", str7);
        }
        if ((this.f350910q & 4096) != 0) {
            String str8 = this.f350906m;
            if (str8 == null) {
                str8 = "";
            }
            contentValues.put("signature", str8);
        }
        if ((this.f350910q & 8192) != 0) {
            String str9 = this.f350907n;
            if (str9 == null) {
                str9 = "";
            }
            contentValues.put("alias", str9);
        }
        if ((this.f350910q & 16384) != 0) {
            contentValues.put("type", Integer.valueOf(this.f350908o));
        }
        if ((this.f350910q & 32768) != 0) {
            String str10 = this.f350909p;
            contentValues.put(Scopes.EMAIL, str10 != null ? str10 : "");
        }
        return contentValues;
    }
}
