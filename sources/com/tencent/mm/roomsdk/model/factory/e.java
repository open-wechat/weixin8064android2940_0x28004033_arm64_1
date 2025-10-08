package com.tencent.mm.roomsdk.model.factory;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.ui.widget.dialog.r3;
import lv0.b0;
import r53.i3;
import rg0.j1;
import s53.f0;
import s53.g0;

/* loaded from: classes7.dex */
public class e implements f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f181778a;

    public e(f fVar) {
        this.f181778a = fVar;
    }

    @Override // s53.f0
    public void a(int i16, String str, String str2) {
        g0 g0VarMa = ((u1) ((i3) j1.s(i3.class))).Ma();
        f fVar = this.f181778a;
        ((b0) g0VarMa).o(fVar.f181779f.b(), fVar.f181782i);
        if (fVar.f181780g) {
            return;
        }
        fVar.f181780g = true;
        ns4.b bVar = fVar.f181771d;
        if (bVar != null) {
            if (bVar instanceof ns4.f) {
                ns4.f fVar2 = (ns4.f) bVar;
                fVar2.f314069a = i16;
                fVar2.f314070b = str;
                fVar2.f314071c = str2;
                bVar.a(0, i16, "", bVar);
            } else {
                bVar.a(0, i16, "", bVar);
            }
        }
        r3 r3Var = fVar.f181772e;
        if (r3Var != null) {
            r3Var.dismiss();
        }
    }
}
