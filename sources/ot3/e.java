package ot3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.yf5;

/* loaded from: classes.dex */
public final class e implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f322336d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f322337e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.o f322338f;

    public e(g gVar, di5.l lVar, com.tencent.mm.modelbase.o oVar) {
        this.f322336d = gVar;
        this.f322337e = lVar;
        this.f322338f = oVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public final void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$requestCgi$3");
        this.f322336d.setHasCallbackToQueue(true);
        if (str == null) {
            str = "";
        }
        com.tencent.mm.protobuf.f fVar = this.f322338f.f66621b.f66604a;
        this.f322337e.invoke(new b(i16, i17, str, fVar instanceof yf5 ? (yf5) fVar : null));
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$requestCgi$3");
    }
}
