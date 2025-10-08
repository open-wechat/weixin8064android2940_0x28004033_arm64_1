package x83;

import android.view.MotionEvent;

/* loaded from: classes9.dex */
public final class n implements s83.a {

    /* renamed from: a */
    public final /* synthetic */ o f421518a;

    /* renamed from: b */
    public final /* synthetic */ b93.e f421519b;

    public n(o oVar, b93.e eVar) {
        this.f421518a = oVar;
        this.f421519b = eVar;
    }

    @Override // s83.a
    public void a(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        w83.d dVar = this.f421518a.f421522c;
        if (dVar != null) {
            dVar.j(event);
        }
    }

    @Override // s83.a
    public void c(int i16, int i17) {
    }

    @Override // s83.a
    public boolean d(MotionEvent ev5) {
        kotlin.jvm.internal.o.g(ev5, "ev");
        w83.d dVar = this.f421518a.f421522c;
        if (dVar != null) {
            return dVar.p(ev5);
        }
        return false;
    }

    @Override // s83.a
    public int e() {
        w83.d dVar = this.f421518a.f421522c;
        if (dVar != null) {
            return dVar.f389814a;
        }
        return 0;
    }

    @Override // s83.a
    public boolean enableSwipeBack() {
        o oVar = this.f421518a;
        if (oVar.f421525f == -1) {
            oVar.f421526g = ((b93.b) this.f421519b).s();
            oVar.f421525f = 0L;
        }
        return oVar.f421526g && g();
    }

    @Override // s83.a
    public void f(float f16) {
    }

    @Override // s83.a
    public boolean g() {
        return this.f421519b.d();
    }

    @Override // s83.a
    public int h(boolean z16) {
        return 0;
    }
}
