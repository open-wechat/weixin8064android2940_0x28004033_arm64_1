package ig3;

import com.tencent.mm.modelbase.c3;
import com.tencent.mm.plugin.profile.ui.tab.data.BizProfileDataFetcher;
import com.tencent.mm.plugin.profile.ui.tab.list.BizProfileTabMsgFragment;
import wq4.fk;
import wq4.sj;

/* loaded from: classes13.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ BizProfileTabMsgFragment f269986d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(BizProfileTabMsgFragment bizProfileTabMsgFragment) {
        super(0);
        this.f269986d = bizProfileTabMsgFragment;
    }

    @Override // di5.a
    public Object invoke() {
        fk fkVar;
        fk fkVar2;
        BizProfileTabMsgFragment bizProfileTabMsgFragment = this.f269986d;
        sj sjVar = bizProfileTabMsgFragment.O().f400832f;
        if ((sjVar == null || (fkVar2 = sjVar.f409898g) == null || fkVar2.f399127e != 0) ? false : true) {
            BizProfileDataFetcher bizProfileDataFetcherP = bizProfileTabMsgFragment.P();
            sj sjVar2 = bizProfileTabMsgFragment.O().f400832f;
            com.tencent.mm.protobuf.g gVar = (sjVar2 == null || (fkVar = sjVar2.f409898g) == null) ? null : fkVar.f399126d;
            if (!bizProfileDataFetcherP.f145203u) {
                bizProfileDataFetcherP.f145203u = true;
                c3.e(BizProfileDataFetcher.b(bizProfileDataFetcherP, 1, 0, gVar, 2, null), new hg3.k(bizProfileDataFetcherP), false, bizProfileDataFetcherP.f145191f);
            }
        }
        return oh5.f0.f319900a;
    }
}
