package pz3;

import com.tencent.mm.plugin.sns.model.h3;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes4.dex */
public final class h extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final h f331944d = new h();

    public h() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveOnlineRepository$doFirstPageRequest$2$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveOnlineRepository$doFirstPageRequest$2$1");
        h3.P("@__weixintimtline");
        m2.s("MicroMsg.Improve.DataFlow", "doFirstPageRequest cancel", null);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveOnlineRepository$doFirstPageRequest$2$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveOnlineRepository$doFirstPageRequest$2$1");
        return f0Var;
    }
}
