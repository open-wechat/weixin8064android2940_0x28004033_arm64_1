package ir3;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes4.dex */
public final class g extends lr3.j {
    public i1 A;

    @Override // lr3.j
    public int c() {
        SnsMethodCalculate.markStartTimeMs("getDeleteHalfScreenLayoutId", "com.tencent.mm.plugin.sns.ad.halfscreen.AdDownloadAppHalfScreenHelper");
        SnsMethodCalculate.markEndTimeMs("getDeleteHalfScreenLayoutId", "com.tencent.mm.plugin.sns.ad.halfscreen.AdDownloadAppHalfScreenHelper");
        return R.layout.f44774zx;
    }

    @Override // lr3.j
    public int d() {
        SnsMethodCalculate.markStartTimeMs("getDownloadHalfScreenLayoutId", "com.tencent.mm.plugin.sns.ad.halfscreen.AdDownloadAppHalfScreenHelper");
        SnsMethodCalculate.markEndTimeMs("getDownloadHalfScreenLayoutId", "com.tencent.mm.plugin.sns.ad.halfscreen.AdDownloadAppHalfScreenHelper");
        return R.layout.f45218bj3;
    }

    @Override // lr3.j
    public String k() {
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.halfscreen.AdDownloadAppHalfScreenHelper");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.halfscreen.AdDownloadAppHalfScreenHelper");
        return "AdDownloadAppHalfScreenHelper";
    }

    @Override // lr3.j
    public void l() {
        i1 i1Var;
        SnsMethodCalculate.markStartTimeMs("hideDownloadHalfScreen", "com.tencent.mm.plugin.sns.ad.halfscreen.AdDownloadAppHalfScreenHelper");
        i1 i1Var2 = this.A;
        boolean z16 = false;
        if (i1Var2 != null && i1Var2.i()) {
            z16 = true;
        }
        if (z16 && (i1Var = this.A) != null) {
            i1Var.t();
        }
        SnsMethodCalculate.markEndTimeMs("hideDownloadHalfScreen", "com.tencent.mm.plugin.sns.ad.halfscreen.AdDownloadAppHalfScreenHelper");
    }

    @Override // lr3.j
    public void s(int i16, int i17) throws Resources.NotFoundException {
        i1 i1Var;
        SnsMethodCalculate.markStartTimeMs("showDownloadHalfScreen", "com.tencent.mm.plugin.sns.ad.halfscreen.AdDownloadAppHalfScreenHelper");
        if (f() == null) {
            k();
            m2.e("AdDownloadAppHalfScreenHelper", "showBottomSheet, adDownloadParams is null", null);
            SnsMethodCalculate.markEndTimeMs("showDownloadHalfScreen", "com.tencent.mm.plugin.sns.ad.halfscreen.AdDownloadAppHalfScreenHelper");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.halfscreen.AdDownloadAppHalfScreenHelper");
        boolean z16 = false;
        if (this.A == null) {
            m();
            View viewG = g();
            WeImageView weImageView = viewG != null ? (WeImageView) viewG.findViewById(R.id.close_icon) : null;
            if (weImageView != null) {
                weImageView.setOnClickListener(new d(this));
            }
            View viewI = i();
            WeImageView weImageView2 = viewI != null ? (WeImageView) viewI.findViewById(R.id.aac) : null;
            if (weImageView2 != null) {
                weImageView2.setOnClickListener(new e(this));
            }
            this.A = new i1(h(), 1, false);
            View viewG2 = g();
            ViewGroup.LayoutParams layoutParams = viewG2 != null ? viewG2.getLayoutParams() : null;
            if (layoutParams != null) {
                layoutParams.width = -1;
            }
            View viewG3 = g();
            ViewGroup.LayoutParams layoutParams2 = viewG3 != null ? viewG3.getLayoutParams() : null;
            if (layoutParams2 != null) {
                layoutParams2.height = -2;
            }
            if (g() instanceof LinearLayout) {
                View viewG4 = g();
                kotlin.jvm.internal.o.e(viewG4, "null cannot be cast to non-null type android.widget.LinearLayout");
                ((LinearLayout) viewG4).setOrientation(1);
            }
            i1 i1Var2 = this.A;
            if (i1Var2 != null) {
                i1Var2.r(g(), true);
            }
            i1 i1Var3 = this.A;
            if (i1Var3 != null) {
                i1Var3.M1 = true;
            }
            if (i1Var3 != null) {
                i1Var3.e(true);
            }
            i1 i1Var4 = this.A;
            if (i1Var4 != null) {
                i1Var4.f198453d = new f(this);
            }
        }
        q();
        i1 i1Var5 = this.A;
        if (i1Var5 != null && !i1Var5.i()) {
            z16 = true;
        }
        if (z16 && (i1Var = this.A) != null) {
            i1Var.u();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        SnsMethodCalculate.markStartTimeMs("setMLoadFinishTime", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        this.f299370w = jCurrentTimeMillis;
        SnsMethodCalculate.markEndTimeMs("setMLoadFinishTime", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        SnsMethodCalculate.markEndTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.halfscreen.AdDownloadAppHalfScreenHelper");
        b(i16, i17);
        SnsMethodCalculate.markEndTimeMs("showDownloadHalfScreen", "com.tencent.mm.plugin.sns.ad.halfscreen.AdDownloadAppHalfScreenHelper");
    }

    @Override // lr3.j
    public void t(View view) {
        SnsMethodCalculate.markStartTimeMs("updateDownloadHalfScreenView", "com.tencent.mm.plugin.sns.ad.halfscreen.AdDownloadAppHalfScreenHelper");
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("updateDownloadHalfScreenView", "com.tencent.mm.plugin.sns.ad.halfscreen.AdDownloadAppHalfScreenHelper");
            return;
        }
        i1 i1Var = this.A;
        if (i1Var != null) {
            i1Var.r(view, true);
        }
        SnsMethodCalculate.markEndTimeMs("updateDownloadHalfScreenView", "com.tencent.mm.plugin.sns.ad.halfscreen.AdDownloadAppHalfScreenHelper");
    }
}
