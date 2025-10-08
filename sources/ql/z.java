package ql;

import android.content.Context;

/* loaded from: classes9.dex */
public class z {

    /* renamed from: a */
    public b f337902a = new b();

    /* renamed from: b */
    public c f337903b = new c();

    /* renamed from: c */
    public d f337904c = new d();

    /* renamed from: d */
    public a0 f337905d = new a0();

    /* renamed from: e */
    public a f337906e = new a();

    /* renamed from: f */
    public final Context f337907f;

    /* renamed from: g */
    public int f337908g;

    /* renamed from: h */
    public int f337909h;

    /* renamed from: i */
    public int f337910i;

    /* renamed from: j */
    public boolean f337911j;

    /* renamed from: k */
    public boolean f337912k;

    /* renamed from: l */
    public boolean f337913l;

    /* renamed from: m */
    public boolean f337914m;

    public z(Context context) {
        this.f337907f = context;
    }

    public static String a(long[] jArr) {
        if (jArr == null) {
            return null;
        }
        String str = "";
        for (long j16 : jArr) {
            str = str + String.valueOf(j16) + ",";
        }
        return str.isEmpty() ? str : str.substring(0, str.length() - 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0204 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.graphics.Bitmap b(android.content.Context r23, java.lang.String r24, java.lang.String r25) throws java.security.NoSuchAlgorithmException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 526
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ql.z.b(android.content.Context, java.lang.String, java.lang.String):android.graphics.Bitmap");
    }

    public int c() {
        if (this.f337910i == -1) {
            this.f337910i = ho.l.b();
        }
        return this.f337910i;
    }

    public int d() {
        if (this.f337909h == -1) {
            this.f337909h = ho.l.c();
        }
        return this.f337909h;
    }
}
