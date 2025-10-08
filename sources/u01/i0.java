package u01;

import com.tencent.unit_rc.BaseObject;
import gf5.uu;

/* loaded from: classes9.dex */
public abstract class i0 extends BaseObject implements g0 {

    /* renamed from: d, reason: collision with root package name */
    public uu f368716d = new uu();

    @Override // u01.g0
    public uu B0() {
        return this.f368716d;
    }

    @Override // u01.g0
    public void u0(uu openParams) {
        kotlin.jvm.internal.o.g(openParams, "openParams");
        this.f368716d = openParams;
        notifyFieldUpdated(0);
    }
}
