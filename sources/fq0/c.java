package fq0;

/* loaded from: classes12.dex */
public final class c implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f232707d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f232708e;

    public c(a aVar, r rVar) {
        this.f232707d = aVar;
        this.f232708e = rVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        dq0.e eVar = (dq0.e) obj;
        kotlin.jvm.internal.o.d(eVar);
        this.f232707d.setColorStyleState$plugin_mj_template_release(eVar);
        dq0.m mVar = eVar.f215434c;
        if (mVar instanceof dq0.k ? true : mVar instanceof dq0.l ? true : mVar instanceof dq0.i) {
            this.f232708e.x4(eVar);
        }
    }
}
