package pz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import gl.m6;
import java.util.Set;
import ph5.o1;
import ug0.k;

/* loaded from: classes4.dex */
public final class g extends k {
    @Override // jt4.a
    public Set A3() {
        SnsMethodCalculate.markStartTimeMs("getAutoDBItemSet", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveDB");
        Set setA = o1.a(new m6());
        SnsMethodCalculate.markEndTimeMs("getAutoDBItemSet", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveDB");
        return setA;
    }

    @Override // ug0.k
    public boolean D3() {
        SnsMethodCalculate.markStartTimeMs("isEncrypt", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveDB");
        SnsMethodCalculate.markEndTimeMs("isEncrypt", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveDB");
        return false;
    }
}
