package qi4;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import gf5.dw;
import gf5.t70;
import gf5.v70;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class h implements u50.e {
    @Override // u50.e
    public Class get(int i16) {
        return g.class;
    }

    @Override // u50.e
    public MultiTaskInfo k4(dw localStarData) {
        o.g(localStarData, "localStarData");
        MultiTaskInfo multiTaskInfo = new MultiTaskInfo();
        multiTaskInfo.E0().set(1, localStarData.b().getTitle());
        return multiTaskInfo;
    }

    @Override // u50.e
    public dw w3(MultiTaskInfo multiTaskInfo) {
        o.g(multiTaskInfo, "multiTaskInfo");
        dw dwVar = new dw();
        v70 v70Var = new v70();
        v70Var.f245297o = new t70();
        v70Var.f245300r[9] = true;
        dwVar.f239421d = v70Var;
        dwVar.f239423f[1] = true;
        return dwVar;
    }
}
