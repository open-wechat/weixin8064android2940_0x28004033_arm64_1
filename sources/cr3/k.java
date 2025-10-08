package cr3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.PhotosContent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.sk;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.x0;
import pw3.l0;
import rd5.t0;

/* loaded from: classes4.dex */
public final class k {

    /* renamed from: h */
    public static final b f205599h = new b(null);

    /* renamed from: i */
    public static final HashMap f205600i = new HashMap();

    /* renamed from: a */
    public final ViewStub f205601a;

    /* renamed from: b */
    public final View f205602b;

    /* renamed from: c */
    public final boolean f205603c;

    /* renamed from: d */
    public x0 f205604d;

    /* renamed from: e */
    public ComplianceManagementView f205605e;

    /* renamed from: f */
    public SnsInfo f205606f;

    /* renamed from: g */
    public final q0 f205607g;

    public k(ViewStub viewStub, View view, boolean z16) {
        this.f205601a = viewStub;
        this.f205602b = view;
        this.f205603c = z16;
        int i16 = q0.J0;
        this.f205607g = new j(p0.f293213d);
    }

    public static final void a(k kVar, View view, View view2, a aVar, int i16, int i17) {
        String str;
        String str2;
        int i18;
        SnsMethodCalculate.markStartTimeMs("access$showComplianceManagementView", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
        kVar.getClass();
        SnsMethodCalculate.markStartTimeMs("showComplianceManagementView", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
        if (view2 == null) {
            SnsMethodCalculate.markEndTimeMs("showComplianceManagementView", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
            str = "access$showComplianceManagementView";
        } else {
            if (view == null) {
                str = "access$showComplianceManagementView";
                str2 = "showComplianceManagementView";
                i18 = 0;
            } else {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                str = "access$showComplianceManagementView";
                str2 = "showComplianceManagementView";
                i18 = 0;
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/download/AdDownloadHelper", "showComplianceManagementView", "(Landroid/view/View;Landroid/view/View;Lcom/tencent/mm/plugin/sns/ad/download/AdCheckDownloadAppInfo;II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/download/AdDownloadHelper", "showComplianceManagementView", "(Landroid/view/View;Landroid/view/View;Lcom/tencent/mm/plugin/sns/ad/download/AdCheckDownloadAppInfo;II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/download/AdDownloadHelper", "showComplianceManagementView", "(Landroid/view/View;Landroid/view/View;Lcom/tencent/mm/plugin/sns/ad/download/AdCheckDownloadAppInfo;II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(i18)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/ad/download/AdDownloadHelper", "showComplianceManagementView", "(Landroid/view/View;Landroid/view/View;Lcom/tencent/mm/plugin/sns/ad/download/AdCheckDownloadAppInfo;II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ComplianceManagementView complianceManagementView = kVar.f205605e;
            if (complianceManagementView != null) {
                complianceManagementView.setVisibility(i18);
            }
            ComplianceManagementView complianceManagementView2 = kVar.f205605e;
            if (complianceManagementView2 != null) {
                SnsMethodCalculate.markStartTimeMs("refreshUI", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
                if (!f205599h.c(aVar) || i16 <= 0) {
                    complianceManagementView2.setVisibility(8);
                    StringBuilder sb6 = new StringBuilder("refreshUI, width is ");
                    sb6.append(i16);
                    sb6.append(", appVersion is ");
                    sb6.append(aVar != null ? aVar.e() : null);
                    sb6.append(", developer is ");
                    sb6.append(aVar != null ? aVar.h() : null);
                    sb6.append(", recordNumber is ");
                    sb6.append(aVar != null ? aVar.m() : null);
                    m2.e(complianceManagementView2.f152886d, sb6.toString(), null);
                } else {
                    complianceManagementView2.c(aVar);
                    View view3 = complianceManagementView2.contentView;
                    ViewGroup.LayoutParams layoutParams = view3 != null ? view3.getLayoutParams() : null;
                    if (layoutParams != null) {
                        layoutParams.height = -2;
                    }
                    View view4 = complianceManagementView2.contentView;
                    if (view4 != null) {
                        view4.setLayoutParams(layoutParams);
                    }
                    complianceManagementView2.setPadding(i17, i18, i17, i18);
                    complianceManagementView2.requestLayout();
                }
                SnsMethodCalculate.markEndTimeMs("refreshUI", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
            }
            if (view != null) {
                SnsMethodCalculate.markStartTimeMs("resetBackGround", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
                ComplianceManagementView complianceManagementView3 = kVar.f205605e;
                if (complianceManagementView3 != null) {
                    SnsMethodCalculate.markStartTimeMs("resetBackGround", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
                    View view5 = complianceManagementView3.contentView;
                    if (view5 != null) {
                        view5.setBackground(null);
                    }
                    SnsMethodCalculate.markEndTimeMs("resetBackGround", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
                }
                SnsMethodCalculate.markEndTimeMs("resetBackGround", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
            }
            SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
        }
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
    }

    public static final boolean b(String str) {
        SnsMethodCalculate.markStartTimeMs("canMatchDownloadInfo", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
        b bVar = f205599h;
        SnsMethodCalculate.markStartTimeMs("canMatchDownloadInfo", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
        boolean z16 = true;
        if (!(str == null || str.length() == 0) && bVar.c(mt3.i.f306687d.h().a(str))) {
            SnsMethodCalculate.markEndTimeMs("canMatchDownloadInfo", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
            SnsMethodCalculate.markEndTimeMs("canMatchDownloadInfo", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
            return z16;
        }
        SnsMethodCalculate.markEndTimeMs("canMatchDownloadInfo", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
        z16 = false;
        SnsMethodCalculate.markEndTimeMs("canMatchDownloadInfo", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
        return z16;
    }

    public static final int e(int i16, PhotosContent photosContent) {
        SnsMethodCalculate.markStartTimeMs("getPhotoTimelineItemMaterialWidth", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
        SnsMethodCalculate.markStartTimeMs("getPhotoTimelineItemMaterialWidth", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
        if (photosContent == null || photosContent.getLayoutParams() == null) {
            m2.e("AdDownloadHelper", "getMaterialWidth, but photosContent or layoutParams is null", null);
            SnsMethodCalculate.markEndTimeMs("getPhotoTimelineItemMaterialWidth", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
        } else if (i16 == 2) {
            i = photosContent.e(0).width;
            SnsMethodCalculate.markEndTimeMs("getPhotoTimelineItemMaterialWidth", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
        } else if (i16 == 3 || i16 == 4 || i16 == 5) {
            SnsMethodCalculate.markStartTimeMs("getImagesWidth", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
            int i17 = sk.f160586d[i16];
            FrameLayout.LayoutParams layoutParamsE = photosContent.e(1);
            if (layoutParamsE == null) {
                SnsMethodCalculate.markEndTimeMs("getImagesWidth", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
            } else {
                int i18 = layoutParamsE.width;
                int i19 = layoutParamsE.leftMargin - i18;
                int i26 = 0;
                for (int i27 = 0; i27 < i17; i27++) {
                    if (photosContent.g(i27).getVisibility() == 0) {
                        i26++;
                    }
                }
                if (i26 == 0) {
                    SnsMethodCalculate.markEndTimeMs("getImagesWidth", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
                } else if (i26 == 1) {
                    i = photosContent.e(0).width;
                    SnsMethodCalculate.markEndTimeMs("getImagesWidth", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
                } else if (i26 == 2 || i26 == 4) {
                    i = (i18 * 2) + i19;
                    SnsMethodCalculate.markEndTimeMs("getImagesWidth", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
                } else {
                    i = (i26 == 3 || i26 >= 5) ? (i18 * 3) + (i19 * 2) : 0;
                    SnsMethodCalculate.markEndTimeMs("getImagesWidth", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
                }
            }
            SnsMethodCalculate.markEndTimeMs("getPhotoTimelineItemMaterialWidth", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
        } else {
            SnsMethodCalculate.markEndTimeMs("getPhotoTimelineItemMaterialWidth", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
        }
        SnsMethodCalculate.markEndTimeMs("getPhotoTimelineItemMaterialWidth", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
        return i;
    }

    public static final boolean f(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("isAdDownloadType", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
        boolean zE = f205599h.e(snsInfo);
        SnsMethodCalculate.markEndTimeMs("isAdDownloadType", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
        return zE;
    }

    public final ComplianceManagementView c() {
        SnsMethodCalculate.markStartTimeMs("getComplianceManagementView", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
        ComplianceManagementView complianceManagementView = this.f205605e;
        SnsMethodCalculate.markEndTimeMs("getComplianceManagementView", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
        return complianceManagementView;
    }

    public final View d() {
        SnsMethodCalculate.markStartTimeMs("getImageKeeperLayout", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
        SnsMethodCalculate.markEndTimeMs("getImageKeeperLayout", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
        return this.f205602b;
    }

    public final void g(Context context, SnsInfo snsInfo, int i16) {
        SnsMethodCalculate.markStartTimeMs("refreshUI", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
        h(context, snsInfo, i16, 0);
        SnsMethodCalculate.markEndTimeMs("refreshUI", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
    }

    public final void h(Context context, SnsInfo snsInfo, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("refreshUI", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
        i(context, snsInfo, null, null, i16, i17);
        SnsMethodCalculate.markEndTimeMs("refreshUI", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
    }

    public final void i(Context context, SnsInfo snsInfo, View view, View view2, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("refreshUI", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
        String strV = pw3.x0.V(snsInfo);
        kotlin.jvm.internal.o.f(strV, "getSnsStringId(...)");
        View view3 = this.f205602b;
        if (view3 != null && view3 != null) {
            view3.setTag(R.id.nug, strV);
        }
        if (!f205599h.e(snsInfo)) {
            j();
            SnsMethodCalculate.markEndTimeMs("refreshUI", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
            return;
        }
        if (!l0.O(this.f205606f, snsInfo)) {
            f205600i.remove(strV);
            ComplianceManagementView complianceManagementView = this.f205605e;
            if (complianceManagementView != null && complianceManagementView != null) {
                complianceManagementView.setVisibility(8);
            }
        }
        this.f205606f = snsInfo;
        ((t0) t0.f344539d).a(new i(snsInfo, context, this, strV, view, i16, view2, i17));
        SnsMethodCalculate.markEndTimeMs("refreshUI", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
    }

    public final void j() {
        SnsMethodCalculate.markStartTimeMs("resetComplianceViewUI", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
        ComplianceManagementView complianceManagementView = this.f205605e;
        if (complianceManagementView != null) {
            complianceManagementView.setVisibility(8);
        }
        SnsMethodCalculate.markEndTimeMs("resetComplianceViewUI", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
    }

    public k(ViewStub viewStub, View view) {
        this(viewStub, view, false);
    }
}
