package com.tencent.mm.plugin.profile.half_screen;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ModImageDescriptionUI f144780d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(ModImageDescriptionUI modImageDescriptionUI) {
        super(0);
        this.f144780d = modImageDescriptionUI;
    }

    @Override // di5.a
    public Object invoke() {
        t tVar = ModImageDescriptionUI.f144638w;
        rf3.j jVar = (rf3.j) ((oh5.n) this.f144780d.f144642u).getValue();
        final ModImageDescriptionUI modImageDescriptionUI = this.f144780d;
        return new pb3.t0(jVar, modImageDescriptionUI, new c75.s() { // from class: com.tencent.mm.plugin.profile.half_screen.ModImageDescriptionUI$adapter$2$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type != 1) {
                    ModImageDescriptionUI modImageDescriptionUI2 = modImageDescriptionUI;
                    return new rf3.o(modImageDescriptionUI2.f144633p, new w(modImageDescriptionUI2), new x(modImageDescriptionUI2));
                }
                ModImageDescriptionUI modImageDescriptionUI3 = modImageDescriptionUI;
                u uVar = new u(modImageDescriptionUI3);
                d3 d3Var = modImageDescriptionUI3.f144630m;
                String strH1 = d3Var != null ? d3Var.h1() : null;
                final ModImageDescriptionUI modImageDescriptionUI4 = modImageDescriptionUI;
                return new rf3.f(uVar, strH1, new ln.j() { // from class: com.tencent.mm.plugin.profile.half_screen.v
                    @Override // ln.j
                    public void a(int i16, String str, ArrayList arrayList) {
                        t tVar2 = ModImageDescriptionUI.f144638w;
                        ModImageDescriptionUI modImageDescriptionUI5 = modImageDescriptionUI4;
                        modImageDescriptionUI5.getClass();
                        StringBuilder sb6 = new StringBuilder("resultCode:");
                        sb6.append(i16);
                        sb6.append(" msgFileList size:");
                        sb6.append(arrayList != null ? arrayList.size() : -1);
                        m2.j("MicroMsg.ModImageDescriptionUI", sb6.toString(), null);
                        int i17 = c4.f198366n;
                        b4 b4Var = new b4(modImageDescriptionUI5);
                        b4Var.d(R.string.n_1);
                        b4Var.f198357g = 2;
                        b4Var.f198356f = false;
                        c4 c4VarC = b4Var.c();
                        if (i16 == -1) {
                            kotlinx.coroutines.l.d(us4.m.b(modImageDescriptionUI5), null, null, new m0(arrayList, modImageDescriptionUI5, c4VarC, null), 3, null);
                            return;
                        }
                        if (i16 == 0) {
                            m2.j("MicroMsg.ModImageDescriptionUI", "user cancel select", null);
                            c4VarC.dismiss();
                            return;
                        }
                        m2.e("MicroMsg.ModImageDescriptionUI", "onGetChatImage result code is :" + i16 + " errMsg is :" + str, null);
                        c4VarC.dismiss();
                    }
                });
            }
        }, false, 8, null);
    }
}
