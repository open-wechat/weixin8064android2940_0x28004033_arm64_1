package qb4;

import android.os.Bundle;

/* loaded from: classes12.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ui3.z f335256d;

    /* renamed from: e */
    public final /* synthetic */ k f335257e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ui3.z zVar, k kVar) {
        super(1);
        this.f335256d = zVar;
        this.f335257e = kVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        k kVar = this.f335257e;
        ui3.z zVar = this.f335256d;
        if (zBooleanValue) {
            ui3.z.p(zVar, ui3.y.S, null, 2, null);
            kVar.f335326w = -1L;
        } else {
            ui3.z.p(zVar, ui3.y.W, null, 2, null);
            ui3.y yVar = ui3.y.T;
            Bundle bundle = new Bundle();
            bundle.putLong("PARAM_1_LONG", kVar.f335326w);
            zVar.l(yVar, bundle);
        }
        return oh5.f0.f319900a;
    }
}
