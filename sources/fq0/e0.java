package fq0;

/* loaded from: classes12.dex */
public final class e0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f232720d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f232721e;

    public e0(a0 a0Var, c1 c1Var) {
        this.f232720d = a0Var;
        this.f232721e = c1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        dq0.e eVar = (dq0.e) obj;
        kotlin.jvm.internal.o.d(eVar);
        this.f232720d.setColorStyleState$plugin_mj_template_release(eVar);
        dq0.m mVar = eVar.f215434c;
        if (mVar instanceof dq0.k ? true : mVar instanceof dq0.l ? true : mVar instanceof dq0.i) {
            this.f232721e.v4(eVar);
        }
    }
}
