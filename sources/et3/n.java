package et3;

import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.HalfScreenScrollableFrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import d05.z;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class n implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f223938d;

    public n(o oVar) {
        this.f223938d = oVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() throws Resources.NotFoundException {
        String str;
        String str2;
        String str3;
        String str4;
        ViewGroup.LayoutParams layoutParams;
        oh5.g gVar;
        int i16;
        SnsMethodCalculate.markStartTimeMs("onGlobalLayout", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$onCreateAfter$1");
        o oVar = this.f223938d;
        ViewTreeObserver viewTreeObserver = oVar.C3().getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this);
        }
        SnsMethodCalculate.markStartTimeMs("access$configUIData", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC");
        SnsMethodCalculate.markStartTimeMs("configUIData", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC");
        int i17 = nk.b(oVar.getActivity()).x;
        m contentSizeAttr = oVar.f223939n;
        contentSizeAttr.getClass();
        SnsMethodCalculate.markStartTimeMs("setScreenWidth", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
        contentSizeAttr.f223929a = i17;
        SnsMethodCalculate.markEndTimeMs("setScreenWidth", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
        int i18 = nk.b(oVar.getActivity()).y;
        SnsMethodCalculate.markStartTimeMs("setScreenHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
        contentSizeAttr.f223930b = i18;
        SnsMethodCalculate.markEndTimeMs("setScreenHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
        int iH = nk.h(oVar.getActivity());
        SnsMethodCalculate.markStartTimeMs("setStatusBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
        contentSizeAttr.f223931c = iH;
        SnsMethodCalculate.markEndTimeMs("setStatusBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
        int iA = nk.a(oVar.getContext());
        SnsMethodCalculate.markStartTimeMs("setActionBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
        contentSizeAttr.f223932d = iA;
        SnsMethodCalculate.markEndTimeMs("setActionBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
        int[] iArr = new int[2];
        boolean zY = oj.y();
        oh5.g gVar2 = oVar.f223910m;
        if (zY) {
            SnsMethodCalculate.markStartTimeMs("getActionBarContainer", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBaseGeneralPageUIC");
            Object value = ((oh5.n) gVar2).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            SnsMethodCalculate.markEndTimeMs("getActionBarContainer", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBaseGeneralPageUIC");
            ((View) value).getLocationOnScreen(iArr);
        } else {
            SnsMethodCalculate.markStartTimeMs("getActionBarContainer", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBaseGeneralPageUIC");
            Object value2 = ((oh5.n) gVar2).getValue();
            kotlin.jvm.internal.o.f(value2, "getValue(...)");
            SnsMethodCalculate.markEndTimeMs("getActionBarContainer", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBaseGeneralPageUIC");
            ((View) value2).getLocationInWindow(iArr);
        }
        SnsMethodCalculate.markStartTimeMs("getActionBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
        int i19 = contentSizeAttr.f223932d;
        SnsMethodCalculate.markEndTimeMs("getActionBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
        int i26 = i19 + iArr[1];
        SnsMethodCalculate.markStartTimeMs("setStatusBarAndActionBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
        contentSizeAttr.f223933e = i26;
        SnsMethodCalculate.markEndTimeMs("setStatusBarAndActionBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
        SnsMethodCalculate.markEndTimeMs("configUIData", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC");
        SnsMethodCalculate.markEndTimeMs("access$configUIData", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC");
        SnsMethodCalculate.markStartTimeMs("getClickActionType", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBaseGeneralPageUIC");
        int i27 = oVar.f223904d;
        SnsMethodCalculate.markEndTimeMs("getClickActionType", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBaseGeneralPageUIC");
        if (i27 == 18) {
            Activity context = oVar.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            z zVar = z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            l lVar = (l) zVar.a((AppCompatActivity) context).a(l.class);
            SnsMethodCalculate.markStartTimeMs("getContentSizeAttr", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC");
            SnsMethodCalculate.markEndTimeMs("getContentSizeAttr", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC");
            lVar.getClass();
            SnsMethodCalculate.markStartTimeMs("initVisibleHalfScreenHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdKefuBottomComponentUIC");
            kotlin.jvm.internal.o.g(contentSizeAttr, "contentSizeAttr");
            SnsMethodCalculate.markStartTimeMs("initVisibleHalfScreenHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBottomComponentUIC");
            SnsMethodCalculate.markEndTimeMs("initVisibleHalfScreenHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBottomComponentUIC");
            if (lVar.D3()) {
                SnsMethodCalculate.markStartTimeMs("getScreenHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
                int i28 = contentSizeAttr.f223930b;
                SnsMethodCalculate.markEndTimeMs("getScreenHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
                SnsMethodCalculate.markStartTimeMs("setInitVisibleHalfScreenHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
                contentSizeAttr.f223935g = (i28 * 3) / 4;
                SnsMethodCalculate.markEndTimeMs("setInitVisibleHalfScreenHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
                str3 = "getScreenHeight";
            } else {
                SnsMethodCalculate.markStartTimeMs("getScreenHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
                int i29 = contentSizeAttr.f223930b;
                SnsMethodCalculate.markEndTimeMs("getScreenHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
                SnsMethodCalculate.markStartTimeMs("getStatusBarAndActionBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
                str3 = "getScreenHeight";
                int i36 = contentSizeAttr.f223933e;
                SnsMethodCalculate.markEndTimeMs("getStatusBarAndActionBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
                SnsMethodCalculate.markStartTimeMs("setInitVisibleHalfScreenHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
                contentSizeAttr.f223935g = i29 - i36;
                SnsMethodCalculate.markEndTimeMs("setInitVisibleHalfScreenHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            }
            SnsMethodCalculate.markEndTimeMs("initVisibleHalfScreenHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdKefuBottomComponentUIC");
            Activity context2 = oVar.getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            l lVar2 = (l) zVar.a((AppCompatActivity) context2).a(l.class);
            SnsMethodCalculate.markStartTimeMs("getContentSizeAttr", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC");
            SnsMethodCalculate.markEndTimeMs("getContentSizeAttr", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC");
            lVar2.getClass();
            SnsMethodCalculate.markStartTimeMs("configHalfScreenContainer", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdKefuBottomComponentUIC");
            kotlin.jvm.internal.o.g(contentSizeAttr, "contentSizeAttr");
            SnsMethodCalculate.markStartTimeMs("configHalfScreenContainer", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBottomComponentUIC");
            HalfScreenScrollableFrameLayout halfScreenScrollableFrameLayoutF3 = lVar2.F3();
            if (halfScreenScrollableFrameLayoutF3 != null) {
                halfScreenScrollableFrameLayoutF3.setCanScrollToTop(lVar2.B3());
            }
            boolean zD3 = lVar2.D3();
            boolean zB3 = lVar2.B3();
            SnsMethodCalculate.markStartTimeMs("getContentViewHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            int i37 = (!zD3 || zB3) ? contentSizeAttr.f223930b - contentSizeAttr.f223933e : contentSizeAttr.f223935g;
            SnsMethodCalculate.markEndTimeMs("getContentViewHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            HalfScreenScrollableFrameLayout halfScreenScrollableFrameLayoutF32 = lVar2.F3();
            int i38 = contentSizeAttr.f223936h;
            int i39 = contentSizeAttr.f223934f;
            if (halfScreenScrollableFrameLayoutF32 != null) {
                boolean zD32 = lVar2.D3();
                SnsMethodCalculate.markStartTimeMs("getSpaceHolderHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
                int i46 = zD32 ? (i39 - i38) - contentSizeAttr.f223933e : 0;
                SnsMethodCalculate.markEndTimeMs("getSpaceHolderHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
                halfScreenScrollableFrameLayoutF32.setSpaceHolderHeight(i46);
            }
            HalfScreenScrollableFrameLayout halfScreenScrollableFrameLayoutF33 = lVar2.F3();
            ViewGroup.LayoutParams layoutParams2 = halfScreenScrollableFrameLayoutF33 != null ? halfScreenScrollableFrameLayoutF33.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams != null) {
                if (lVar2.D3()) {
                    SnsMethodCalculate.markStartTimeMs("getTopContainerHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
                    SnsMethodCalculate.markEndTimeMs("getTopContainerHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
                    SnsMethodCalculate.markStartTimeMs("getHalfScreenHeaderHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
                    SnsMethodCalculate.markEndTimeMs("getHalfScreenHeaderHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
                    i16 = i39 - i38;
                } else {
                    i16 = 0;
                }
                marginLayoutParams.topMargin = i16;
                marginLayoutParams.height = i37;
            }
            SnsMethodCalculate.markStartTimeMs("getBottomRoundCornerContainer", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBottomComponentUIC");
            oh5.g gVar3 = lVar2.f223916o;
            RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) ((oh5.n) gVar3).getValue();
            SnsMethodCalculate.markEndTimeMs("getBottomRoundCornerContainer", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBottomComponentUIC");
            if (roundedCornerFrameLayout != null) {
                str4 = "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdKefuBottomComponentUIC";
                layoutParams = roundedCornerFrameLayout.getLayoutParams();
            } else {
                str4 = "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdKefuBottomComponentUIC";
                layoutParams = null;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.height = i37;
            }
            HalfScreenScrollableFrameLayout halfScreenScrollableFrameLayoutF34 = lVar2.F3();
            if (halfScreenScrollableFrameLayoutF34 == null) {
                gVar = gVar3;
            } else {
                SnsMethodCalculate.markStartTimeMs("getInitVisibleHalfScreenHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
                gVar = gVar3;
                int i47 = contentSizeAttr.f223935g;
                SnsMethodCalculate.markEndTimeMs("getInitVisibleHalfScreenHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
                halfScreenScrollableFrameLayoutF34.setContentViewHeight(i47);
            }
            StringBuilder sb6 = new StringBuilder("screenWidth is ");
            SnsMethodCalculate.markStartTimeMs("getScreenWidth", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            int i48 = contentSizeAttr.f223929a;
            SnsMethodCalculate.markEndTimeMs("getScreenWidth", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            sb6.append(i48);
            sb6.append(", screenHeight is ");
            String str5 = str3;
            SnsMethodCalculate.markStartTimeMs(str5, "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            int i49 = contentSizeAttr.f223930b;
            SnsMethodCalculate.markEndTimeMs(str5, "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            sb6.append(i49);
            sb6.append(", statusBarHeight is ");
            SnsMethodCalculate.markStartTimeMs("getStatusBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            int i56 = contentSizeAttr.f223931c;
            SnsMethodCalculate.markEndTimeMs("getStatusBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            sb6.append(i56);
            sb6.append(", actionBarHeight is ");
            SnsMethodCalculate.markStartTimeMs("getActionBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            int i57 = contentSizeAttr.f223932d;
            SnsMethodCalculate.markEndTimeMs("getActionBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            sb6.append(i57);
            sb6.append(", statusBarAndActionBarHeight is ");
            SnsMethodCalculate.markStartTimeMs("getStatusBarAndActionBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            int i58 = contentSizeAttr.f223933e;
            SnsMethodCalculate.markEndTimeMs("getStatusBarAndActionBarHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            sb6.append(i58);
            sb6.append(", spaceHolderHeight is ");
            boolean zD33 = lVar2.D3();
            SnsMethodCalculate.markStartTimeMs("getSpaceHolderHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            int i59 = zD33 ? (i39 - i38) - contentSizeAttr.f223933e : 0;
            SnsMethodCalculate.markEndTimeMs("getSpaceHolderHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            sb6.append(i59);
            sb6.append(", halfScreenHeaderHeight is ");
            SnsMethodCalculate.markStartTimeMs("getHalfScreenHeaderHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            SnsMethodCalculate.markEndTimeMs("getHalfScreenHeaderHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            sb6.append(i38);
            sb6.append(", topContainerHeight is ");
            SnsMethodCalculate.markStartTimeMs("getTopContainerHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            SnsMethodCalculate.markEndTimeMs("getTopContainerHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            sb6.append(i39);
            sb6.append(", initVisibleHalfScreenHeight is ");
            SnsMethodCalculate.markStartTimeMs("getInitVisibleHalfScreenHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            int i66 = contentSizeAttr.f223935g;
            SnsMethodCalculate.markEndTimeMs("getInitVisibleHalfScreenHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            sb6.append(i66);
            sb6.append(", contentViewHeight is ");
            sb6.append(i37);
            sb6.append(", isHalfScreen is ");
            sb6.append(lVar2.D3());
            sb6.append(", canScrollToTop is ");
            sb6.append(lVar2.B3());
            m2.j("AdBottomComponentUIC", sb6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("configHalfScreenContainer", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBottomComponentUIC");
            boolean zD34 = lVar2.D3();
            boolean zB32 = lVar2.B3();
            SnsMethodCalculate.markStartTimeMs("getContentViewHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            int i67 = (!zD34 || zB32) ? contentSizeAttr.f223930b - contentSizeAttr.f223933e : contentSizeAttr.f223935g;
            SnsMethodCalculate.markEndTimeMs("getContentViewHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            if (lVar2.D3()) {
                SnsMethodCalculate.markStartTimeMs("getHalfScreenDragHeaderHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
                SnsMethodCalculate.markEndTimeMs("getHalfScreenDragHeaderHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
                i67 -= contentSizeAttr.f223937i;
            }
            SnsMethodCalculate.markStartTimeMs("getBottomContainerContent", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBottomComponentUIC");
            FrameLayout frameLayout = (FrameLayout) ((oh5.n) lVar2.f223917p).getValue();
            SnsMethodCalculate.markEndTimeMs("getBottomContainerContent", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBottomComponentUIC");
            ViewGroup.LayoutParams layoutParams3 = frameLayout != null ? frameLayout.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.height = i67;
            }
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.topMargin = 0;
            }
            if (lVar2.D3() && marginLayoutParams3 != null) {
                SnsMethodCalculate.markStartTimeMs("getHalfScreenDragHeaderHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
                SnsMethodCalculate.markEndTimeMs("getHalfScreenDragHeaderHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
                marginLayoutParams3.topMargin = contentSizeAttr.f223937i;
            }
            FrameLayout frameLayoutE3 = lVar2.E3();
            ViewGroup.LayoutParams layoutParams4 = frameLayoutE3 != null ? frameLayoutE3.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
            if (marginLayoutParams4 != null) {
                marginLayoutParams4.height = i67;
            }
            SnsMethodCalculate.markStartTimeMs("getBottomRoundCornerContainer", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBottomComponentUIC");
            RoundedCornerFrameLayout roundedCornerFrameLayout2 = (RoundedCornerFrameLayout) ((oh5.n) gVar).getValue();
            SnsMethodCalculate.markEndTimeMs("getBottomRoundCornerContainer", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBottomComponentUIC");
            if (roundedCornerFrameLayout2 != null) {
                roundedCornerFrameLayout2.setBackgroundColor(lVar2.getActivity().getResources().getColor(R.color.f35445ae2));
            }
            String str6 = str4;
            SnsMethodCalculate.markStartTimeMs("adjustKefuHalfScreenLayout", str6);
            LinearLayout linearLayout = lVar2.A;
            int height = linearLayout != null ? linearLayout.getHeight() : 0;
            LinearLayout linearLayout2 = lVar2.B;
            int height2 = i67 - (linearLayout2 != null ? linearLayout2.getHeight() : 0);
            int iB = is4.a.b(lVar2.C3().getContext(), 20) + height2;
            LinearLayout linearLayout3 = lVar2.B;
            ViewGroup.LayoutParams layoutParams5 = linearLayout3 != null ? linearLayout3.getLayoutParams() : null;
            FrameLayout.LayoutParams layoutParams6 = layoutParams5 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams5 : null;
            if (layoutParams6 != null) {
                layoutParams6.topMargin = height2;
            }
            if (iB < height) {
                int i68 = height - iB;
                if (lVar2.D3()) {
                    int iB2 = is4.a.b(lVar2.C3().getContext(), 24);
                    int iB3 = is4.a.b(lVar2.C3().getContext(), 48) - (i68 / 2);
                    if (i68 > iB2 * 2) {
                        View view = lVar2.C;
                        if (view != null) {
                            ArrayList arrayList = new ArrayList();
                            ThreadLocal threadLocal = je0.c.f279565a;
                            arrayList.add(0);
                            Collections.reverse(arrayList);
                            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/ui/uic/AdKefuBottomComponentUIC", "adjustKefuHalfScreenLayout", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view.setVisibility(((Integer) arrayList.get(0)).intValue());
                            ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/landingpage/ui/uic/AdKefuBottomComponentUIC", "adjustKefuHalfScreenLayout", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }
                    } else {
                        iB2 = iB3;
                    }
                    TextView textView = lVar2.f223923u;
                    ViewGroup.LayoutParams layoutParams7 = textView != null ? textView.getLayoutParams() : null;
                    LinearLayout.LayoutParams layoutParams8 = layoutParams7 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams7 : null;
                    if (layoutParams8 != null) {
                        layoutParams8.topMargin = iB2;
                    }
                    MMRoundCornerImageView mMRoundCornerImageView = lVar2.f223925w;
                    ViewGroup.LayoutParams layoutParams9 = mMRoundCornerImageView != null ? mMRoundCornerImageView.getLayoutParams() : null;
                    LinearLayout.LayoutParams layoutParams10 = layoutParams9 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams9 : null;
                    if (layoutParams10 != null) {
                        layoutParams10.topMargin = iB2;
                    }
                } else {
                    int iB4 = is4.a.b(lVar2.C3().getContext(), 24);
                    int iB5 = is4.a.b(lVar2.C3().getContext(), 40);
                    int iB6 = is4.a.b(lVar2.C3().getContext(), 48) - ((i68 * 48) / 128);
                    int iB7 = is4.a.b(lVar2.C3().getContext(), 80) - ((i68 * 80) / 128);
                    if (i68 > iB4 + iB5) {
                        View view2 = lVar2.C;
                        if (view2 != null) {
                            ArrayList arrayList2 = new ArrayList();
                            ThreadLocal threadLocal2 = je0.c.f279565a;
                            arrayList2.add(0);
                            Collections.reverse(arrayList2);
                            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/ui/uic/AdKefuBottomComponentUIC", "adjustKefuHalfScreenLayout", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                            ie0.a.f(view2, "com/tencent/mm/plugin/sns/ad/landingpage/ui/uic/AdKefuBottomComponentUIC", "adjustKefuHalfScreenLayout", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }
                    } else {
                        iB4 = iB6;
                        iB5 = iB7;
                    }
                    TextView textView2 = lVar2.f223923u;
                    ViewGroup.LayoutParams layoutParams11 = textView2 != null ? textView2.getLayoutParams() : null;
                    LinearLayout.LayoutParams layoutParams12 = layoutParams11 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams11 : null;
                    if (layoutParams12 != null) {
                        layoutParams12.topMargin = iB4;
                    }
                    MMRoundCornerImageView mMRoundCornerImageView2 = lVar2.f223925w;
                    ViewGroup.LayoutParams layoutParams13 = mMRoundCornerImageView2 != null ? mMRoundCornerImageView2.getLayoutParams() : null;
                    LinearLayout.LayoutParams layoutParams14 = layoutParams13 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams13 : null;
                    if (layoutParams14 != null) {
                        layoutParams14.topMargin = iB5;
                    }
                }
            }
            SnsMethodCalculate.markEndTimeMs("adjustKefuHalfScreenLayout", str6);
            SnsMethodCalculate.markEndTimeMs("configHalfScreenContainer", str6);
            str = "onGlobalLayout";
            str2 = "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$onCreateAfter$1";
        } else {
            str = "onGlobalLayout";
            str2 = "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$onCreateAfter$1";
        }
        SnsMethodCalculate.markEndTimeMs(str, str2);
    }
}
