package dz3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.SnsActivityPostActionReportStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.wa;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import tw4.e1;

/* loaded from: classes4.dex */
public final class d0 extends com.tencent.mm.plugin.sns.ui.improve.component.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f217580d;

    /* renamed from: e, reason: collision with root package name */
    public final int f217581e;

    /* renamed from: f, reason: collision with root package name */
    public int f217582f;

    /* renamed from: g, reason: collision with root package name */
    public Boolean f217583g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f217584h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f217585i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f217586m;

    /* renamed from: n, reason: collision with root package name */
    public final s f217587n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f217580d = is4.a.b(getContext(), 245);
        this.f217581e = is4.a.b(getContext(), 20);
        this.f217582f = -1;
        this.f217585i = oh5.h.a(new j(this));
        this.f217586m = oh5.h.a(new l(this));
        this.f217587n = new s(this, activity);
    }

    public static final void B3(d0 d0Var, HashMap map, c cVar) {
        SnsMethodCalculate.markStartTimeMs("access$addEntrance", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
        d0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("addEntrance", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
        map.put(Integer.valueOf(cVar.type()), cVar);
        SnsMethodCalculate.markEndTimeMs("addEntrance", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
        SnsMethodCalculate.markEndTimeMs("access$addEntrance", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
    }

    public static final /* synthetic */ LinkedHashMap C3(d0 d0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getEntranceMap", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
        LinkedHashMap linkedHashMapE3 = d0Var.E3();
        SnsMethodCalculate.markEndTimeMs("access$getEntranceMap", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
        return linkedHashMapE3;
    }

    public static final /* synthetic */ int D3(d0 d0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMaxHeight$p", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
        int i16 = d0Var.f217580d;
        SnsMethodCalculate.markEndTimeMs("access$getMaxHeight$p", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
        return i16;
    }

    public final LinkedHashMap E3() {
        SnsMethodCalculate.markStartTimeMs("getEntranceMap", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
        LinkedHashMap linkedHashMap = (LinkedHashMap) ((oh5.n) this.f217585i).getValue();
        SnsMethodCalculate.markEndTimeMs("getEntranceMap", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
        return linkedHashMap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
    
        if (r6 == null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0059, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005b, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        r9 = C3(r15).entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
    
        if (r9.hasNext() == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006e, code lost:
    
        r10 = (java.util.Map.Entry) r9.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007a, code lost:
    
        if ((r10.getValue() instanceof dz3.j0) == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007c, code lost:
    
        r8 = r10.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0080, code lost:
    
        if (r8 == null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0082, code lost:
    
        r8 = (dz3.j0) r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0085, code lost:
    
        r0 = new java.lang.NullPointerException("null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.improve.component.toolbar.SecondCutEntrance");
        com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0090, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0091, code lost:
    
        if (r8 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0093, code lost:
    
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0095, code lost:
    
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0096, code lost:
    
        r9 = dz3.d.f217575h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009c, code lost:
    
        if (r9.h() != r16) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x009e, code lost:
    
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a0, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a1, code lost:
    
        if (r6 != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a3, code lost:
    
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a5, code lost:
    
        if (r10 == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a7, code lost:
    
        r10 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a9, code lost:
    
        r10 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b1, code lost:
    
        if (r16 != dz3.d.f217574g.h()) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b3, code lost:
    
        r0 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00bb, code lost:
    
        if (r16 != dz3.d.f217573f.h()) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00bd, code lost:
    
        r0 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c3, code lost:
    
        if (r16 != r9.h()) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c5, code lost:
    
        r0 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00cd, code lost:
    
        if (r16 != dz3.d.f217576i.h()) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00d0, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d1, code lost:
    
        r9 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        r11 = new java.lang.Object[8];
        r11[0] = java.lang.Long.valueOf(nt0.kc.c());
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e1, code lost:
    
        if (r6 == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e3, code lost:
    
        r6 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e5, code lost:
    
        r6 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00e6, code lost:
    
        r11[1] = java.lang.Integer.valueOf(r6);
        r11[2] = java.lang.Integer.valueOf(r10);
        r11[3] = pw3.x0.l();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00f8, code lost:
    
        if (r8 == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00fa, code lost:
    
        r4 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00fb, code lost:
    
        r11[4] = java.lang.Integer.valueOf(r4);
        r11[5] = java.lang.Integer.valueOf(r0);
        r11[6] = java.lang.Integer.valueOf(r3);
        r11[7] = java.lang.Integer.valueOf(r17);
        r9.c(20838, r11);
        com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x011f, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void F3(int r16, int r17) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dz3.d0.F3(int, int):void");
    }

    public final void G3() {
        View view;
        SnsMethodCalculate.markStartTimeMs("updateSpringPostIconRedDotVisibility$plugin_sns_release", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
        boolean zF = kx3.g.f();
        m2.j("MicroMsg.Improve.ToolBarUIC", "updatePostIconRedDotVisibility: " + zF, null);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) activity).getController().U0(0, zF);
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        wa waVarF = ((MMActivity) activity2).getController().F(0);
        ImageView imageView = (waVarF == null || (view = waVarF.f197818k) == null) ? null : (ImageView) view.findViewById(R.id.d2h);
        if (zF) {
            ViewGroup.LayoutParams layoutParams = imageView != null ? imageView.getLayoutParams() : null;
            RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
            int iF = is4.a.f(getContext(), R.dimen.f36490c9);
            int iF2 = is4.a.f(getContext(), R.dimen.f36506cn);
            if (layoutParams2 != null) {
                layoutParams2.setMargins(0, iF, iF2, 0);
            }
            if (imageView != null) {
                imageView.setLayoutParams(layoutParams2);
            }
            if (imageView != null) {
                imageView.setColorFilter(is4.a.d(getContext(), R.color.Red_100));
            }
            StringBuilder sb6 = new StringBuilder("redDot ");
            sb6.append(imageView != null ? Integer.valueOf(imageView.hashCode()) : null);
            m2.j("MicroMsg.Improve.ToolBarUIC", sb6.toString(), null);
        }
        if (imageView != null) {
            imageView.setVisibility(zF ? 0 : 8);
        }
        SnsMethodCalculate.markEndTimeMs("updateSpringPostIconRedDotVisibility$plugin_sns_release", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
        super.onActivityResult(i16, i17, intent);
        Iterator it = E3().entrySet().iterator();
        while (it.hasNext()) {
            ((c) ((Map.Entry) it.next()).getValue()).onActivityResult(i16, i17, intent);
        }
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
        SnsMethodCalculate.markStartTimeMs("setupOptionMenu", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity;
        mMActivity.addIconOptionMenu(0, R.string.j5r, R.raw.icons_filled_camera, new a0(this), new b0(this));
        mMActivity.setBackBtn(new c0(mMActivity), R.raw.actionbar_icon_dark_back);
        kx3.b.f294493a.c(kx3.g.f(), "view_exp", 1);
        SnsMethodCalculate.markEndTimeMs("setupOptionMenu", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
        SnsMethodCalculate.markStartTimeMs("setupActionBarColor", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity2 = (MMActivity) activity2;
        if (!resumePage()) {
            mMActivity2.setTitleAlpha(0.0f);
        }
        SnsMethodCalculate.markEndTimeMs("setupActionBarColor", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
        getRecycleView().f(this.f217587n);
        if (kx3.g.f()) {
            SnsMethodCalculate.markStartTimeMs("markExposeRedDotForTimeLinePost", "com.tencent.mm.plugin.sns.spring.SnsActivityPostAction31314Reporter");
            SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.spring.SnsActivityPostAction31314Reporter");
            SnsActivityPostActionReportStruct snsActivityPostActionReportStruct = new SnsActivityPostActionReportStruct();
            snsActivityPostActionReportStruct.f57515d = 1;
            snsActivityPostActionReportStruct.k();
            SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.spring.SnsActivityPostAction31314Reporter");
            SnsMethodCalculate.markEndTimeMs("markExposeRedDotForTimeLinePost", "com.tencent.mm.plugin.sns.spring.SnsActivityPostAction31314Reporter");
        }
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        SnsMethodCalculate.markStartTimeMs("onRequestPermissionsResult", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        if (grantResults.length == 0) {
            m2.e("MicroMsg.Improve.ToolBarUIC", "error requestCode:" + i16, null);
            SnsMethodCalculate.markEndTimeMs("onRequestPermissionsResult", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
            return;
        }
        m2.j("MicroMsg.Improve.ToolBarUIC", "requestCode:" + i16 + ",grantResults:" + grantResults[0], null);
        if (i16 == 16) {
            if (grantResults[0] == 0) {
                o0 o0Var = p1.f293214a;
                d05.e.launch$default(this, kotlinx.coroutines.internal.b0.f293133a, null, new n(this, null), 2, null);
            } else {
                int i17 = kotlin.jvm.internal.o.b("android.permission.CAMERA", permissions[0]) ? R.string.hh8 : R.string.hhn;
                if (grantResults[0] != 0) {
                    e1.B(getContext(), getString(i17), getString(R.string.hht), getString(R.string.g6z), getString(R.string.f46319sg), false, new o(this), p.f217618d);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onRequestPermissionsResult", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
    }
}
