package jz3;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.SnsTranslateResultView;
import com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI;
import com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView;
import com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC;
import com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemHeader;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.p5;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import kotlin.coroutines.Continuation;
import vj.q8;
import wq4.q84;

/* loaded from: classes4.dex */
public abstract class g2 extends w1 implements s0 {
    public ImproveInteractionLayout U;
    public SnsTranslateResultView V;
    public pz3.a W;

    /* renamed from: p0 */
    public c75.s0 f284977p0;

    /* renamed from: x0 */
    public int f284978x0;

    /* renamed from: y0 */
    public boolean f284979y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public final void A() {
        int iIntValue;
        SnsMethodCalculate.markStartTimeMs("updateCheckEnableLargeUI", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        SnsMethodCalculate.markStartTimeMs("getEnableLargeUI", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveConfigUIC$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getEnableLargeUI$cp", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveConfigUIC");
        boolean z16 = com.tencent.mm.plugin.sns.ui.improve.component.m.f159050d;
        SnsMethodCalculate.markEndTimeMs("access$getEnableLargeUI$cp", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveConfigUIC");
        SnsMethodCalculate.markEndTimeMs("getEnableLargeUI", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveConfigUIC$Companion");
        SnsMethodCalculate.markStartTimeMs("getRightPanelLayoutWidth", "com.tencent.mm.plugin.sns.ui.improve.item.large.IImproveEnableLargeUI");
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("getLARGE_RIGHT_PANEL_LAYOUT_WIDTH", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild$Companion");
            SnsMethodCalculate.markStartTimeMs("access$getLARGE_RIGHT_PANEL_LAYOUT_WIDTH$delegate$cp", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
            oh5.g gVar = w1.P;
            SnsMethodCalculate.markEndTimeMs("access$getLARGE_RIGHT_PANEL_LAYOUT_WIDTH$delegate$cp", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
            iIntValue = ((Number) ((oh5.n) gVar).getValue()).intValue();
            SnsMethodCalculate.markEndTimeMs("getLARGE_RIGHT_PANEL_LAYOUT_WIDTH", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild$Companion");
            SnsMethodCalculate.markEndTimeMs("getRightPanelLayoutWidth", "com.tencent.mm.plugin.sns.ui.improve.item.large.IImproveEnableLargeUI");
        } else {
            SnsMethodCalculate.markEndTimeMs("getRightPanelLayoutWidth", "com.tencent.mm.plugin.sns.ui.improve.item.large.IImproveEnableLargeUI");
            iIntValue = -1;
        }
        ViewGroup.LayoutParams layoutParams = getRightPanelLayout().getLayoutParams();
        layoutParams.width = iIntValue;
        getRightPanelLayout().setLayoutParams(layoutParams);
        ViewGroup contentContainer = getContentContainer();
        if (contentContainer != null) {
            ViewGroup.LayoutParams layoutParams2 = contentContainer.getLayoutParams();
            kotlin.jvm.internal.o.f(layoutParams2, "getLayoutParams(...)");
            SnsMethodCalculate.markStartTimeMs("updateContentLayoutParams", "com.tencent.mm.plugin.sns.ui.improve.item.large.IImproveEnableLargeUI");
            layoutParams2.width = z16 ? -2 : -1;
            if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                if (z16) {
                    ((LinearLayout.LayoutParams) layoutParams2).gravity = 1;
                } else {
                    ((LinearLayout.LayoutParams) layoutParams2).gravity = 0;
                }
            } else if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                if (z16) {
                    ((RelativeLayout.LayoutParams) layoutParams2).addRule(14);
                } else {
                    ((RelativeLayout.LayoutParams) layoutParams2).removeRule(14);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Improve.TimelineItemBuild", "updateContentLayoutParams: enableLargeUI=" + z16 + ',', null);
            SnsMethodCalculate.markEndTimeMs("updateContentLayoutParams", "com.tencent.mm.plugin.sns.ui.improve.item.large.IImproveEnableLargeUI");
            contentContainer.setLayoutParams(layoutParams2);
        }
        SnsMethodCalculate.markEndTimeMs("updateCheckEnableLargeUI", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
    }

    @Override // jz3.s0
    public void a() {
        SnsMethodCalculate.markStartTimeMs("hideDivider", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        View divider = getDivider();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(divider, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/item/ImproveTimelineItemMeasure", "hideDivider", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        divider.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(divider, "com/tencent/mm/plugin/sns/ui/improve/item/ImproveTimelineItemMeasure", "hideDivider", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SnsMethodCalculate.markEndTimeMs("hideDivider", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
    }

    @Override // jz3.s0
    public void b() {
        nz3.p pVarK;
        SnsMethodCalculate.markStartTimeMs("realTimeUpdate", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        pz3.a aVar = this.W;
        if (aVar == null || (pVarK = aVar.k()) == null) {
            SnsMethodCalculate.markEndTimeMs("realTimeUpdate", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
            return;
        }
        TextView publishTimeText = getPublishTimeText();
        if (publishTimeText != null) {
            publishTimeText.setText(pVarK.l1());
        }
        SnsMethodCalculate.markStartTimeMs("enableShowDebugLabel", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        boolean z16 = b04.a.f10579c;
        SnsMethodCalculate.markEndTimeMs("enableShowDebugLabel", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        if (z16) {
            getDebugLabel().setText(y() + " - " + pVarK.Z0() + " - " + pVarK.f1());
            if (getViewType() == 38) {
                q84 q84VarW0 = pVarK.W0();
                if (q84VarW0 == null) {
                    SnsMethodCalculate.markEndTimeMs("realTimeUpdate", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
                    return;
                }
                getDebugLabel().append("\n");
                getDebugLabel().append("media:" + q84VarW0.f408099d);
            }
        }
        SnsMethodCalculate.markEndTimeMs("realTimeUpdate", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
    }

    @Override // jz3.s0
    public void f() {
        SnsMethodCalculate.markStartTimeMs("viewRecycleInMain", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        SnsMethodCalculate.markEndTimeMs("viewRecycleInMain", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
    }

    public final ImproveInteractionLayout getCommentView() {
        SnsMethodCalculate.markStartTimeMs("getCommentView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        ImproveInteractionLayout improveInteractionLayout = this.U;
        SnsMethodCalculate.markEndTimeMs("getCommentView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        return improveInteractionLayout;
    }

    public final SnsTranslateResultView getContentTranslateResultText() {
        SnsMethodCalculate.markStartTimeMs("getContentTranslateResultText", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        SnsTranslateResultView snsTranslateResultView = this.V;
        SnsMethodCalculate.markEndTimeMs("getContentTranslateResultText", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        return snsTranslateResultView;
    }

    public final pz3.a getData() {
        SnsMethodCalculate.markStartTimeMs("getData", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        pz3.a aVar = this.W;
        SnsMethodCalculate.markEndTimeMs("getData", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        return aVar;
    }

    public final c75.s0 getHolder() {
        SnsMethodCalculate.markStartTimeMs("getHolder", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        c75.s0 s0Var = this.f284977p0;
        SnsMethodCalculate.markEndTimeMs("getHolder", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        return s0Var;
    }

    public final int getSnsPosition() {
        SnsMethodCalculate.markStartTimeMs("getSnsPosition", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        int i16 = this.f284978x0;
        SnsMethodCalculate.markEndTimeMs("getSnsPosition", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        return i16;
    }

    public Object h(Continuation continuation) {
        nz3.p pVarK;
        nz3.p pVarK2;
        SnsMethodCalculate.markStartTimeMs("onViewRecycled", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        SnsMethodCalculate.markStartTimeMs("onViewRecycled$suspendImpl", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        x("MicroMsg.Improve.TimelineItemMeasure", "[" + hashCode() + "] onViewRecycled");
        ImproveItemHeader itemHeader = getItemHeader();
        pz3.a aVar = this.W;
        itemHeader.getClass();
        SnsMethodCalculate.markStartTimeMs("onViewRecycled", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemHeader");
        if (itemHeader.getContext() instanceof ImproveSnsTimelineUI) {
            ImproveUnreadTierView improveUnreadTierView = itemHeader.f159190d;
            improveUnreadTierView.getClass();
            SnsMethodCalculate.markStartTimeMs("onViewRecycled", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView");
            Context context = improveUnreadTierView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ImproveUnreadUIC improveUnreadUIC = (ImproveUnreadUIC) zVar.a((AppCompatActivity) context).a(ImproveUnreadUIC.class);
            improveUnreadUIC.getClass();
            SnsMethodCalculate.markStartTimeMs("removeObserver", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
            improveUnreadUIC.f159115i.remove(improveUnreadTierView);
            SnsMethodCalculate.markEndTimeMs("removeObserver", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
            SnsMethodCalculate.markEndTimeMs("onViewRecycled", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView");
            hz3.e eVar = hz3.e.f265863a;
            long jG0 = (aVar == null || (pVarK = aVar.k()) == null) ? -1L : pVarK.G0();
            SnsMethodCalculate.markStartTimeMs("detachFeedId", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
            hz3.e.f265872j.remove(Long.valueOf(jG0));
            SnsMethodCalculate.markEndTimeMs("detachFeedId", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
            SnsMethodCalculate.markEndTimeMs("onViewRecycled", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemHeader");
        } else {
            SnsMethodCalculate.markEndTimeMs("onViewRecycled", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemHeader");
        }
        getItemFooter().i(this.W);
        ImproveInteractionLayout improveInteractionLayout = this.U;
        if (improveInteractionLayout != null) {
            improveInteractionLayout.reset();
        }
        pz3.a aVar2 = this.W;
        qz3.l.b((aVar2 == null || (pVarK2 = aVar2.k()) == null) ? null : pVarK2.f1());
        SnsMethodCalculate.markEndTimeMs("onViewRecycled$suspendImpl", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("onViewRecycled", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        return f0Var;
    }

    public final void n() {
        nz3.p pVarK;
        SnsMethodCalculate.markStartTimeMs("checkRefreshSpringUIStyle", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        pz3.a aVar = this.W;
        if (aVar == null || (pVarK = aVar.k()) == null) {
            SnsMethodCalculate.markEndTimeMs("checkRefreshSpringUIStyle", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
            return;
        }
        pw3.c1 c1Var = pw3.d1.f331405a;
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Drawable drawableK = c1Var.k(context, pVarK.m1());
        SnsMethodCalculate.markStartTimeMs("replaceCommentIcon", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        getCommentImage().setImageDrawable(drawableK);
        SnsMethodCalculate.markEndTimeMs("replaceCommentIcon", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        ImproveInteractionLayout improveInteractionLayout = this.U;
        if (improveInteractionLayout != null) {
            SnsMethodCalculate.markStartTimeMs("containerView", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
            View viewFindViewById = improveInteractionLayout.findViewById(R.id.r33);
            view = viewFindViewById instanceof View ? viewFindViewById : null;
            SnsMethodCalculate.markEndTimeMs("containerView", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout");
        }
        if (this.f284979y0) {
            if (view != null) {
                view.setBackground(is4.a.i(getContext(), R.drawable.a5c));
            }
        } else if (view != null) {
            view.setBackground(is4.a.i(getContext(), R.drawable.adw));
        }
        WeImageView weImageView = (WeImageView) getDelIconStub().findViewById(R.id.pi);
        if (weImageView != null) {
            weImageView.setIconColor(is4.a.d(getContext(), c1Var.m(pVarK.m1())));
        }
        WeImageView weImageView2 = (WeImageView) getGroupImageStub().findViewById(R.id.pt);
        if (weImageView2 != null) {
            weImageView2.setIconColor(is4.a.d(getContext(), c1Var.o(pVarK.m1())));
        }
        WeImageView weImageView3 = (WeImageView) getStarIconStub().findViewById(R.id.r_);
        if (weImageView3 != null) {
            weImageView3.setIconColor(is4.a.d(getContext(), c1Var.s(pVarK.m1())));
        }
        SnsMethodCalculate.markEndTimeMs("checkRefreshSpringUIStyle", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
    }

    public void o() {
        SnsMethodCalculate.markStartTimeMs("customLayoutMeasureForReuse", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        SnsMethodCalculate.markEndTimeMs("customLayoutMeasureForReuse", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        super.onConfigurationChanged(configuration);
        A();
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
    }

    public final boolean p(pz3.a item) {
        nz3.p pVarK;
        nz3.p pVarK2;
        nz3.p pVarK3;
        SnsMethodCalculate.markStartTimeMs("isItemChanged", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        kotlin.jvm.internal.o.g(item, "item");
        String strF1 = item.k().f1();
        pz3.a aVar = this.W;
        String strF12 = null;
        if (!kotlin.jvm.internal.o.b(strF1, (aVar == null || (pVarK3 = aVar.k()) == null) ? null : pVarK3.f1())) {
            String strF13 = item.k().f1();
            pz3.a aVar2 = this.W;
            if (aVar2 != null && (pVarK = aVar2.k()) != null) {
                strF12 = pVarK.f1();
            }
            boolean z16 = !kotlin.jvm.internal.o.b(strF13, strF12);
            SnsMethodCalculate.markEndTimeMs("isItemChanged", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
            return z16;
        }
        pz3.a aVar3 = this.W;
        boolean z17 = false;
        if (aVar3 != null && (pVarK2 = aVar3.k()) != null && item.k().getCreateTime() == pVarK2.getCreateTime()) {
            z17 = true;
        }
        boolean z18 = !z17;
        SnsMethodCalculate.markEndTimeMs("isItemChanged", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        return z18;
    }

    public void q() {
        nz3.p pVarK;
        SnsMethodCalculate.markStartTimeMs("layoutCommentView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        pz3.a aVar = this.W;
        if (aVar == null || (pVarK = aVar.k()) == null) {
            SnsMethodCalculate.markEndTimeMs("layoutCommentView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
            return;
        }
        i04.c cVar = SnsJankActivity.f159934t;
        cVar.a(name(), "layoutCommentView");
        int iB = pVarK.Y0().b();
        int size = pVarK.getCommentList().size();
        x("MicroMsg.Improve.TimelineItemMeasure", "like size:" + iB + " comment size:" + size);
        if (iB > 0 || size > 0) {
            SnsMethodCalculate.markStartTimeMs("buildCommentView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
            if (this.U == null) {
                d04.g gVar = d04.g.f207349a;
                Context context = getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                this.U = (ImproveInteractionLayout) gVar.a(ImproveInteractionLayout.class, context);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                n1 n1Var = w1.F;
                layoutParams.setMargins(0, n1Var.g(), 0, n1Var.b());
                getCommentContainer().addView(this.U, layoutParams);
            }
            SnsMethodCalculate.markEndTimeMs("buildCommentView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
            ImproveInteractionLayout improveInteractionLayout = this.U;
            if (improveInteractionLayout != null) {
                improveInteractionLayout.setupLayout(pVarK);
            }
        } else {
            d04.g.f207349a.b(this.U);
            this.U = null;
        }
        cVar.b(name());
        SnsMethodCalculate.markEndTimeMs("layoutCommentView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
    }

    public void r() {
        nz3.p pVarK;
        Boolean bool;
        String str;
        SnsMethodCalculate.markStartTimeMs("loadAppNameView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        pz3.a aVar = this.W;
        if (aVar == null || (pVarK = aVar.k()) == null) {
            SnsMethodCalculate.markEndTimeMs("loadAppNameView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
            return;
        }
        boolean z16 = ((pa0.z2) ((q8) bv4.n0.c(q8.class))).fa() || !(pVarK.Q0() != null && kotlin.jvm.internal.o.b(pVarK.Q0(), getContext().getString(R.string.j33)));
        SnsMethodCalculate.markStartTimeMs("getShowAppName", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        if (pVarK.D1 == null) {
            pVarK.y1();
        }
        Boolean bool2 = pVarK.D1;
        SnsMethodCalculate.markEndTimeMs("getShowAppName", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        Boolean bool3 = Boolean.TRUE;
        if (kotlin.jvm.internal.o.b(bool2, bool3) && getViewType() != 22 && z16) {
            if (getAppNameStub() instanceof ViewStub) {
                bool = bool3;
                str = "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo";
                TextView textViewL = w1.l(this, false, R.color.a62, R.dimen.j4, true, 0, 0, null, 112, null);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
                layoutParams.setMargins(0, is4.a.h(getContext(), R.dimen.j3), 0, 0);
                View appNameStub = getAppNameStub();
                kotlin.jvm.internal.o.e(appNameStub, "null cannot be cast to non-null type android.view.ViewStub");
                f04.d.a((ViewStub) appNameStub, textViewL, layoutParams);
                setAppNameStub(textViewL);
            } else {
                bool = bool3;
                str = "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo";
            }
            TimeLineObject timeLineObjectM1 = pVarK.m1();
            CharSequence charSequenceQ0 = pVarK.Q0();
            if (charSequenceQ0 == null) {
                charSequenceQ0 = "";
            }
            SpannableString spannableString = new SpannableString(charSequenceQ0);
            oh5.l[] lVarArr = new oh5.l[6];
            lVarArr[0] = new oh5.l("sessionid_sns", ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).sa());
            lVarArr[1] = new oh5.l("sns_objecttype", Integer.valueOf(pVarK.m1().ContentObj.f408747e));
            lVarArr[2] = new oh5.l("username_sns", pVarK.getUserName());
            lVarArr[3] = new oh5.l("publishid_sns", pVarK.f1());
            lVarArr[4] = new oh5.l("sns_scene", 1);
            int i16 = timeLineObjectM1.publicBrandContactType;
            lVarArr[5] = new oh5.l("sns_feed_source", Integer.valueOf(i16 != 2 ? i16 == 1 ? 3 : 0 : 2));
            Map mapJ = ph5.c1.j(lVarArr);
            kq1.a aVar2 = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar2.pe(getAppNameStub(), "sns_feed_tail");
            aVar2.Xd(getAppNameStub(), mapJ);
            aVar2.ae(getAppNameStub(), 40, 33050);
            spannableString.setSpan(new d2(pVarK, this), 0, spannableString.length(), 33);
            View appNameStub2 = getAppNameStub();
            kotlin.jvm.internal.o.e(appNameStub2, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView = (TextView) appNameStub2;
            textView.setClickable(true);
            String str2 = str;
            SnsMethodCalculate.markStartTimeMs("getAppTailClickable", str2);
            if (pVarK.E1 == null) {
                pVarK.y1();
            }
            Boolean bool4 = pVarK.E1;
            SnsMethodCalculate.markEndTimeMs("getAppTailClickable", str2);
            if (kotlin.jvm.internal.o.b(bool4, bool) || kotlin.jvm.internal.o.b("wx7fa037cc7dfabad5", timeLineObjectM1.AppInfo.f397209d)) {
                textView.setTextColor(is4.a.d(getContext(), R.color.a62));
                getAppNameStub().setOnTouchListener(new p5());
            } else {
                textView.setTextColor(is4.a.d(getContext(), R.color.a5w));
                getAppNameStub().setOnTouchListener(null);
            }
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setText(spannableString, TextView.BufferType.SPANNABLE);
            textView.setContentDescription(spannableString);
            View appNameStub3 = getAppNameStub();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(appNameStub3, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/item/ImproveTimelineItemMeasure", "loadAppNameView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            appNameStub3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(appNameStub3, "com/tencent/mm/plugin/sns/ui/improve/item/ImproveTimelineItemMeasure", "loadAppNameView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (!(getAppNameStub() instanceof ViewStub)) {
            View appNameStub4 = getAppNameStub();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(appNameStub4, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/improve/item/ImproveTimelineItemMeasure", "loadAppNameView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            appNameStub4.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(appNameStub4, "com/tencent/mm/plugin/sns/ui/improve/item/ImproveTimelineItemMeasure", "loadAppNameView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("loadAppNameView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0719  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x071f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 3133
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jz3.g2.s():void");
    }

    public final void setCommentView(ImproveInteractionLayout improveInteractionLayout) {
        SnsMethodCalculate.markStartTimeMs("setCommentView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        this.U = improveInteractionLayout;
        SnsMethodCalculate.markEndTimeMs("setCommentView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
    }

    public final void setContentTranslateResultText(SnsTranslateResultView snsTranslateResultView) {
        SnsMethodCalculate.markStartTimeMs("setContentTranslateResultText", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        this.V = snsTranslateResultView;
        SnsMethodCalculate.markEndTimeMs("setContentTranslateResultText", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
    }

    public final void setData(pz3.a aVar) {
        SnsMethodCalculate.markStartTimeMs("setData", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        this.W = aVar;
        SnsMethodCalculate.markEndTimeMs("setData", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
    }

    public final void setHolder(c75.s0 s0Var) {
        SnsMethodCalculate.markStartTimeMs("setHolder", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        this.f284977p0 = s0Var;
        SnsMethodCalculate.markEndTimeMs("setHolder", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
    }

    public final void setSnsPosition(int i16) {
        SnsMethodCalculate.markStartTimeMs("setSnsPosition", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        this.f284978x0 = i16;
        SnsMethodCalculate.markEndTimeMs("setSnsPosition", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
    }

    public final void setSpringVisible(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setSpringVisible", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        this.f284979y0 = z16;
        SnsMethodCalculate.markEndTimeMs("setSpringVisible", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
    }

    /* JADX WARN: Removed duplicated region for block: B:164:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void t() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 810
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jz3.g2.t():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u() {
        /*
            Method dump skipped, instructions count: 721
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jz3.g2.u():void");
    }

    public final void v() {
        nz3.p pVarK;
        int i16;
        SnsMethodCalculate.markStartTimeMs("loadStarView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        pz3.a aVar = this.W;
        if (aVar == null || (pVarK = aVar.k()) == null) {
            SnsMethodCalculate.markEndTimeMs("loadStarView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("isStar", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        boolean z16 = pVarK.h1().InTopList == 1;
        SnsMethodCalculate.markEndTimeMs("isStar", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        if (z16 && pVarK.u1() && qy3.b.f340926a.a()) {
            TimeLineObject timeLineObjectM1 = pVarK.m1();
            SnsMethodCalculate.markStartTimeMs("getStarIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
            if (kx3.g.f294502d.y(timeLineObjectM1)) {
                kx3.g.t();
                SnsMethodCalculate.markEndTimeMs("getStarIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
                i16 = R.color.af9;
            } else {
                SnsMethodCalculate.markStartTimeMs("getNormalLinkColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
                SnsMethodCalculate.markEndTimeMs("getNormalLinkColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
                SnsMethodCalculate.markEndTimeMs("getStarIconColorResId", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
                i16 = R.color.Link_100;
            }
            if (getStarIconStub() instanceof ViewStub) {
                WeImageView weImageView = new WeImageView(getContext());
                weImageView.s(R.raw.sns_icons_filled_top, i16);
                weImageView.setId(R.id.r_);
                int iH = is4.a.h(getContext(), R.dimen.cn);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iH, iH);
                layoutParams.setMargins(is4.a.h(getContext(), R.dimen.c8), 0, 0, 0);
                View starIconStub = getStarIconStub();
                kotlin.jvm.internal.o.e(starIconStub, "null cannot be cast to non-null type android.view.ViewStub");
                f04.d.a((ViewStub) starIconStub, weImageView, layoutParams);
                setStarIconStub(weImageView);
            }
            View starIconStub2 = getStarIconStub();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(starIconStub2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/item/ImproveTimelineItemMeasure", "loadStarView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            starIconStub2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(starIconStub2, "com/tencent/mm/plugin/sns/ui/improve/item/ImproveTimelineItemMeasure", "loadStarView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            getStarIconStub().setTag(pVarK.c1());
        } else {
            View starIconStub3 = getStarIconStub();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(starIconStub3, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/improve/item/ImproveTimelineItemMeasure", "loadStarView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            starIconStub3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(starIconStub3, "com/tencent/mm/plugin/sns/ui/improve/item/ImproveTimelineItemMeasure", "loadStarView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("loadStarView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
    }

    public final void w(String tag, String msg) {
        SnsMethodCalculate.markStartTimeMs("logE", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.e(tag, "[" + yz3.t.f440715a.a(this.W) + '-' + hashCode() + ']' + msg, null);
        SnsMethodCalculate.markEndTimeMs("logE", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
    }

    public final void x(String tag, String msg) {
        SnsMethodCalculate.markStartTimeMs("logI", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j(tag, "[" + yz3.t.f440715a.a(this.W) + '-' + hashCode() + ']' + msg, null);
        SnsMethodCalculate.markEndTimeMs("logI", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
    }

    public final int y() {
        SnsMethodCalculate.markStartTimeMs("position", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        c75.s0 s0Var = this.f284977p0;
        int adapterPosition = s0Var != null ? s0Var.getAdapterPosition() : -1;
        SnsMethodCalculate.markEndTimeMs("position", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        return adapterPosition;
    }

    public final void z(TextView textView, int i16, CharSequence charSequence) {
        SnsMethodCalculate.markStartTimeMs("setWithContent", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
        textView.setVisibility(0);
        if (i16 != 0) {
            charSequence = getContext().getString(i16, charSequence);
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = getContext();
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, charSequence, textSize), TextView.BufferType.SPANNABLE);
        SnsMethodCalculate.markEndTimeMs("setWithContent", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure");
    }
}
