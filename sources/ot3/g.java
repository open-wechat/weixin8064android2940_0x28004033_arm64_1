package ot3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public final class g extends n1 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f322340d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f322341e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.o f322342f;

    public g(int i16, com.tencent.mm.modelbase.o oVar) {
        this.f322341e = i16;
        this.f322342f = oVar;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$requestCgi$netScene$1");
        this.f322340d = u0Var;
        int iDispatch = dispatch(sVar, this.f322342f, new f(this));
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$requestCgi$netScene$1");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$requestCgi$netScene$1");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$requestCgi$netScene$1");
        return this.f322341e;
    }
}
