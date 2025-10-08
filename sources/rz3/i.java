package rz3;

import com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f351191d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImproveContentView f351192e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f351193f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f351194g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(int i16, ImproveContentView improveContentView, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f351191d = i16;
        this.f351192e = improveContentView;
        this.f351193f = f0Var;
        this.f351194g = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$setContentLineCount$1$1");
        i iVar = new i(this.f351191d, this.f351192e, this.f351193f, this.f351194g, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$setContentLineCount$1$1");
        return iVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$setContentLineCount$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$setContentLineCount$1$1");
        i iVar = (i) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        iVar.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$setContentLineCount$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$setContentLineCount$1$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$setContentLineCount$1$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ImproveContentView improveContentView = this.f351192e;
        int width = improveContentView.getWidth();
        int i16 = this.f351191d;
        kotlin.jvm.internal.f0 f0Var = this.f351193f;
        if (i16 != width) {
            f0Var.f292775d = qz3.y.f341259a.g(improveContentView.getContentTv(), (CharSequence) this.f351194g.f292782d, improveContentView.getWidth());
            SnsMethodCalculate.markStartTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
            SnsMethodCalculate.markEndTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
            StringBuilder sb6 = new StringBuilder();
            nz3.p pVarN = ImproveContentView.n(improveContentView);
            sb6.append(pVarN != null ? pVarN.f1() : null);
            sb6.append(", ");
            sb6.append(i16);
            sb6.append(", ");
            sb6.append(improveContentView.getWidth());
            sb6.append(", lineCount:");
            sb6.append(f0Var.f292775d);
            m2.j(improveContentView.f159216m, sb6.toString(), null);
        }
        int i17 = f0Var.f292775d;
        SnsMethodCalculate.markStartTimeMs("access$switchShrinkModeWithLineCount", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        SnsMethodCalculate.markStartTimeMs("switchShrinkModeWithLineCount", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        if (i17 > 5) {
            improveContentView.getContentTv().setMaxLines(5);
            ImproveTextView improveTextView = improveContentView.f159221r;
            if (improveTextView == null) {
                kotlin.jvm.internal.o.o("opTv");
                throw null;
            }
            improveTextView.setTag(2);
            ImproveTextView improveTextView2 = improveContentView.f159221r;
            if (improveTextView2 == null) {
                kotlin.jvm.internal.o.o("opTv");
                throw null;
            }
            improveTextView2.setText(improveContentView.f159217n);
            ImproveTextView improveTextView3 = improveContentView.f159221r;
            if (improveTextView3 == null) {
                kotlin.jvm.internal.o.o("opTv");
                throw null;
            }
            improveTextView3.setVisibility(0);
            improveContentView.getContentTv().setOnClickListener(new o(improveContentView));
        } else {
            improveContentView.getContentTv().setMaxLines(5);
            ImproveTextView improveTextView4 = improveContentView.f159221r;
            if (improveTextView4 == null) {
                kotlin.jvm.internal.o.o("opTv");
                throw null;
            }
            improveTextView4.setVisibility(8);
            improveContentView.getContentTv().setOnClickListener(null);
        }
        SnsMethodCalculate.markEndTimeMs("switchShrinkModeWithLineCount", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        SnsMethodCalculate.markEndTimeMs("access$switchShrinkModeWithLineCount", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        improveContentView.getContentTv().setCustomText(ImproveContentView.m(improveContentView));
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$setContentLineCount$1$1");
        return f0Var2;
    }
}
