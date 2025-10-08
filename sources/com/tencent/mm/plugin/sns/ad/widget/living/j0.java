package com.tencent.mm.plugin.sns.ad.widget.living;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.v4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import pw3.l0;
import uq3.q0;

/* loaded from: classes4.dex */
public class j0 implements g0, h0 {

    /* renamed from: a */
    public final LivingStatusLayout f153941a;

    /* renamed from: b */
    public final LivingDescBarLayout f153942b;

    /* renamed from: c */
    public String f153943c;

    /* renamed from: d */
    public q0 f153944d;

    /* renamed from: e */
    public v4 f153945e;

    /* renamed from: f */
    public int f153946f = 0;

    public j0(ViewGroup viewGroup, LivingDescBarLayout livingDescBarLayout, v4 v4Var) {
        try {
            this.f153941a = (LivingStatusLayout) viewGroup;
            this.f153942b = livingDescBarLayout;
            this.f153945e = v4Var;
        } catch (Throwable unused) {
        }
    }

    public static boolean f(int i16) {
        SnsMethodCalculate.markStartTimeMs("isLivingNow", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
        SnsMethodCalculate.markStartTimeMs("getLivingMainStatus", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
        int i17 = i16 & 127;
        SnsMethodCalculate.markEndTimeMs("getLivingMainStatus", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
        boolean z16 = i17 == 2;
        SnsMethodCalculate.markEndTimeMs("isLivingNow", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
        return z16;
    }

    @Override // com.tencent.mm.plugin.sns.ad.widget.living.h0
    public void a(String str, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onLiveStatusChanged", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
        if (this.f153943c.equals(str) && this.f153946f != i17) {
            h(i17);
        }
        SnsMethodCalculate.markEndTimeMs("onLiveStatusChanged", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
    }

    @Override // com.tencent.mm.plugin.sns.ad.widget.living.g0
    public String b(int i16) {
        SnsMethodCalculate.markStartTimeMs("getContent", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
        List listC = c();
        if (listC == null || i16 < 0 || i16 >= listC.size()) {
            SnsMethodCalculate.markEndTimeMs("getContent", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
            return "";
        }
        String str = (String) listC.get(i16);
        SnsMethodCalculate.markEndTimeMs("getContent", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List c() {
        /*
            r5 = this;
            java.lang.String r0 = "getCurrentStatusDescriptionList"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            int r2 = r5.f153946f
            r2 = r2 & 127(0x7f, float:1.78E-43)
            uq3.q0 r3 = r5.f153944d
            if (r3 == 0) goto L22
            r4 = 1
            if (r2 == r4) goto L1f
            r4 = 2
            if (r2 == r4) goto L1c
            r4 = 3
            if (r2 == r4) goto L19
            goto L22
        L19:
            java.util.List r2 = r3.f375009g
            goto L23
        L1c:
            java.util.List r2 = r3.f375008f
            goto L23
        L1f:
            java.util.List r2 = r3.f375007e
            goto L23
        L22:
            r2 = 0
        L23:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.widget.living.j0.c():java.util.List");
    }

    public String d(int i16) {
        Context context;
        SnsMethodCalculate.markStartTimeMs("getString", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
        SnsMethodCalculate.markStartTimeMs("getContext", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
        LivingDescBarLayout livingDescBarLayout = this.f153942b;
        if (livingDescBarLayout != null) {
            context = livingDescBarLayout.getContext();
            SnsMethodCalculate.markEndTimeMs("getContext", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
        } else {
            SnsMethodCalculate.markEndTimeMs("getContext", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
            context = null;
        }
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs("getString", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
            return "";
        }
        String string = context.getString(i16);
        SnsMethodCalculate.markEndTimeMs("getString", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
        return string;
    }

    public final void e() {
        SnsMethodCalculate.markStartTimeMs("hideAllLivingUI", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
        m2.j("SnsAd.LivingStatusController", "hideAllLivingUI", null);
        LivingDescBarLayout livingDescBarLayout = this.f153942b;
        if (livingDescBarLayout != null) {
            livingDescBarLayout.setVisibility(8);
            livingDescBarLayout.c();
        }
        LivingStatusLayout livingStatusLayout = this.f153941a;
        if (livingStatusLayout != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(livingStatusLayout, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/widget/living/SnsAdLivingStatusController", "hideAllLivingUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            livingStatusLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(livingStatusLayout, "com/tencent/mm/plugin/sns/ad/widget/living/SnsAdLivingStatusController", "hideAllLivingUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("hideAllLivingUI", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
    }

    public void finalize() throws Throwable {
        SnsMethodCalculate.markStartTimeMs("finalize", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
        super.finalize();
        SnsMethodCalculate.markEndTimeMs("finalize", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
    }

    public void g(String str, q0 q0Var) {
        SnsMethodCalculate.markStartTimeMs("setAdLiveInfo", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
        this.f153943c = str;
        this.f153944d = q0Var;
        SnsMethodCalculate.markEndTimeMs("setAdLiveInfo", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
    }

    @Override // com.tencent.mm.plugin.sns.ad.widget.living.g0
    public int getCount() {
        SnsMethodCalculate.markStartTimeMs("getCount", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
        List listC = c();
        int size = listC != null ? listC.size() : 0;
        SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
        return size;
    }

    public void h(int i16) {
        SnsMethodCalculate.markStartTimeMs("setLiveStatus", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
        int i17 = this.f153946f;
        m2.j("SnsAd.LivingStatusController", "setLiveStatus, oldStatus=" + i17 + ", newStatus=" + i16, null);
        if (i16 != i17) {
            this.f153946f = i16;
            if (i16 == 0) {
                e();
            } else {
                k(i16);
                i(i16);
                j();
            }
        } else if (i16 == 0) {
            e();
        } else {
            k(i16);
            i(i16);
            SnsMethodCalculate.markStartTimeMs("setupLiveDescLayoutAdapterWhenStatusNotChanged", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
            LivingDescBarLayout livingDescBarLayout = this.f153942b;
            if (livingDescBarLayout == null) {
                SnsMethodCalculate.markEndTimeMs("setupLiveDescLayoutAdapterWhenStatusNotChanged", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
            } else {
                if (livingDescBarLayout.a()) {
                    j();
                } else {
                    livingDescBarLayout.b();
                }
                SnsMethodCalculate.markEndTimeMs("setupLiveDescLayoutAdapterWhenStatusNotChanged", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
            }
        }
        SnsMethodCalculate.markEndTimeMs("setLiveStatus", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(int r7) {
        /*
            r6 = this;
            java.lang.String r0 = "setupActionButtonStateAndText"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            com.tencent.mm.plugin.sns.ui.v4 r2 = r6.f153945e
            if (r2 == 0) goto L59
            r3 = r7 & 127(0x7f, float:1.78E-43)
            r4 = 65280(0xff00, float:9.1477E-41)
            r7 = r7 & r4
            int r7 = r7 >> 8
            r4 = 2
            r5 = 1
            if (r3 != r5) goto L2b
            if (r7 != r4) goto L23
            r7 = 2131776743(0x7f1054e7, float:1.9184967E38)
            java.lang.String r7 = r6.d(r7)
            r3 = 0
            goto L4d
        L23:
            r7 = 2131776770(0x7f105502, float:1.9185022E38)
            java.lang.String r7 = r6.d(r7)
            goto L4c
        L2b:
            if (r3 != r4) goto L35
            r7 = 2131776765(0x7f1054fd, float:1.9185012E38)
            java.lang.String r7 = r6.d(r7)
            goto L4c
        L35:
            r4 = 3
            if (r3 != r4) goto L4a
            if (r7 != r4) goto L42
            r7 = 2131776767(0x7f1054ff, float:1.9185016E38)
            java.lang.String r7 = r6.d(r7)
            goto L4c
        L42:
            r7 = 2131776769(0x7f105501, float:1.918502E38)
            java.lang.String r7 = r6.d(r7)
            goto L4c
        L4a:
            java.lang.String r7 = ""
        L4c:
            r3 = r5
        L4d:
            boolean r4 = android.text.TextUtils.isEmpty(r7)
            if (r4 != 0) goto L59
            r2.b(r7)
            r2.a(r5, r3)
        L59:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.widget.living.j0.i(int):void");
    }

    public void j() {
        Context context;
        SnsMethodCalculate.markStartTimeMs("setupLiveDescLayoutAdapter", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
        m2.j("SnsAd.LivingStatusController", "setupLiveDescLayoutAdapter", null);
        LivingDescBarLayout livingDescBarLayout = this.f153942b;
        if (livingDescBarLayout == null) {
            SnsMethodCalculate.markEndTimeMs("setupLiveDescLayoutAdapter", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
            return;
        }
        int count = getCount();
        m2.j("SnsAd.LivingStatusController", "descCount=" + count, null);
        if (count == 0) {
            m2.j("SnsAd.LivingStatusController", "hide liveDescLayout", null);
            livingDescBarLayout.setVisibility(4);
            livingDescBarLayout.c();
        } else {
            livingDescBarLayout.setVisibility(0);
            livingDescBarLayout.setSlideAdapter(this);
            SnsMethodCalculate.markStartTimeMs("getContext", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
            if (livingDescBarLayout != null) {
                context = livingDescBarLayout.getContext();
                SnsMethodCalculate.markEndTimeMs("getContext", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
            } else {
                SnsMethodCalculate.markEndTimeMs("getContext", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
                context = null;
            }
            if (l0.S(context)) {
                m2.j("SnsAd.LivingStatusController", "isAdapterElder, hide liveDescLayout", null);
                livingDescBarLayout.setVisibility(8);
            }
        }
        SnsMethodCalculate.markEndTimeMs("setupLiveDescLayoutAdapter", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
    }

    public void k(int i16) {
        SnsMethodCalculate.markStartTimeMs("setupLiveStatusContent", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
        LivingStatusLayout livingStatusLayout = this.f153941a;
        if (livingStatusLayout != null) {
            livingStatusLayout.setVisibility(0);
            livingStatusLayout.setLiveStatus(i16);
        }
        m2.j("SnsAd.LivingStatusController", "setupLiveStatusContent, liveStatus=" + i16, null);
        SnsMethodCalculate.markEndTimeMs("setupLiveStatusContent", "com.tencent.mm.plugin.sns.ad.widget.living.SnsAdLivingStatusController");
    }
}
