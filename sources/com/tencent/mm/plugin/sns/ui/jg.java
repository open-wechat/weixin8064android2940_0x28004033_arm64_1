package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import wq4.xd0;

/* loaded from: classes4.dex */
public final class jg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsEcsShareTailView f159577d;

    /* renamed from: e */
    public final /* synthetic */ xd0 f159578e;

    /* renamed from: f */
    public final /* synthetic */ String f159579f;

    /* renamed from: g */
    public final /* synthetic */ long f159580g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jg(SnsEcsShareTailView snsEcsShareTailView, xd0 xd0Var, String str, long j16) {
        super(0);
        this.f159577d = snsEcsShareTailView;
        this.f159578e = xd0Var;
        this.f159579f = str;
        this.f159580g = j16;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsEcsShareTailView$bindEcsShareInfo$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsEcsShareTailView$bindEcsShareInfo$2");
        int i16 = SnsEcsShareTailView.f157391f;
        SnsMethodCalculate.markStartTimeMs("access$requestProductCardInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsShareTailView");
        SnsEcsShareTailView snsEcsShareTailView = this.f159577d;
        snsEcsShareTailView.getClass();
        SnsMethodCalculate.markStartTimeMs("requestProductCardInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsShareTailView");
        ox.o1 o1Var = (ox.o1) bv4.n0.c(ox.o1.class);
        Context context = snsEcsShareTailView.getContext();
        nx.l lVar = (nx.l) o1Var;
        lVar.getClass();
        xd0 shareInfo = this.f159578e;
        kotlin.jvm.internal.o.g(shareInfo, "shareInfo");
        String str = this.f159579f;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || wk5.i0.o(str, "0", false, 2, null)) {
            com.tencent.mm.sdk.platformtools.m2.j("Ecs.EcsCardMgrService", "requestProductCardInfo snsId nil", null);
        } else {
            String strFa = lVar.fa(str, this.f159580g);
            com.tencent.mm.sdk.platformtools.m2.j("Ecs.EcsCardMgrService", "requestProductCardInfo productId:" + shareInfo.f414220f + " lastGmsgId:" + shareInfo.f414222h + " gMsgId:" + strFa, null);
            if (context == null) {
                context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            }
            kotlinx.coroutines.l.d(context instanceof androidx.lifecycle.y ? new LifecycleScope("Ecs.EcsCardMgrService", (androidx.lifecycle.y) context, 0, 4, null) : kotlinx.coroutines.h2.f293122d, null, null, new nx.j(shareInfo, strFa, null), 3, null);
        }
        SnsMethodCalculate.markEndTimeMs("requestProductCardInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsShareTailView");
        SnsMethodCalculate.markEndTimeMs("access$requestProductCardInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsShareTailView");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsEcsShareTailView$bindEcsShareInfo$2");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsEcsShareTailView$bindEcsShareInfo$2");
        return f0Var;
    }
}
