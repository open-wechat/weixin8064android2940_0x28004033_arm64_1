package com.tencent.mm.modelimage;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.da;
import gl.d4;
import java.util.Map;

/* loaded from: classes7.dex */
public class e0 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J */
    public boolean f66875J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;

    /* renamed from: a */
    public long f66876a;

    /* renamed from: b */
    public long f66877b;

    /* renamed from: c */
    public int f66878c;

    /* renamed from: d */
    public int f66879d;

    /* renamed from: h */
    public int f66883h;

    /* renamed from: i */
    public int f66884i;

    /* renamed from: l */
    public String f66887l;

    /* renamed from: o */
    public int f66890o;

    /* renamed from: p */
    public long f66891p;

    /* renamed from: q */
    public int f66892q;

    /* renamed from: r */
    public int f66893r;

    /* renamed from: t */
    public int f66895t;

    /* renamed from: x */
    public boolean f66899x;

    /* renamed from: y */
    public boolean f66900y;

    /* renamed from: z */
    public boolean f66901z;

    /* renamed from: e */
    public String f66880e = "";

    /* renamed from: f */
    public String f66881f = "";

    /* renamed from: g */
    public String f66882g = "";

    /* renamed from: j */
    public String f66885j = "";

    /* renamed from: k */
    public int f66886k = 0;

    /* renamed from: m */
    public String f66888m = "";

    /* renamed from: n */
    public String f66889n = "";

    /* renamed from: s */
    public long f66894s = 0;

    /* renamed from: u */
    public int f66896u = 0;

    /* renamed from: v */
    public String f66897v = "";

    /* renamed from: w */
    public int f66898w = 1;

    public void A(String str) {
        this.f66888m = str;
        this.N = true;
    }

    public void B(int i16) {
        this.f66892q = i16;
        this.G = true;
    }

    public void C(String str) {
        this.f66882g = str;
        this.D = true;
    }

    public void D(int i16) {
        this.f66879d = i16;
        this.A = true;
    }

    public void a() {
        this.f66899x = false;
        this.f66900y = false;
        this.f66901z = false;
        this.A = false;
        this.B = false;
        this.C = false;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = false;
        this.I = false;
        this.f66875J = false;
        this.K = false;
        this.L = false;
        this.M = false;
        this.N = false;
        this.O = false;
        this.P = false;
        this.Q = false;
        this.R = false;
        this.S = false;
        this.T = false;
    }

    public void b(Cursor cursor) {
        this.f66876a = cursor.getLong(0);
        this.f66877b = cursor.getLong(1);
        this.f66878c = cursor.getInt(2);
        this.f66879d = cursor.getInt(3);
        this.f66880e = cursor.getString(4);
        this.f66882g = cursor.getString(5);
        this.f66890o = cursor.getInt(6);
        this.f66891p = cursor.getLong(7);
        this.f66892q = cursor.getInt(8);
        this.f66893r = cursor.getInt(9);
        this.f66894s = cursor.getLong(10);
        this.f66895t = cursor.getInt(11);
        this.f66897v = cursor.getString(12);
        this.f66896u = cursor.getInt(14);
        this.f66898w = cursor.getInt(15);
        this.f66888m = cursor.getString(16);
        this.f66883h = cursor.getInt(17);
        this.f66881f = cursor.getString(18);
        this.f66884i = cursor.getInt(19);
        this.f66885j = cursor.getString(20);
        this.f66886k = cursor.getInt(21);
        this.f66887l = cursor.getString(22);
        this.f66889n = cursor.getString(23);
    }

    public ContentValues c() {
        ContentValues contentValues = new ContentValues();
        if (this.f66899x) {
            contentValues.put(d4.COL_ID, Long.valueOf(this.f66876a));
        }
        if (this.f66900y) {
            contentValues.put("msgSvrId", Long.valueOf(this.f66877b));
        }
        if (this.f66901z) {
            contentValues.put("offset", Integer.valueOf(this.f66878c));
        }
        if (this.A) {
            contentValues.put("totalLen", Integer.valueOf(this.f66879d));
        }
        if (this.B) {
            contentValues.put("bigImgPath", this.f66880e);
        }
        if (this.C) {
            contentValues.put("midImgPath", this.f66881f);
        }
        if (this.D) {
            contentValues.put("thumbImgPath", this.f66882g);
        }
        if (this.E) {
            contentValues.put("createtime", Integer.valueOf(this.f66890o));
        }
        if (this.F) {
            contentValues.put("msglocalid", Long.valueOf(this.f66891p));
        }
        if (this.G) {
            contentValues.put("status", Integer.valueOf(this.f66892q));
        }
        if (this.H) {
            contentValues.put("nettimes", Integer.valueOf(this.f66893r));
        }
        if (this.I) {
            contentValues.put("reserved1", Long.valueOf(this.f66894s));
        }
        if (this.f66875J) {
            contentValues.put("reserved2", Integer.valueOf(this.f66895t));
        }
        if (this.K) {
            contentValues.put("reserved3", this.f66897v);
        }
        if (this.L) {
            contentValues.put("hashdthumb", Integer.valueOf(this.f66896u));
        }
        if (this.M) {
            contentValues.put("iscomplete", Integer.valueOf(this.f66878c < this.f66879d ? 0 : 1));
        }
        if (this.N) {
            contentValues.put("origImgMD5", this.f66888m);
        }
        if (this.O) {
            contentValues.put("compressType", Integer.valueOf(this.f66883h));
        }
        if (this.P) {
            contentValues.put("forwardType", Integer.valueOf(this.f66884i));
        }
        if (this.Q) {
            contentValues.put("hevcPath", this.f66885j);
        }
        if (this.R) {
            contentValues.put("sendImgType", Integer.valueOf(this.f66886k));
        }
        if (this.S) {
            contentValues.put("originSourceMd5", this.f66887l);
        }
        if (this.T) {
            contentValues.put("msgTalker", this.f66889n);
        }
        return contentValues;
    }

    public String d() {
        Map mapC = da.c(this.f66897v, "msg", null);
        if (mapC != null) {
            return (String) mapC.get(".msg.img.$aeskey");
        }
        return null;
    }

    public String e() {
        return this.f66880e;
    }

    public String f() {
        int i16 = this.f66883h;
        Map mapC = da.c(this.f66897v, "msg", null);
        if (mapC == null) {
            return null;
        }
        return i16 != 1 ? (String) mapC.get(".msg.img.$cdnmidimgurl") : (String) mapC.get(".msg.img.$cdnbigimgurl");
    }

    public long g() {
        return this.f66894s;
    }

    public String h() {
        return this.f66881f;
    }

    public String i() {
        return this.f66882g;
    }

    public boolean j() {
        return this.f66894s > 0;
    }

    public boolean k() {
        int i16 = this.f66879d;
        return i16 != 0 && i16 == this.f66878c;
    }

    public boolean l() {
        return this.f66891p == 0 && this.f66877b == 0;
    }

    public void m(String str) {
        this.f66880e = str;
        this.B = true;
    }

    public void n(String str) {
        String str2 = this.f66897v;
        if ((str2 == null && str != null) || (str2 != null && !str2.equals(str))) {
            this.K = true;
        }
        this.f66897v = str;
    }

    public void o(int i16) {
        this.f66883h = i16;
        this.O = true;
    }

    public void p(int i16) {
        this.f66890o = i16;
        this.E = true;
    }

    public void q(int i16) {
        this.f66884i = i16;
        this.P = true;
    }

    public void r(long j16) {
        this.f66894s = j16;
        this.I = true;
    }

    public void s(String str) {
        this.f66885j = str;
        this.Q = true;
    }

    public void t(int i16) {
        if (this.f66898w != i16) {
            this.M = true;
        }
        this.f66898w = i16;
    }

    public void u(long j16) {
        this.f66876a = j16;
        this.f66899x = true;
    }

    public void v(String str) {
        this.f66881f = str;
        this.C = true;
    }

    public void w(long j16) {
        this.f66891p = j16;
        this.F = true;
    }

    public void x(long j16) {
        if (this.f66877b != j16) {
            this.f66900y = true;
        }
        this.f66877b = j16;
    }

    public void y(String str) {
        this.f66889n = str;
        this.T = true;
    }

    public void z(int i16) {
        if (this.f66878c != i16) {
            this.f66901z = true;
        }
        this.f66878c = i16;
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Imgfo", "set offset : %d  id:%d total:%d", Integer.valueOf(i16), Long.valueOf(this.f66891p), Integer.valueOf(this.f66879d));
        t(i16 < this.f66879d ? 0 : 1);
    }
}
