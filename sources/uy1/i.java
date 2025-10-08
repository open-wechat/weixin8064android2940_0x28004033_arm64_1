package uy1;

import com.tencent.mm.sdk.platformtools.m2;
import ht4.x0;
import ht4.y0;
import nt0.n8;
import rg0.j1;

/* loaded from: classes9.dex */
public class i implements x0 {

    /* renamed from: d */
    public final /* synthetic */ k f376857d;

    public i(k kVar) {
        this.f376857d = kVar;
    }

    @Override // ht4.x0
    public void g(int i16, y0 y0Var, Object obj) {
        if (obj == null || !(obj instanceof String)) {
            return;
        }
        if (!j1.a()) {
            m2.j("MicroMsg.SubCoreExt", "onNotifyChange acc not ready", null);
        } else if (y0Var == n8.b().r()) {
            this.f376857d.Ba(false);
        }
    }
}
