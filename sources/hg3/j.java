package hg3;

import androidx.lifecycle.j0;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.profile.ui.tab.data.BizProfileDataFetcher;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import wq4.hk;
import wq4.wk;

/* loaded from: classes13.dex */
public final class j implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizProfileDataFetcher f261484d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f261485e;

    public j(BizProfileDataFetcher bizProfileDataFetcher, boolean z16) {
        this.f261484d = bizProfileDataFetcher;
        this.f261485e = z16;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        m2.j("MicroMsg.BizProfileDataFetcher", "callback, errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        hk hkVar = (hk) oVar.f66621b.f66604a;
        BizProfileDataFetcher bizProfileDataFetcher = this.f261484d;
        if (i16 != 0 || i17 != 0 || hkVar == null) {
            if (i17 == -3003) {
                m2.j("MicroMsg.BizProfileDataFetcher", "get profile info -3003, dismiss biz menu", null);
                hk hkVar2 = bizProfileDataFetcher.f145195m;
                wk wkVar = hkVar2.f400835i;
                if (wkVar != null) {
                    wkVar.f413497d = null;
                    if (hkVar2.f400830d != null) {
                        cg3.z.c(hkVar2);
                    }
                    bizProfileDataFetcher.f145194i.setValue(bizProfileDataFetcher.f145195m);
                }
            }
            return 0;
        }
        cg3.z.f23707a.e(hkVar.f400832f);
        if (this.f261485e) {
            try {
                cg3.z.c(hkVar);
                bizProfileDataFetcher.f145194i.setValue(hkVar);
            } catch (IOException e16) {
                m2.n("MicroMsg.BizProfileDataFetcher", e16, "profileInfo.parseFrom", new Object[0]);
            }
        } else {
            j0 j0Var = bizProfileDataFetcher.f145196n;
            hk hkVar3 = new hk();
            hkVar3.parseFrom(hkVar.toByteArray());
            j0Var.setValue(hkVar3);
        }
        bizProfileDataFetcher.f145201s = false;
        return 0;
    }
}
