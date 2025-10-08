package cr3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv3.f0;
import bv3.y0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import pw3.x0;

/* loaded from: classes4.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f205583d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f205584e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f205585f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f205586g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f205587h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f205588i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f205589m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f205590n;

    public h(k kVar, Context context, String str, int i16, View view, View view2, int i17, SnsInfo snsInfo) {
        this.f205583d = kVar;
        this.f205584e = context;
        this.f205585f = str;
        this.f205586g = i16;
        this.f205587h = view;
        this.f205588i = view2;
        this.f205589m = i17;
        this.f205590n = snsInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        a aVar;
        a aVar2;
        ViewGroup viewGroup;
        int iIndexOfChild;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$refreshUI$1$2");
        k kVar = this.f205583d;
        if (kVar.c() == null) {
            SnsMethodCalculate.markStartTimeMs("getComplianceManagementViewStub", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
            SnsMethodCalculate.markEndTimeMs("getComplianceManagementViewStub", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
            ViewStub viewStub = kVar.f205601a;
            if (viewStub != null) {
                SnsMethodCalculate.markStartTimeMs("isImproveItem", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
                SnsMethodCalculate.markEndTimeMs("isImproveItem", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
                if (kVar.f205603c) {
                    Context context = this.f205584e;
                    if (context != null) {
                        SnsMethodCalculate.markStartTimeMs("getFiveComplianceLayout", "com.tencent.mm.plugin.sns.ad.improve.layout.builder.AdCommBizLayoutBuilder");
                        ComplianceManagementView complianceManagementView = new ComplianceManagementView(context, null);
                        er3.a.l();
                        if (complianceManagementView.getLayoutParams() == null) {
                            er3.a.l();
                            complianceManagementView.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
                        } else {
                            ViewGroup.LayoutParams layoutParams = complianceManagementView.getLayoutParams();
                            layoutParams.width = -2;
                            complianceManagementView.setLayoutParams(layoutParams);
                        }
                        er3.a.l();
                        if (complianceManagementView.getLayoutParams() == null) {
                            er3.a.l();
                            complianceManagementView.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
                        } else {
                            ViewGroup.LayoutParams layoutParams2 = complianceManagementView.getLayoutParams();
                            layoutParams2.height = -2;
                            complianceManagementView.setLayoutParams(layoutParams2);
                        }
                        er3.a.c();
                        complianceManagementView.setVisibility(8);
                        LinearLayout linearLayout = new LinearLayout(complianceManagementView.getContext());
                        complianceManagementView.addView(linearLayout);
                        linearLayout.setId(R.id.g6z);
                        er3.a.l();
                        if (linearLayout.getLayoutParams() == null) {
                            er3.a.l();
                            linearLayout.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
                        } else {
                            ViewGroup.LayoutParams layoutParams3 = linearLayout.getLayoutParams();
                            layoutParams3.width = -2;
                            linearLayout.setLayoutParams(layoutParams3);
                        }
                        er3.a.l();
                        if (linearLayout.getLayoutParams() == null) {
                            er3.a.l();
                            linearLayout.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
                        } else {
                            ViewGroup.LayoutParams layoutParams4 = linearLayout.getLayoutParams();
                            layoutParams4.height = -2;
                            linearLayout.setLayoutParams(layoutParams4);
                        }
                        int iA = er3.b.a(8);
                        linearLayout.setPadding(iA, iA, iA, iA);
                        linearLayout.setBackgroundColor(is4.a.d(linearLayout.getContext(), R.color.BW_97));
                        er3.a.j();
                        linearLayout.setOrientation(1);
                        TextView textView = new TextView(linearLayout.getContext());
                        linearLayout.addView(textView);
                        textView.setId(R.id.q0m);
                        er3.a.l();
                        if (textView.getLayoutParams() == null) {
                            er3.a.l();
                            textView.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
                        } else {
                            ViewGroup.LayoutParams layoutParams5 = textView.getLayoutParams();
                            layoutParams5.width = -2;
                            textView.setLayoutParams(layoutParams5);
                        }
                        er3.a.l();
                        if (textView.getLayoutParams() == null) {
                            er3.a.l();
                            textView.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
                        } else {
                            ViewGroup.LayoutParams layoutParams6 = textView.getLayoutParams();
                            layoutParams6.height = -2;
                            textView.setLayoutParams(layoutParams6);
                        }
                        textView.setTextColor(is4.a.d(textView.getContext(), R.color.BW_0_Alpha_0_5));
                        int iF = er3.a.f();
                        ViewGroup.LayoutParams layoutParams7 = textView.getLayoutParams();
                        LinearLayout.LayoutParams layoutParams8 = layoutParams7 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams7 : null;
                        if (layoutParams8 != null) {
                            layoutParams8.gravity = iF;
                        } else {
                            ViewGroup.LayoutParams layoutParams9 = textView.getLayoutParams();
                            FrameLayout.LayoutParams layoutParams10 = layoutParams9 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams9 : null;
                            if (layoutParams10 != null) {
                                layoutParams10.gravity = iF;
                            }
                        }
                        textView.setTextSize(0, er3.b.a(10));
                        complianceManagementView.onFinishInflate();
                        SnsMethodCalculate.markEndTimeMs("getFiveComplianceLayout", "com.tencent.mm.plugin.sns.ad.improve.layout.builder.AdCommBizLayoutBuilder");
                        SnsMethodCalculate.markStartTimeMs("getComplianceManagementViewStub", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
                        SnsMethodCalculate.markEndTimeMs("getComplianceManagementViewStub", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
                        if (viewStub != null) {
                            try {
                                ViewParent parent = viewStub.getParent();
                                viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                                iIndexOfChild = viewGroup != null ? viewGroup.indexOfChild(viewStub) : -1;
                            } catch (Exception e16) {
                                m2.e("DSLComponents", "inflateWithView exp=" + e16, null);
                            }
                            if (iIndexOfChild >= 0) {
                                if (viewGroup != null) {
                                    viewGroup.removeViewInLayout(viewStub);
                                }
                                ViewGroup.LayoutParams layoutParams11 = viewStub.getLayoutParams();
                                if (layoutParams11 != null) {
                                    if (viewGroup != null) {
                                        viewGroup.addView(complianceManagementView, iIndexOfChild, layoutParams11);
                                    }
                                } else if (viewGroup != null) {
                                    viewGroup.addView(complianceManagementView, iIndexOfChild);
                                }
                            } else {
                                complianceManagementView = null;
                            }
                            if (complianceManagementView != null) {
                                SnsMethodCalculate.markStartTimeMs("setComplianceManagementView", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
                                kVar.f205605e = complianceManagementView;
                                SnsMethodCalculate.markEndTimeMs("setComplianceManagementView", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
                            }
                        }
                    }
                } else {
                    SnsMethodCalculate.markStartTimeMs("getComplianceManagementViewStub", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
                    SnsMethodCalculate.markEndTimeMs("getComplianceManagementViewStub", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
                    ComplianceManagementView complianceManagementView2 = (ComplianceManagementView) y0.g(viewStub);
                    SnsMethodCalculate.markStartTimeMs("setComplianceManagementView", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
                    kVar.f205605e = complianceManagementView2;
                    SnsMethodCalculate.markEndTimeMs("setComplianceManagementView", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
                }
            }
        }
        if (kVar.d() != null) {
            View viewD = kVar.d();
            Object tag = viewD != null ? viewD.getTag(R.id.nug) : null;
            StringBuilder sb6 = new StringBuilder("show complianceManagementView, snsId is ");
            String str = this.f205585f;
            sb6.append(str);
            sb6.append(", tagSnsId is ");
            sb6.append(tag);
            m2.j("AdDownloadHelper", sb6.toString(), null);
            if ((tag instanceof String) && !x8.N0(str, tag) && ((String) tag).equals(str)) {
                ComplianceManagementView complianceManagementViewC = kVar.c();
                if (complianceManagementViewC != null) {
                    complianceManagementViewC.setContentWidth(this.f205586g);
                }
                a aVarA = mt3.i.f306687d.h().a(str);
                if (kVar.c() != null && k.f205599h.c(aVarA)) {
                    k.a(this.f205583d, this.f205587h, this.f205588i, aVarA, this.f205586g, this.f205589m);
                } else {
                    if (aVarA != null && !x8.K0(aVarA.n())) {
                        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$refreshUI$1$2");
                        return;
                    }
                    View view = this.f205587h;
                    View view2 = this.f205588i;
                    int i16 = this.f205586g;
                    int i17 = this.f205589m;
                    SnsMethodCalculate.markStartTimeMs("access$doRequestDownloadInfo", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
                    SnsMethodCalculate.markStartTimeMs("doRequestDownloadInfo", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
                    SnsInfo snsInfo = this.f205590n;
                    if (snsInfo == null || (aVar = snsInfo.getAdXml().adCheckDownloadAppInfo) == null) {
                        SnsMethodCalculate.markEndTimeMs("doRequestDownloadInfo", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
                    } else {
                        String strV = x0.V(snsInfo);
                        kotlin.jvm.internal.o.f(strV, "getSnsStringId(...)");
                        SnsMethodCalculate.markStartTimeMs("isIntervalTimeExpired", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
                        HashMap map = k.f205600i;
                        Long l16 = (Long) map.get(strV);
                        boolean z16 = l16 == null || l16.longValue() == 0 || f0.b() - l16.longValue() >= 5000;
                        if (z16) {
                            aVar2 = aVar;
                            map.put(strV, Long.valueOf(f0.b()));
                        } else {
                            aVar2 = aVar;
                        }
                        SnsMethodCalculate.markEndTimeMs("isIntervalTimeExpired", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
                        if (z16) {
                            kotlinx.coroutines.x0 x0Var = kVar.f205604d;
                            if (x0Var != null) {
                                kotlinx.coroutines.y0.c(x0Var, null);
                            }
                            kotlinx.coroutines.x0 x0VarB = kotlinx.coroutines.y0.b();
                            kVar.f205604d = x0VarB;
                            o0 o0Var = p1.f293214a;
                            kotlinx.coroutines.l.d(x0VarB, kotlinx.coroutines.internal.b0.f293133a.plus(kVar.f205607g), null, new f(aVar2, snsInfo, kVar, view, view2, i16, i17, null), 2, null);
                            SnsMethodCalculate.markEndTimeMs("doRequestDownloadInfo", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
                        } else {
                            m2.j("AdDownloadHelper", "isIntervalTimeExpired, snsId is " + x0.V(snsInfo), null);
                            SnsMethodCalculate.markEndTimeMs("doRequestDownloadInfo", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("access$doRequestDownloadInfo", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$refreshUI$1$2");
    }
}
