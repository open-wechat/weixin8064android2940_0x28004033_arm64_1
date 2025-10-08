package u81;

/* loaded from: classes8.dex */
public final class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f371410d;

    public t0(c1 c1Var) {
        this.f371410d = c1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w wVar = this.f371410d.f371321f;
        if (wVar == null) {
            kotlin.jvm.internal.o.o("selectDeviceBottomSheet");
            throw null;
        }
        if (wVar.d() && wVar.f371418g != null) {
            p pVar = wVar.f371421m;
            if (pVar != null) {
                pVar.notifyDataSetChanged();
            } else {
                kotlin.jvm.internal.o.o("recycleViewAdapter");
                throw null;
            }
        }
    }
}
