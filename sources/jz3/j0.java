package jz3;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import dz0.w8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import pp2.k4;
import pp2.q6;
import wq4.um2;

/* loaded from: classes4.dex */
public final class j0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f285016d;

    /* renamed from: e, reason: collision with root package name */
    public Object f285017e;

    /* renamed from: f, reason: collision with root package name */
    public int f285018f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n0 f285019g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ um2 f285020h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(n0 n0Var, um2 um2Var, Continuation continuation) {
        super(2, continuation);
        this.f285019g = n0Var;
        this.f285020h = um2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1");
        j0 j0Var = new j0(this.f285019g, this.f285020h, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1");
        return j0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1");
        Object objInvokeSuspend = ((j0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1");
        return objInvokeSuspend;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v36, types: [pp2.q6] */
    /* JADX WARN: Type inference failed for: r0v43, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11, types: [pp2.k4] */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.lang.Object, pp2.k4] */
    /* JADX WARN: Type inference failed for: r9v14 */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Integer num;
        um2 um2Var;
        String str;
        Object obj2;
        n0 n0Var;
        String str2;
        Object objMa;
        String str3;
        ?? r96;
        n0 n0Var2;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f285018f;
        um2 um2Var2 = this.f285020h;
        n0 n0Var3 = this.f285019g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            n0Var3.x("MicroMsg.Improve.FinderMediaTimelineItem", "play 2");
            FrameLayout frameLayoutY = n0.Y(n0Var3);
            Object objFindViewWithTag = frameLayoutY != null ? frameLayoutY.findViewWithTag("sns_video_preview_view_tag") : null;
            k4 k4Var = objFindViewWithTag instanceof k4 ? (k4) objFindViewWithTag : null;
            SnsMethodCalculate.markStartTimeMs("access$setPlayerView$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            n0Var3.D1 = k4Var;
            SnsMethodCalculate.markEndTimeMs("access$setPlayerView$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            n0Var3.x("MicroMsg.Improve.FinderMediaTimelineItem", "play 3");
            Object objV = n0.V(n0Var3);
            View view = objV instanceof View ? (View) objV : null;
            Object tag = view != null ? view.getTag(R.id.s6u) : null;
            String str4 = tag instanceof String ? (String) tag : null;
            if (n0.V(n0Var3) != null && TextUtils.equals(um2Var2.getString(0), str4)) {
                StringBuilder sb6 = new StringBuilder("play ");
                sb6.append(n0.V(n0Var3));
                sb6.append(' ');
                k4 k4VarV = n0.V(n0Var3);
                sb6.append(k4VarV != null ? Boolean.valueOf(k4VarV.isPlaying()) : null);
                sb6.append(" reuse.");
                n0Var3.x("MicroMsg.Improve.FinderMediaTimelineItem", sb6.toString());
                k4 k4VarV2 = n0.V(n0Var3);
                if (k4VarV2 != null) {
                    k4VarV2.play();
                }
                oh5.f0 f0Var = oh5.f0.f319900a;
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1");
                return f0Var;
            }
            if (!TextUtils.isEmpty(str4)) {
                SnsMethodCalculate.markStartTimeMs("access$stopPlay", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
                n0Var3.d0();
                SnsMethodCalculate.markEndTimeMs("access$stopPlay", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            }
            y00.v0 v0Var = (y00.v0) bv4.n0.c(y00.v0.class);
            if (v0Var == null) {
                num = null;
                r96 = num;
                int i17 = n0.F1;
                SnsMethodCalculate.markStartTimeMs("access$setPlayerView$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
                n0Var3.D1 = r96;
                SnsMethodCalculate.markEndTimeMs("access$setPlayerView$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
                oh5.f0 f0Var2 = oh5.f0.f319900a;
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1");
                return f0Var2;
            }
            long jY = ah0.v.Y(um2Var2.getString(0));
            String string = um2Var2.getString(8);
            if (string == null) {
                string = "";
            }
            h0 h0Var = new h0(n0Var3);
            this.f285016d = str4;
            this.f285017e = n0Var3;
            this.f285018f = 1;
            um2Var = um2Var2;
            str = "MicroMsg.Improve.FinderMediaTimelineItem";
            obj2 = "sns_video_preview_view_tag";
            n0Var = n0Var3;
            str2 = "play ";
            String str5 = str4;
            num = null;
            objMa = ((w8) v0Var).ma(jY, string, 38, 0L, null, h0Var, this);
            if (objMa == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1");
                return aVar;
            }
            str3 = str5;
            n0Var3 = n0Var;
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1");
                throw illegalStateException;
            }
            n0 n0Var4 = (n0) this.f285017e;
            str3 = (String) this.f285016d;
            ResultKt.throwOnFailure(obj);
            um2Var = um2Var2;
            str = "MicroMsg.Improve.FinderMediaTimelineItem";
            obj2 = "sns_video_preview_view_tag";
            n0Var = n0Var3;
            str2 = "play ";
            num = null;
            n0Var3 = n0Var4;
            objMa = obj;
        }
        ?? r97 = (k4) objMa;
        if (r97 != 0) {
            ?? r06 = r97 instanceof q6 ? (q6) r97 : num;
            if (r06 != 0) {
                n0Var2 = n0Var;
                r06.setFluentSwitchCompleteCallback(new i0(n0Var2));
            } else {
                n0Var2 = n0Var;
            }
            int i18 = n0.F1;
            SnsMethodCalculate.markStartTimeMs("access$dismissLoading", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            n0Var2.c0();
            SnsMethodCalculate.markEndTimeMs("access$dismissLoading", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
            FrameLayout frameLayoutY2 = n0.Y(n0Var2);
            if (frameLayoutY2 != null) {
                frameLayoutY2.setAlpha(0.0f);
            }
            View view2 = (View) r97;
            view2.setTag(obj2);
            view2.setTag(R.id.s6u, um2Var.getString(0));
            FrameLayout frameLayoutY3 = n0.Y(n0Var2);
            if (frameLayoutY3 != null) {
                frameLayoutY3.addView(view2, new FrameLayout.LayoutParams(-1, -1));
            }
            k4.o(r97, num, 1, num);
            n0Var2.x(str, str2 + r97 + ' ' + str3 + ' ' + n0.V(n0Var2));
            r96 = r97;
        } else {
            r96 = num;
        }
        int i172 = n0.F1;
        SnsMethodCalculate.markStartTimeMs("access$setPlayerView$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        n0Var3.D1 = r96;
        SnsMethodCalculate.markEndTimeMs("access$setPlayerView$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem");
        oh5.f0 f0Var22 = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$play$1");
        return f0Var22;
    }
}
