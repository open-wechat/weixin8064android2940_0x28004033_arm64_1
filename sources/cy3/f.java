package cy3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import gl.aa;
import java.util.Set;
import ph5.o1;
import ug0.k;

/* loaded from: classes4.dex */
public final class f extends k {
    @Override // jt4.a
    public Set A3() {
        SnsMethodCalculate.markStartTimeMs("getAutoDBItemSet", "com.tencent.mm.plugin.sns.storage.star.SnsStarTeachDB");
        Set setA = o1.a(new aa());
        SnsMethodCalculate.markEndTimeMs("getAutoDBItemSet", "com.tencent.mm.plugin.sns.storage.star.SnsStarTeachDB");
        return setA;
    }

    @Override // ug0.k
    public boolean D3() {
        SnsMethodCalculate.markStartTimeMs("isEncrypt", "com.tencent.mm.plugin.sns.storage.star.SnsStarTeachDB");
        SnsMethodCalculate.markEndTimeMs("isEncrypt", "com.tencent.mm.plugin.sns.storage.star.SnsStarTeachDB");
        return false;
    }
}
