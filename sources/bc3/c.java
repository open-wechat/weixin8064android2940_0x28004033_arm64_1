package bc3;

import com.tencent.mm.plugin.finder.extension.reddot.ra;
import java.util.LinkedList;
import pp2.x8;
import wq4.kr2;
import wq4.lk2;

/* loaded from: classes9.dex */
public final class c implements x8 {

    /* renamed from: a */
    public final /* synthetic */ g f14158a;

    public c(g gVar) {
        this.f14158a = gVar;
    }

    @Override // pp2.x8
    public boolean a(lk2 ctrInfo) {
        kotlin.jvm.internal.o.g(ctrInfo, "ctrInfo");
        int i16 = ctrInfo.f404135e;
        g gVar = this.f14158a;
        if (i16 >= 100001 && i16 < 199999) {
            LinkedList<kr2> show_infos = ctrInfo.f404137g;
            kotlin.jvm.internal.o.f(show_infos, "show_infos");
            for (kr2 kr2Var : show_infos) {
                ra raVar = new ra();
                raVar.y0(ctrInfo);
                ft4.f fVarDa = gVar.f372752d.da();
                if (fVarDa != null) {
                    kotlin.jvm.internal.o.d(kr2Var);
                    fVarDa.v(new g60.h(raVar, kr2Var));
                }
            }
            return false;
        }
        if (i16 < 300000 || i16 >= 399999) {
            return false;
        }
        LinkedList<kr2> show_infos2 = ctrInfo.f404137g;
        kotlin.jvm.internal.o.f(show_infos2, "show_infos");
        for (kr2 kr2Var2 : show_infos2) {
            ra raVar2 = new ra();
            raVar2.y0(ctrInfo);
            ft4.f fVarDa2 = gVar.f372752d.da();
            if (fVarDa2 != null) {
                kotlin.jvm.internal.o.d(kr2Var2);
                fVarDa2.v(new g60.h(raVar2, kr2Var2));
            }
        }
        return false;
    }
}
