package hg3;

import androidx.lifecycle.j0;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.profile.ui.tab.data.BizProfileDataFetcher;
import wq4.hk;

/* loaded from: classes13.dex */
public final class m implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizProfileDataFetcher f261489d;

    public m(BizProfileDataFetcher bizProfileDataFetcher) {
        this.f261489d = bizProfileDataFetcher;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        hk hkVar = (hk) oVar.f66621b.f66604a;
        BizProfileDataFetcher bizProfileDataFetcher = this.f261489d;
        if (i16 != 0 || i17 != 0 || hkVar == null) {
            bizProfileDataFetcher.f145202t = false;
            return 0;
        }
        j0 j0Var = bizProfileDataFetcher.f145196n;
        hk hkVar2 = new hk();
        hkVar2.parseFrom(hkVar.toByteArray());
        j0Var.setValue(hkVar2);
        bizProfileDataFetcher.f145202t = false;
        return 0;
    }
}
