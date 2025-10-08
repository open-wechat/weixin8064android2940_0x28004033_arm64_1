package ig3;

import com.tencent.mm.modelbase.c3;
import com.tencent.mm.plugin.profile.ui.tab.data.BizProfileDataFetcher;
import com.tencent.mm.plugin.profile.ui.tab.list.BizProfileTabVideoFragment;
import wq4.fk;
import wq4.sj;

/* loaded from: classes13.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizProfileTabVideoFragment f269921d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(BizProfileTabVideoFragment bizProfileTabVideoFragment) {
        super(0);
        this.f269921d = bizProfileTabVideoFragment;
    }

    @Override // di5.a
    public Object invoke() {
        fk fkVar;
        fk fkVar2;
        BizProfileTabVideoFragment bizProfileTabVideoFragment = this.f269921d;
        sj sjVar = bizProfileTabVideoFragment.O().f400834h;
        if ((sjVar == null || (fkVar2 = sjVar.f409898g) == null || fkVar2.f399127e != 0) ? false : true) {
            BizProfileDataFetcher bizProfileDataFetcherP = bizProfileTabVideoFragment.P();
            sj sjVar2 = bizProfileTabVideoFragment.O().f400834h;
            com.tencent.mm.protobuf.g gVar = (sjVar2 == null || (fkVar = sjVar2.f409898g) == null) ? null : fkVar.f399126d;
            if (!bizProfileDataFetcherP.f145202t) {
                bizProfileDataFetcherP.f145202t = true;
                c3.e(BizProfileDataFetcher.b(bizProfileDataFetcherP, 2, 0, gVar, 2, null), new hg3.m(bizProfileDataFetcherP), false, bizProfileDataFetcherP.f145191f);
            }
        }
        return oh5.f0.f319900a;
    }
}
