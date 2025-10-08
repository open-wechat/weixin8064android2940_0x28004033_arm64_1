package rz0;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.sdk.platformtools.e2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;

/* loaded from: classes7.dex */
public class a {

    /* renamed from: r, reason: collision with root package name */
    public byte[] f350863r;

    /* renamed from: t, reason: collision with root package name */
    public int f350865t;
    public int O = -1;

    /* renamed from: a, reason: collision with root package name */
    public int f350846a = 0;

    /* renamed from: b, reason: collision with root package name */
    public String f350847b = "";

    /* renamed from: c, reason: collision with root package name */
    public String f350848c = "";

    /* renamed from: d, reason: collision with root package name */
    public long f350849d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f350850e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f350851f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f350852g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f350853h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f350854i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f350855j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f350856k = "";

    /* renamed from: l, reason: collision with root package name */
    public int f350857l = 0;

    /* renamed from: m, reason: collision with root package name */
    public String f350858m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f350859n = "";

    /* renamed from: o, reason: collision with root package name */
    public int f350860o = 0;

    /* renamed from: p, reason: collision with root package name */
    public String f350861p = "";

    /* renamed from: s, reason: collision with root package name */
    public int f350864s = 0;

    /* renamed from: q, reason: collision with root package name */
    public int f350862q = 0;

    /* renamed from: u, reason: collision with root package name */
    public String f350866u = "";

    /* renamed from: v, reason: collision with root package name */
    public int f350867v = 0;

    /* renamed from: w, reason: collision with root package name */
    public String f350868w = "";

    /* renamed from: x, reason: collision with root package name */
    public String f350869x = "";

    /* renamed from: y, reason: collision with root package name */
    public String f350870y = "";

    /* renamed from: z, reason: collision with root package name */
    public int f350871z = 0;
    public String A = "";
    public int B = 0;
    public int C = 0;
    public String D = "";
    public String E = "";
    public String F = "";
    public int G = -1;
    public String H = "";
    public long I = -1;

    /* renamed from: J, reason: collision with root package name */
    public int f350845J = -1;
    public String K = "";
    public String L = "";
    public String M = "";
    public long N = 0;

    public static int d(String str) {
        try {
            return x8.L("0x" + str.substring(0, 8), 0);
        } catch (Exception e16) {
            m2.n("MicroMsg.AddrUpload", e16, "md5: %s", str);
            return 0;
        }
    }

    public int a() {
        char cCharAt;
        String str = this.f350851f;
        if (str == null) {
            str = "";
        }
        if (x8.K0(str)) {
            String str2 = this.f350852g;
            if (str2 == null) {
                str2 = "";
            }
            if (x8.K0(str2)) {
                cCharAt = ' ';
            } else {
                String str3 = this.f350852g;
                cCharAt = (str3 != null ? str3 : "").charAt(0);
            }
        } else {
            String str4 = this.f350851f;
            cCharAt = (str4 != null ? str4 : "").charAt(0);
        }
        if (cCharAt >= 'a' && cCharAt <= 'z') {
            return (char) (cCharAt - ' ');
        }
        if (cCharAt < 'A' || cCharAt > 'Z') {
            return 123;
        }
        return cCharAt;
    }

