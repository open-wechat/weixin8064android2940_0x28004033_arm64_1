package cp0;

import com.tencent.maas.model.time.MJTime;

/* loaded from: classes6.dex */
public final class a0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f204712d;

    public a0(j jVar) {
        this.f204712d = jVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        if (((MJTime) obj) == null) {
            return;
        }
        j jVar = this.f204712d;
        jVar.I();
        jVar.H();
        jVar.D();
    }
}
