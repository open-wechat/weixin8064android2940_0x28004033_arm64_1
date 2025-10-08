package vi3;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class t1 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f382723d;

    public t1(z1 z1Var) {
        this.f382723d = z1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        li3.c cVar = (li3.c) obj;
        z1 z1Var = this.f382723d;
        if (z1Var.f382807m == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RecordFrameShaderPlugin", "location type is null to return", null);
            return;
        }
        Bundle bundle = cVar.f298295c;
        if (bundle != null) {
            int i16 = bundle.getInt("PARAM_1_INT");
            Bundle bundle2 = cVar.f298295c;
            if (bundle2 != null) {
                bundle2.getInt("PARAM_2_INT");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordFrameShaderPlugin", "MENU_RATIO >> " + i16, null);
                kotlinx.coroutines.x0 x0Var = z1Var.f382806i;
                if (i16 == 1) {
                    kotlinx.coroutines.l.d(x0Var, null, null, new y1(z1Var, em0.f.f222060f, z1.b(z1Var, i16), null), 3, null);
                } else if (i16 == 2) {
                    kotlinx.coroutines.l.d(x0Var, null, null, new y1(z1Var, em0.f.f222059e, z1.b(z1Var, i16), null), 3, null);
                } else {
                    if (i16 != 3) {
                        return;
                    }
                    kotlinx.coroutines.l.d(x0Var, null, null, new y1(z1Var, em0.f.f222058d, z1.b(z1Var, i16), null), 3, null);
                }
            }
        }
    }
}
