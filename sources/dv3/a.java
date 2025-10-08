package dv3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import pw3.l0;
import uq3.l1;
import x61.r0;

/* loaded from: classes4.dex */
public final class a implements com.tencent.mm.plugin.sns.ui.widget.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f216492a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f216493b;

    public a(t tVar, View view) {
        this.f216492a = tVar;
        this.f216493b = view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [dv3.a] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    @Override // com.tencent.mm.plugin.sns.ui.widget.f
    public void a(boolean z16, Object obj, Object obj2) {
        ?? r36;
        Object obj3;
        Object obj4;
        String str;
        String str2;
        int i16;
        int i17;
        int i18;
        int[] iArr;
        int[] iArr2;
        int height;
        int i19;
        ?? r16 = this;
        String str3 = "access$getMAvailableWidth$p";
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$adjustContentContainerLayout$1");
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$adjustContentContainerLayout$1");
        t tVar = r16.f216492a;
        String strJ = tVar.j();
        View view = r16.f216493b;
        try {
            try {
            } catch (Throwable th6) {
                th = th6;
                obj4 = "onPreDraw";
                str = strJ;
            }
        } catch (Throwable th7) {
            th = th7;
            r16 = "onPreDraw";
            str3 = "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$adjustContentContainerLayout$1";
            obj = strJ;
        }
        if (t.x(tVar) == null || t.y(tVar) == null) {
            SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$adjustContentContainerLayout$1");
            r16 = "onPreDraw";
            str3 = "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$adjustContentContainerLayout$1";
            SnsMethodCalculate.markEndTimeMs(r16, str3);
        }
        SnsMethodCalculate.markStartTimeMs("access$getSingleProductInfo$p", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        l1 l1Var = tVar.f216524u;
        SnsMethodCalculate.markEndTimeMs("access$getSingleProductInfo$p", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        try {
        } catch (Throwable th8) {
            th = th8;
        }
        if (l1Var != null) {
            int i26 = l1Var.f374981a;
            SnsMethodCalculate.markStartTimeMs("access$getSingleProductInfo$p", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
            l1 l1Var2 = tVar.f216524u;
            SnsMethodCalculate.markEndTimeMs("access$getSingleProductInfo$p", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
            if (l1Var2 != null) {
                int i27 = l1Var2.f374982b;
                SnsMethodCalculate.markStartTimeMs("access$getSingleProductInfo$p", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
                l1 l1Var3 = tVar.f216524u;
                SnsMethodCalculate.markEndTimeMs("access$getSingleProductInfo$p", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
                if (l1Var3 != null) {
                    int i28 = l1Var3.f374983c;
                    SnsMethodCalculate.markStartTimeMs("access$getMAvailableWidth$p", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
                    float f16 = tVar.f216525v;
                    SnsMethodCalculate.markEndTimeMs("access$getMAvailableWidth$p", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
                    int i29 = (int) f16;
                    float fB = is4.a.b(t.x(tVar), i26);
                    if (i26 > 0 && i27 > 0 && fB > 0.0f) {
                        try {
                            i16 = (i29 * i27) / i26;
                            str = strJ;
                            try {
                                i17 = (i29 * 8) / i26;
                                i18 = (i28 * i29) / i26;
                                SnsMethodCalculate.markStartTimeMs("access$getMAvailableWidth$p", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
                                obj4 = "onPreDraw";
                            } catch (Throwable th9) {
                                th = th9;
                                obj4 = "onPreDraw";
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            obj4 = "onPreDraw";
                            str2 = "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$adjustContentContainerLayout$1";
                            str = strJ;
                        }
                        try {
                            float f17 = tVar.f216525v;
                            SnsMethodCalculate.markEndTimeMs("access$getMAvailableWidth$p", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
                            SnsMethodCalculate.markStartTimeMs("access$setMAnimOffset$p", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
                            tVar.K = (f17 * 14.0f) / i26;
                            SnsMethodCalculate.markEndTimeMs("access$setMAnimOffset$p", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
                            iArr = new int[2];
                            view.getLocationOnScreen(iArr);
                            iArr2 = new int[2];
                            LinearLayout linearLayoutY = t.y(tVar);
                            if (linearLayoutY != null) {
                                try {
                                    linearLayoutY.getLocationOnScreen(iArr2);
                                } catch (Throwable th11) {
                                    th = th11;
                                    r36 = str;
                                    str3 = "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$adjustContentContainerLayout$1";
                                    obj3 = obj4;
                                    pw3.p.c(r36, th);
                                    r16 = obj3;
                                    SnsMethodCalculate.markEndTimeMs(r16, str3);
                                    SnsMethodCalculate.markEndTimeMs(r16, str3);
                                }
                            }
                            LinearLayout linearLayoutY2 = t.y(tVar);
                            kotlin.jvm.internal.o.d(linearLayoutY2);
                            height = linearLayoutY2.getHeight() + iArr2[1];
                            str2 = "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$adjustContentContainerLayout$1";
                            i19 = (((height + i17) + i18) - iArr[1]) - i16;
                        } catch (Throwable th12) {
                            th = th12;
                            str2 = "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$adjustContentContainerLayout$1";
                            r36 = str;
                            obj3 = obj4;
                            str3 = str2;
                            pw3.p.c(r36, th);
                            r16 = obj3;
                            SnsMethodCalculate.markEndTimeMs(r16, str3);
                            SnsMethodCalculate.markEndTimeMs(r16, str3);
                        }
                        try {
                            int i36 = iArr2[0] - iArr[0];
                            m2.j(tVar.j(), "adjustContentContainerLayout, imagesKeeperLayoutBottomOffset is " + height + ", realBottomMarginOffset is " + i17 + ", realBottomBarOffset is " + i18, null);
                            SnsMethodCalculate.markStartTimeMs("access$getMSnsAdSingleProductContainer$p", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
                            FrameLayout frameLayout = tVar.f216529z;
                            SnsMethodCalculate.markEndTimeMs("access$getMSnsAdSingleProductContainer$p", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
                            ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
                            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                            if (marginLayoutParams != null) {
                                marginLayoutParams.width = i29;
                                marginLayoutParams.height = i16;
                                marginLayoutParams.leftMargin = i36;
                                marginLayoutParams.topMargin = i19;
                            }
                            SnsMethodCalculate.markStartTimeMs("access$getMSnsAdSingleProductBarContainer", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
                            RoundedCornerFrameLayout roundedCornerFrameLayoutK = tVar.K();
                            SnsMethodCalculate.markEndTimeMs("access$getMSnsAdSingleProductBarContainer", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
                            ViewGroup.LayoutParams layoutParams2 = roundedCornerFrameLayoutK != null ? roundedCornerFrameLayoutK.getLayoutParams() : null;
                            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                            if (marginLayoutParams2 != null) {
                                marginLayoutParams2.width = i29;
                                marginLayoutParams2.height = i18;
                            }
                            int i37 = (i29 * r0.CTRL_INDEX) / i26;
                            int i38 = (i29 * 18) / i26;
                            ImageView imageViewZ = t.z(tVar);
                            ViewGroup.LayoutParams layoutParams3 = imageViewZ != null ? imageViewZ.getLayoutParams() : null;
                            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                            if (marginLayoutParams3 != null) {
                                marginLayoutParams3.width = i37;
                                marginLayoutParams3.height = (i16 * 126) / i27;
                                marginLayoutParams3.leftMargin = i38;
                            }
                            int i39 = (i29 * 9) / i26;
                            int i46 = (i29 * 4) / i26;
                            SnsMethodCalculate.markStartTimeMs("access$getMActionBtnArrow", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
                            WeImageView weImageViewD = tVar.D();
                            SnsMethodCalculate.markEndTimeMs("access$getMActionBtnArrow", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
                            ViewGroup.LayoutParams layoutParams4 = weImageViewD != null ? weImageViewD.getLayoutParams() : null;
                            ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
                            if (marginLayoutParams4 != null) {
                                marginLayoutParams4.width = i39;
                                marginLayoutParams4.height = (i16 * 18) / i27;
                                marginLayoutParams4.leftMargin = i46;
                            }
                            int i47 = (i29 * 20) / i26;
                            int iB = (((((i29 - i37) - i38) - i47) - i39) - i46) - is4.a.b(t.x(tVar), 2);
                            SnsMethodCalculate.markStartTimeMs("access$getMActionBtnLayout", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
                            SnsMethodCalculate.markStartTimeMs("getMActionBtnLayout", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
                            ViewGroup viewGroup = (ViewGroup) ((oh5.n) tVar.E).getValue();
                            SnsMethodCalculate.markEndTimeMs("getMActionBtnLayout", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
                            SnsMethodCalculate.markEndTimeMs("access$getMActionBtnLayout", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
                            ViewGroup.LayoutParams layoutParams5 = viewGroup != null ? viewGroup.getLayoutParams() : null;
                            ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
                            if (marginLayoutParams5 != null) {
                                marginLayoutParams5.width = -2;
                                marginLayoutParams5.height = -2;
                                marginLayoutParams5.rightMargin = i47;
                            }
                            SnsMethodCalculate.markStartTimeMs("access$getMActionBtnTitle", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
                            TextView textViewE = tVar.E();
                            SnsMethodCalculate.markEndTimeMs("access$getMActionBtnTitle", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
                            if (textViewE != null) {
                                textViewE.setMaxWidth(iB);
                            }
                            Context contextX = t.x(tVar);
                            SnsMethodCalculate.markStartTimeMs("access$getMActionBtnTitle", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
                            TextView textViewE2 = tVar.E();
                            SnsMethodCalculate.markEndTimeMs("access$getMActionBtnTitle", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
                            l0.b(contextX, textViewE2, (i29 * is4.a.a(t.x(tVar), 14.0f)) / fB, iB);
                            SnsMethodCalculate.markStartTimeMs("access$getMSnsAdSingleProductContainer$p", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
                            FrameLayout frameLayout2 = tVar.f216529z;
                            SnsMethodCalculate.markEndTimeMs("access$getMSnsAdSingleProductContainer$p", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
                            if (frameLayout2 != null) {
                                frameLayout2.setVisibility(0);
                            }
                            SnsMethodCalculate.markStartTimeMs("access$getMSnsAdSingleProductContainer$p", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
                            FrameLayout frameLayout3 = tVar.f216529z;
                            SnsMethodCalculate.markEndTimeMs("access$getMSnsAdSingleProductContainer$p", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
                            if (frameLayout3 != null) {
                                frameLayout3.requestLayout();
                            }
                            r16 = obj4;
                            str3 = str2;
                        } catch (Throwable th13) {
                            th = th13;
                            r36 = str;
                            obj3 = obj4;
                            str3 = str2;
                            pw3.p.c(r36, th);
                            r16 = obj3;
                            SnsMethodCalculate.markEndTimeMs(r16, str3);
                            SnsMethodCalculate.markEndTimeMs(r16, str3);
                        }
                        SnsMethodCalculate.markEndTimeMs(r16, str3);
                        SnsMethodCalculate.markEndTimeMs(r16, str3);
                    }
                    obj = strJ;
                    try {
                        m2.e(tVar.j(), "containerWidth or containerHeight or containerWidthPx <= 0", null);
                        String str4 = "onPreDraw";
                        str3 = "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$adjustContentContainerLayout$1";
                        SnsMethodCalculate.markEndTimeMs(str4, str3);
                        r16 = str4;
                    } catch (Throwable th14) {
                        th = th14;
                        r16 = "onPreDraw";
                        str3 = "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$adjustContentContainerLayout$1";
                        r36 = obj;
                        obj3 = r16;
                        pw3.p.c(r36, th);
                        r16 = obj3;
                        SnsMethodCalculate.markEndTimeMs(r16, str3);
                        SnsMethodCalculate.markEndTimeMs(r16, str3);
                    }
                } else {
                    String str5 = "onPreDraw";
                    str3 = "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$adjustContentContainerLayout$1";
                    obj = strJ;
                    SnsMethodCalculate.markEndTimeMs(str5, str3);
                    r16 = str5;
                }
            } else {
                String str6 = "onPreDraw";
                str3 = "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$adjustContentContainerLayout$1";
                obj = strJ;
                SnsMethodCalculate.markEndTimeMs(str6, str3);
                r16 = str6;
            }
        } else {
            String str7 = "onPreDraw";
            str3 = "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$adjustContentContainerLayout$1";
            obj = strJ;
            SnsMethodCalculate.markEndTimeMs(str7, str3);
            r16 = str7;
        }
        SnsMethodCalculate.markEndTimeMs(r16, str3);
    }
}
