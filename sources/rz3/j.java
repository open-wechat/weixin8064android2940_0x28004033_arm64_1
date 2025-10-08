package rz3;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.plugin.sns.model.j4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.c3;
import com.tencent.mm.plugin.sns.ui.widget.d3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import pw3.c1;
import pw3.d1;

/* loaded from: classes4.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f351196d;

    /* renamed from: e */
    public final /* synthetic */ ImproveContentView f351197e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(ImproveContentView improveContentView, Continuation continuation) {
        super(2, continuation);
        this.f351197e = improveContentView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$setContentLineCount$1");
        j jVar = new j(this.f351197e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$setContentLineCount$1");
        return jVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$setContentLineCount$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$setContentLineCount$1");
        Object objInvokeSuspend = ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$setContentLineCount$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$setContentLineCount$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar;
        int i16;
        kotlin.jvm.internal.f0 f0Var;
        kotlin.jvm.internal.h0 h0Var;
        String str;
        String str2 = "invokeSuspend";
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$setContentLineCount$1");
        uh5.a aVar2 = uh5.a.f373049d;
        int i17 = this.f351196d;
        if (i17 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
            ImproveContentView improveContentView = this.f351197e;
            int width = improveContentView.getWidth();
            kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
            long jCurrentTimeMillis = System.currentTimeMillis();
            qz3.y yVar = qz3.y.f341259a;
            CharSequence charSequenceM = ImproveContentView.m(improveContentView);
            SnsMethodCalculate.markStartTimeMs("generatePostContentForMeasure", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
            Context context = a3.f181960a;
            String strValueOf = String.valueOf(charSequenceM);
            c3.a();
            c3 c3Var = c3.f161246e;
            float fB = c3Var.b();
            SnsMethodCalculate.markStartTimeMs("getPostDescSpan", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescUtil");
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
            com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(com.tencent.mm.pluginsdk.ui.span.a0.k(context, true, strValueOf, (int) fB, 2, null, null, -1, true));
            SnsMethodCalculate.markEndTimeMs("getPostDescSpan", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescUtil");
            CharSequence charSequenceA = j4.f() > 0 ? d3.a(d0Var) : null;
            SnsMethodCalculate.markEndTimeMs("generatePostContentForMeasure", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
            h0Var2.f292782d = charSequenceA;
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            f0Var2.f292775d = yVar.g(improveContentView.getContentTv(), (CharSequence) h0Var2.f292782d, width);
            long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
            long jCurrentTimeMillis5 = System.currentTimeMillis();
            CharSequence charSequenceM2 = ImproveContentView.m(improveContentView);
            nz3.p pVarN = ImproveContentView.n(improveContentView);
            SnsMethodCalculate.markStartTimeMs("generateMainContentSpan", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
            if (x8.J0(charSequenceM2) || pVarN == null) {
                aVar = aVar2;
                i16 = width;
                f0Var = f0Var2;
                h0Var = h0Var2;
                SnsMethodCalculate.markEndTimeMs("generateMainContentSpan", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
            } else {
                aVar = aVar2;
                Bundle bundle = new Bundle();
                h0Var = h0Var2;
                i16 = width;
                bundle.putString("key_wxa_short_link_launch_scene", "TIME_LINE");
                com.tencent.mm.plugin.wallet_core.utils.s sVar = com.tencent.mm.plugin.wallet_core.utils.s.f170948a;
                SnsInfo snsInfoG1 = pVarN.g1();
                sVar.b(bundle, snsInfoG1 != null ? snsInfoG1.getUserName() : null);
                bundle.putInt("ShareScene", 3);
                bundle.putString("serverMsgID", pVarN.f1());
                bundle.putString("msgUsername", pVarN.g1().getUserName());
                bundle.putString("ShareSceneId", pVarN.g1().getUserName() + '#' + pVarN.f1());
                f0Var = f0Var2;
                bundle.putLong("CreateTime", (long) pVarN.g1().getCreateTime());
                bundle.putInt("TimelineEnterSource", 1);
                bundle.putInt("SnsContentType", pVarN.g1().field_type);
                bundle.putInt("SnsLocalId", (int) pVarN.Z0());
                Context context2 = a3.f181960a;
                String strValueOf2 = String.valueOf(charSequenceM2);
                c3.a();
                charSequenceM2 = j4.f() > 0 ? d3.a(d3.b(context2, strValueOf2, c3Var.b(), bundle, pVarN.g1().field_snsId, 2)) : null;
                SnsMethodCalculate.markEndTimeMs("generateMainContentSpan", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
            }
            SnsMethodCalculate.markStartTimeMs("access$setContent$p", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
            improveContentView.f159224u = charSequenceM2;
            SnsMethodCalculate.markEndTimeMs("access$setContent$p", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
            c1 c1Var = d1.f331405a;
            nz3.p pVarN2 = ImproveContentView.n(improveContentView);
            c1Var.g(pVarN2 != null ? pVarN2.g1() : null, ImproveContentView.m(improveContentView));
            long jCurrentTimeMillis6 = System.currentTimeMillis() - jCurrentTimeMillis5;
            SnsMethodCalculate.markStartTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
            SnsMethodCalculate.markEndTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
            StringBuilder sb6 = new StringBuilder();
            nz3.p pVarN3 = ImproveContentView.n(improveContentView);
            sb6.append(pVarN3 != null ? pVarN3.f1() : null);
            sb6.append(" createTempCost:");
            sb6.append(jCurrentTimeMillis2);
            sb6.append(", span cost:");
            sb6.append(jCurrentTimeMillis6);
            sb6.append(", measureLineCost:");
            sb6.append(jCurrentTimeMillis4);
            sb6.append(", lineCount:");
            kotlin.jvm.internal.f0 f0Var3 = f0Var;
            sb6.append(f0Var3.f292775d);
            m2.j(improveContentView.f159216m, sb6.toString(), null);
            kotlinx.coroutines.o0 o0Var = p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            i iVar = new i(i16, this.f351197e, f0Var3, h0Var, null);
            this.f351196d = 1;
            Object objG = kotlinx.coroutines.l.g(f3Var, iVar, this);
            uh5.a aVar3 = aVar;
            if (objG == aVar3) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$setContentLineCount$1");
                return aVar3;
            }
            str2 = "invokeSuspend";
            str = "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$setContentLineCount$1";
        } else {
            if (i17 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$setContentLineCount$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            str = "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$setContentLineCount$1";
        }
        oh5.f0 f0Var4 = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs(str2, str);
        return f0Var4;
    }
}
