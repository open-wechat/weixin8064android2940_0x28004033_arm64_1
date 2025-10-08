package ei3;

import v55.c1;
import v55.y;
import v63.f0;
import v63.w;
import wk5.n0;

/* loaded from: classes13.dex */
public final class a implements fn0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f221610a;

    public a(b bVar) {
        this.f221610a = bVar;
    }

    @Override // fn0.a
    public String b() {
        return ((String) n0.b0(this.f221610a.f221613f, new String[]{"."}, false, 0, 6, null).get(0)) + "_thumb.jpg";
    }

    @Override // fn0.a
    public int c() {
        if (!t.f221692e) {
            return 2;
        }
        Object objD = c1.f378898a.d(y.RepairerConfig_Media_CaptureSoft_Int, 0);
        if (!kotlin.jvm.internal.o.b(objD, 0)) {
            return kotlin.jvm.internal.o.b(objD, 1) ? 1 : 2;
        }
        f0 f0Var = w.f379439d;
        if (f0Var == null || !t.f221692e) {
            return 2;
        }
        return f0Var.f379369a;
    }

    @Override // fn0.a
    public String getFilePath() {
        return this.f221610a.f221613f;
    }
}