    public void b(Cursor cursor) {
        String string = cursor.getString(1);
        this.f350847b = string;
        this.f350846a = d(string);
        this.f350848c = cursor.getString(2);
        this.f350849d = cursor.getLong(3);
        this.f350850e = cursor.getString(4);
        this.f350851f = cursor.getString(5);
        this.f350852g = cursor.getString(6);
        this.f350853h = cursor.getString(7);
        this.f350854i = cursor.getString(8);
        this.f350855j = cursor.getString(9);
        this.f350856k = cursor.getString(10);
        this.f350857l = cursor.getInt(11);
        this.f350858m = cursor.getString(12);
        this.f350859n = cursor.getString(13);
        int i16 = cursor.getInt(14);
        if (i16 == 65536) {
            this.f350860o = 0;
        } else {
            this.f350860o = i16;
        }
        this.f350862q = cursor.getInt(17);
        this.f350861p = cursor.getString(15);
        this.f350864s = cursor.getInt(18);
        byte[] blob = cursor.getBlob(19);
        this.f350863r = blob;
        if (!x8.M0(blob)) {
            byte[] bArr = this.f350863r;
            try {
                e2 e2Var = new e2();
                int i17 = e2Var.i(bArr);
                if (i17 != 0) {
                    m2.e("MicroMsg.AddrUpload", "parse LVBuffer error:" + i17, null);
                } else {
                    this.f350866u = e2Var.g();
                    this.f350867v = e2Var.e();
                    this.f350868w = e2Var.g();
                    this.f350869x = e2Var.g();
                    this.f350870y = e2Var.g();
                    this.f350871z = e2Var.e();
                    this.A = e2Var.g();
                    this.B = e2Var.e();
                    this.C = e2Var.e();
                    this.D = e2Var.g();
                    this.E = e2Var.g();
                    this.F = e2Var.g();
                    this.G = e2Var.e();
                    this.H = e2Var.g();
                    this.I = e2Var.f();
                    this.f350845J = e2Var.e();
                    this.K = e2Var.g();
                    this.L = e2Var.g();
                    this.M = e2Var.g();
                    this.N = e2Var.f();
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.AddrUpload", e16, "", new Object[0]);
            }
        }
        this.f350865t = cursor.getInt(20);
    }

    public ContentValues c() {
        byte[] bArrA;
        ContentValues contentValues = new ContentValues();
        if ((this.O & 1) != 0) {
            contentValues.put(d4.COL_ID, Integer.valueOf(this.f350846a));
        }
        if ((this.O & 2) != 0) {
            contentValues.put("md5", e());
        }
        if ((this.O & 4) != 0) {
            String str = this.f350848c;
            if (str == null) {
                str = "";
            }
            contentValues.put("peopleid", str);
        }
        if ((this.O & 8) != 0) {
            contentValues.put("uploadtime", Long.valueOf(this.f350849d));
        }
        if ((this.O & 16) != 0) {
            contentValues.put("realname", h());
        }
        if ((this.O & 32) != 0) {
            String str2 = this.f350851f;
            if (str2 == null) {
                str2 = "";
            }
            contentValues.put("realnamepyinitial", str2);
        }
        if ((this.O & 64) != 0) {
            String str3 = this.f350852g;
            if (str3 == null) {
                str3 = "";
            }
            contentValues.put("realnamequanpin", str3);
        }
        if ((this.O & 128) != 0) {
            contentValues.put(d4.COL_USERNAME, i());
        }
        if ((this.O & 256) != 0) {
            contentValues.put("nickname", g());
        }
        if ((this.O & 512) != 0) {
            String str4 = this.f350855j;
            if (str4 == null) {
                str4 = "";
            }
            contentValues.put("nicknamepyinitial", str4);
        }
        if ((this.O & 1024) != 0) {
            String str5 = this.f350856k;
            if (str5 == null) {
                str5 = "";
            }
            contentValues.put("nicknamequanpin", str5);
        }
        if ((this.O & 2048) != 0) {
            contentValues.put("type", Integer.valueOf(this.f350857l));
        }
        if ((this.O & 4096) != 0) {
            contentValues.put("moblie", f());
        }
        if ((this.O & 8192) != 0) {
            String str6 = this.f350859n;
            if (str6 == null) {
                str6 = "";
            }
            contentValues.put(Scopes.EMAIL, str6);
        }
        if ((this.O & 16384) != 0) {
            int i16 = this.f350860o;
            if (i16 == 0) {
                contentValues.put("status", (Integer) 65536);
            } else {
                contentValues.put("status", Integer.valueOf(i16));
            }
        }
        if ((this.O & 32768) != 0) {
            contentValues.put("reserved1", this.f350861p);
        }
        if ((this.O & 131072) != 0) {
            contentValues.put("reserved3", Integer.valueOf(this.f350862q));
        }
        if ((this.O & 262144) != 0) {
            contentValues.put("reserved4", Integer.valueOf(this.f350864s));
        }
        if ((this.O & 524288) != 0) {
            try {
                e2 e2Var = new e2();
                e2Var.h();
                e2Var.m(this.f350866u);
                e2Var.k(this.f350867v);
                e2Var.m(this.f350868w);
                e2Var.m(this.f350869x);
                e2Var.m(this.f350870y);
                e2Var.k(this.f350871z);
                e2Var.m(this.A);
                e2Var.k(this.B);
                e2Var.k(this.C);
                e2Var.m(this.D);
                e2Var.m(this.E);
                e2Var.m(this.F);
                e2Var.k(this.G);
                e2Var.m(this.H);
                e2Var.l(this.I);
                e2Var.k(this.f350845J);
                e2Var.m(this.K);
                e2Var.m(this.L);
                e2Var.m(this.M);
                e2Var.l(this.N);
                bArrA = e2Var.a();
            } catch (Exception e16) {
                m2.n("MicroMsg.AddrUpload", e16, "", new Object[0]);
                bArrA = null;
            }
            this.f350863r = bArrA;
            contentValues.put("lvbuf", bArrA);
        }
        if ((this.O & 1048576) != 0) {
            contentValues.put("showhead", Integer.valueOf(this.f350865t));
        }
        return contentValues;
    }

    public String e() {
        String str = this.f350847b;
        return str == null ? "" : str;
    }

    public String f() {
        String str = this.f350858m;
        return str == null ? "" : str;
    }

    public String g() {
        String str = this.f350854i;
        return str == null ? "" : str;
    }

    public String h() {
        String str = this.f350850e;
        return str == null ? "" : str;
    }

    public String i() {
        String str = this.f350853h;
        return str == null ? "" : str;
    }
}
