package com.tencent.mm.roomsdk.model.factory;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.ui.widget.dialog.r3;
import rg0.j1;

/* loaded from: classes7.dex */
public class b implements u0 {

    /* renamed from: d */
    public final /* synthetic */ c f181773d;

    public b(c cVar) {
        this.f181773d = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        c cVar = this.f181773d;
        if (cVar.f181774f.equals(n1Var)) {
            j1.i();
            j1.n().f345592b.s(n1Var.getType(), cVar.f181775g);
            r3 r3Var = cVar.f181772e;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            if (n1Var instanceof ls4.a) {
                ((ls4.a) n1Var).n(cVar.f181771d);
            }
            ns4.b bVar = cVar.f181771d;
            if (bVar != null) {
                bVar.a(i16, i17, str, bVar);
            }
            if (i16 == 0 && i17 == 0) {
                ns4.b bVar2 = cVar.f181769b;
                if (bVar2 != null) {
                    bVar2.a(i16, i17, str, bVar2);
                    return;
                }
                return;
            }
            ns4.b bVar3 = cVar.f181770c;
            if (bVar3 != null) {
                bVar3.a(i16, i17, str, bVar3);
            }
        }
    }
}
