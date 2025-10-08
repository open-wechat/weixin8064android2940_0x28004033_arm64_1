package sz2;

import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.d3;
import java.util.HashSet;
import java.util.Set;
import r53.y3;
import wq4.j80;
import wq4.uc4;

/* loaded from: classes.dex */
public final class b implements y3 {
    @Override // r53.y3
    public void R(d3 d3Var, d3 d3Var2, uc4 uc4Var, byte[] bArr, boolean z16) {
    }

    @Override // r53.y3
    public void X(d3 d3Var, d3 d3Var2, uc4 uc4Var, byte[] bArr, boolean z16) {
    }

    @Override // r53.y3
    public void j0(d3 d3Var, j80 j80Var) {
        String strH1 = d3Var != null ? d3Var.h1() : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelRecommendUIC", "del contact, talker: " + strH1, null);
        if (strH1 != null) {
            Set stringSet = r4.H("MMKV_Name_ShowOuterRecommendLabels").getStringSet("MMKV_Key_ShowOuterRecommendLabels", new HashSet());
            if (stringSet == null) {
                stringSet = new HashSet();
            }
            if (stringSet.contains(strH1)) {
                stringSet.remove(strH1);
                r4.H("MMKV_Name_ShowOuterRecommendLabels").putStringSet("MMKV_Key_ShowOuterRecommendLabels", stringSet);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelRecommendUIC", "remove from black list ".concat(strH1), null);
            }
        }
    }
}
