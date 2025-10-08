package lz3;

import android.content.res.Resources;
import c75.s0;
import com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import oh5.f0;

/* loaded from: classes4.dex */
public final class a extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveItemFooter f301540d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ImproveItemFooter improveItemFooter) {
        super(1);
        this.f301540d = improveItemFooter;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        nz3.p pVarK;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$1");
        String localId = (String) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$1");
        kotlin.jvm.internal.o.g(localId, "localId");
        ImproveItemFooter improveItemFooter = this.f301540d;
        pz3.a aVarB = ImproveItemFooter.b(improveItemFooter);
        if (kotlin.jvm.internal.o.b(localId, (aVarB == null || (pVarK = aVarB.k()) == null) ? null : pVarK.c1())) {
            SnsMethodCalculate.markStartTimeMs("access$getHolder$p", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
            s0 s0Var = improveItemFooter.f159173d;
            SnsMethodCalculate.markEndTimeMs("access$getHolder$p", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
            if (s0Var != null && ImproveItemFooter.b(improveItemFooter) != null) {
                SnsMethodCalculate.markStartTimeMs("access$getHolder$p", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
                s0 s0Var2 = improveItemFooter.f159173d;
                SnsMethodCalculate.markEndTimeMs("access$getHolder$p", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
                kotlin.jvm.internal.o.d(s0Var2);
                pz3.a aVarB2 = ImproveItemFooter.b(improveItemFooter);
                kotlin.jvm.internal.o.d(aVarB2);
                SnsMethodCalculate.markStartTimeMs("access$getPosition$p", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
                int i16 = improveItemFooter.f159176g;
                SnsMethodCalculate.markEndTimeMs("access$getPosition$p", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
                SnsMethodCalculate.markStartTimeMs("access$getViewType$p", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
                int i17 = improveItemFooter.f159175f;
                SnsMethodCalculate.markEndTimeMs("access$getViewType$p", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
                improveItemFooter.h(s0Var2, aVarB2, i16, i17);
            }
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$1");
        return f0Var;
    }
}
