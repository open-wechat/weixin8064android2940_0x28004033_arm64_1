package qg;

import android.os.Bundle;

/* loaded from: classes11.dex */
public class m {

    /* renamed from: h */
    public static volatile p f336654h;

    /* renamed from: b */
    public String f336656b;

    /* renamed from: c */
    public l f336657c;

    /* renamed from: d */
    public k f336658d;

    /* renamed from: e */
    public t f336659e;

    /* renamed from: f */
    public c0 f336660f;

    /* renamed from: a */
    public boolean f336655a = false;

    /* renamed from: g */
    public final boolean[] f336661g = {false};

    public static n a(m mVar) {
        if (!mVar.f336655a) {
            return new i(null);
        }
        j jVar = new j(mVar.f336656b);
        Bundle bundle = new Bundle();
        bundle.putBoolean("enable-logger", mVar.f336660f.f336614l);
        bundle.putString("path-of-xlog-so", mVar.f336660f.f336615m);
        if (jVar.b(mVar.f336660f.f336603a, bundle)) {
            return jVar;
        }
        return null;
    }

    public static boolean b(m mVar, String str, int i16) {
        boolean z16 = !(z.a(mVar.f336660f.f336603a, a0.k(str, i16)) < 3);
        if (z16) {
            vi.j.f("Matrix.WarmUpDelegate", "Elf file %s:%s has blocked and will not do warm-up.", str, Integer.valueOf(i16));
        }
        return z16;
    }

    public static void c(m mVar, n nVar) {
        if (mVar.f336655a) {
            ((j) nVar).f336643a.a(mVar.f336660f.f336603a);
        }
    }
}
