package ub0;

import com.tencent.mm.plugin.finder.extension.reddot.ra;
import pp2.x8;
import tb0.i1;
import wq4.lk2;

/* loaded from: classes9.dex */
public final class m implements x8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f371783a;

    public m(q qVar) {
        this.f371783a = qVar;
    }

    @Override // pp2.x8
    public boolean a(lk2 ctrInfo) {
        kotlin.jvm.internal.o.g(ctrInfo, "ctrInfo");
        int i16 = ctrInfo.f404135e;
        if (i16 >= 500000 && i16 < 599999) {
            ra raVar = new ra();
            raVar.y0(ctrInfo);
            ft4.f fVarDa = this.f371783a.f372752d.da();
            if (fVarDa != null) {
                fVarDa.v(new i1(raVar));
            }
        }
        return false;
    }
}
