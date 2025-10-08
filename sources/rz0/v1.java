package rz0;

import android.content.ContentValues;
import android.database.Cursor;
import gl.d4;

/* loaded from: classes7.dex */
public class v1 {

    /* renamed from: q, reason: collision with root package name */
    public int f351046q = -1;

    /* renamed from: a, reason: collision with root package name */
    public long f351030a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f351031b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f351032c = 0;

    /* renamed from: d, reason: collision with root package name */
    public String f351033d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f351034e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f351035f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f351036g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f351037h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f351038i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f351039j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f351040k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f351041l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f351042m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f351043n = "";

    /* renamed from: o, reason: collision with root package name */
    public int f351044o = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f351045p = 0;

    public void a(Cursor cursor) {
        this.f351030a = cursor.getLong(0);
        int i16 = cursor.getInt(1);
        if (i16 == 65536) {
            this.f351031b = 0;
        } else {
            this.f351031b = i16;
        }
        this.f351032c = cursor.getInt(2);
        this.f351033d = cursor.getString(3);
        this.f351034e = cursor.getString(4);
        this.f351035f = cursor.getString(5);
        this.f351036g = cursor.getString(6);
        this.f351037h = cursor.getString(7);
        this.f351038i = cursor.getString(8);
        this.f351039j = cursor.getString(9);
        this.f351040k = cursor.getString(10);
        this.f351041l = cursor.getString(11);
        this.f351042m = cursor.getString(12);
        cursor.getString(13);
        this.f351043n = cursor.getString(14);
        this.f351044o = cursor.getInt(15);
        this.f351045p = cursor.getInt(16);
    }

    public ContentValues b() {
        ContentValues contentValues = new ContentValues();
        if ((this.f351046q & 1) != 0) {
            contentValues.put("qq", Long.valueOf(this.f351030a));
        }
        if ((this.f351046q & 2) != 0) {
            int i16 = this.f351031b;
            if (i16 == 0) {
                contentValues.put("wexinstatus", (Integer) 65536);
            } else {
                contentValues.put("wexinstatus", Integer.valueOf(i16));
            }
        }
        if ((this.f351046q & 4) != 0) {
            contentValues.put("groupid", Integer.valueOf(this.f351032c));
        }
        if ((this.f351046q & 8) != 0) {
            String str = this.f351033d;
            if (str == null) {
                str = "";
            }
            contentValues.put(d4.COL_USERNAME, str);
        }
        if ((this.f351046q & 16) != 0) {
            String str2 = this.f351034e;
            if (str2 == null) {
                str2 = "";
            }
            contentValues.put("nickname", str2);
        }
        if ((this.f351046q & 32) != 0) {
            String str3 = this.f351035f;
            if (str3 == null) {
                str3 = "";
            }
            contentValues.put("pyinitial", str3);
        }
        if ((this.f351046q & 64) != 0) {
            String str4 = this.f351036g;
            if (str4 == null) {
                str4 = "";
            }
            contentValues.put("quanpin", str4);
        }
        if ((this.f351046q & 128) != 0) {
            String str5 = this.f351037h;
            if (str5 == null) {
                str5 = "";
            }
            contentValues.put("qqnickname", str5);
        }
        if ((this.f351046q & 256) != 0) {
            String str6 = this.f351038i;
            if (str6 == null) {
                str6 = "";
            }
            contentValues.put("qqpyinitial", str6);
        }
        if ((this.f351046q & 512) != 0) {
            String str7 = this.f351039j;
            if (str7 == null) {
                str7 = "";
            }
            contentValues.put("qqquanpin", str7);
        }
        if ((this.f351046q & 1024) != 0) {
            String str8 = this.f351040k;
            if (str8 == null) {
                str8 = "";
            }
            contentValues.put("qqremark", str8);
        }
        if ((this.f351046q & 2048) != 0) {
            String str9 = this.f351041l;
            if (str9 == null) {
                str9 = "";
            }
            contentValues.put("qqremarkpyinitial", str9);
        }
        if ((this.f351046q & 4096) != 0) {
            String str10 = this.f351042m;
            if (str10 == null) {
                str10 = "";
            }
            contentValues.put("qqremarkquanpin", str10);
        }
        if ((this.f351046q & 16384) != 0) {
            String str11 = this.f351043n;
            contentValues.put("reserved2", str11 != null ? str11 : "");
        }
        if ((this.f351046q & 32768) != 0) {
            contentValues.put("reserved3", Integer.valueOf(this.f351044o));
        }
        if ((this.f351046q & 65536) != 0) {
            contentValues.put("reserved4", Integer.valueOf(this.f351045p));
        }
        return contentValues;
    }

    public String c() {
        String str = this.f351040k;
        if (str == null) {
            str = "";
        }
        if (str.length() <= 0) {
            String str2 = this.f351037h;
            return str2 == null ? "" : str2;
        }
        String str3 = this.f351040k;
        return str3 == null ? "" : str3;
    }

    public String toString() {
        return "groupID\t:" + this.f351032c + "\nqq\t:" + this.f351030a + "\nusername\t:" + this.f351033d + "\nnickname\t:" + this.f351034e + "\nwexinStatus\t:" + this.f351031b + "\nreserved3\t:" + this.f351044o + "\nreserved4\t:" + this.f351045p + "\n";
    }
}
