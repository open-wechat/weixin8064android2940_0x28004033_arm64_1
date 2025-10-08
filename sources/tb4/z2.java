package tb4;

import android.os.Bundle;

/* loaded from: classes13.dex */
public final class z2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ a3 f363375d;

    /* renamed from: e */
    public final /* synthetic */ ui3.z f363376e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(a3 a3Var, ui3.z zVar) {
        super(1);
        this.f363375d = a3Var;
        this.f363376e = zVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        a3 a3Var = this.f363375d;
        a3Var.f363025f.setShow(false);
        ui3.z zVar = this.f363376e;
        if (zBooleanValue) {
            Bundle bundle = new Bundle();
            bundle.putString("EDIT_PAG_CHANGE_TEXT", a3Var.f363025f.getResult());
            zVar.l(ui3.y.f373234p2, bundle);
        }
        ui3.z.p(zVar, ui3.y.W, null, 2, null);
        return oh5.f0.f319900a;
    }
}
