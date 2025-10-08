package com.tencent.mm.plugin.sns.ad.halfscreen;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv3.m;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import ir3.s;
import ir3.t;
import ir3.u;
import ir3.v;
import ir3.w;
import ir3.x;
import is4.a;
import java.util.Iterator;
import java.util.List;
import jr3.b;
import kotlin.Metadata;
import mr3.h;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/halfscreen/AdGalleryOpenAppHalfScreenHelper;", "Lcom/tencent/mm/plugin/sns/ad/halfscreen/service/HalfScreenOpenAppHelper;", "Landroid/content/Context;", "mContext", "<init>", "(Landroid/content/Context;)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public class AdGalleryOpenAppHalfScreenHelper extends HalfScreenOpenAppHelper {

    /* renamed from: o, reason: collision with root package name */
    public final String f152913o;

    /* renamed from: p, reason: collision with root package name */
    public i1 f152914p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f152915q;

    /* renamed from: r, reason: collision with root package name */
    public LinearLayout f152916r;

    /* renamed from: s, reason: collision with root package name */
    public LinearLayout f152917s;

    /* renamed from: t, reason: collision with root package name */
    public FrameLayout f152918t;

    /* renamed from: u, reason: collision with root package name */
    public FrameLayout f152919u;

    /* renamed from: v, reason: collision with root package name */
    public FrameLayout f152920v;

    public AdGalleryOpenAppHalfScreenHelper(Context context) {
        super(context);
        this.f152913o = "AdGalleryOpenAppHalfScreenHelper";
    }

    @Override // com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper
    public int c() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        return R.layout.dpm;
    }

    @Override // com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper
    public String i() {
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        return this.f152913o;
    }

    @Override // com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper
    public void j() {
        i1 i1Var;
        SnsMethodCalculate.markStartTimeMs("hideOpenAppHalfScreen", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        i1 i1Var2 = this.f152914p;
        boolean z16 = false;
        if (i1Var2 != null && i1Var2.i()) {
            z16 = true;
        }
        if (z16 && (i1Var = this.f152914p) != null) {
            i1Var.t();
        }
        SnsMethodCalculate.markEndTimeMs("hideOpenAppHalfScreen", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
    }

    @Override // com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper
    public void n() {
        String str;
        h hVarB;
        TextView textView;
        String str2;
        h hVarB2;
        h hVarB3;
        SnsMethodCalculate.markStartTimeMs("refreshUI", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        super.n();
        b bVarD = d();
        List list = null;
        if (bVarD == null || (hVarB3 = bVarD.b()) == null) {
            str = null;
        } else {
            SnsMethodCalculate.markStartTimeMs("getAppDesc", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
            str = hVarB3.f306397j;
            SnsMethodCalculate.markEndTimeMs("getAppDesc", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
        }
        if (!(str == null || str.length() == 0) && (textView = this.f152915q) != null) {
            b bVarD2 = d();
            if (bVarD2 == null || (hVarB2 = bVarD2.b()) == null) {
                str2 = null;
            } else {
                SnsMethodCalculate.markStartTimeMs("getAppDesc", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
                str2 = hVarB2.f306397j;
                SnsMethodCalculate.markEndTimeMs("getAppDesc", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
            }
            textView.setText(str2);
        }
        b bVarD3 = d();
        if (bVarD3 != null && (hVarB = bVarD3.b()) != null) {
            SnsMethodCalculate.markStartTimeMs("getAppImageList", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
            list = hVarB.f306398k;
            SnsMethodCalculate.markEndTimeMs("getAppImageList", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
        }
        s(list);
        SnsMethodCalculate.markEndTimeMs("refreshUI", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
    }

    public int p() {
        int i16;
        h hVarB;
        SnsMethodCalculate.markStartTimeMs("getExpandClickArea", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        b bVarD = d();
        if (bVarD == null || (hVarB = bVarD.b()) == null) {
            i16 = 0;
        } else {
            SnsMethodCalculate.markStartTimeMs("getExpandClickArea", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
            i16 = hVarB.f306393f;
            SnsMethodCalculate.markEndTimeMs("getExpandClickArea", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
        }
        SnsMethodCalculate.markEndTimeMs("getExpandClickArea", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        return i16;
    }

    public int q() {
        int i16;
        h hVarB;
        SnsMethodCalculate.markStartTimeMs("getForbidTapBgToClose", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        b bVarD = d();
        if (bVarD == null || (hVarB = bVarD.b()) == null) {
            i16 = 0;
        } else {
            SnsMethodCalculate.markStartTimeMs("getForbidTapBgToClose", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
            i16 = hVarB.f306394g;
            SnsMethodCalculate.markEndTimeMs("getForbidTapBgToClose", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
        }
        SnsMethodCalculate.markEndTimeMs("getForbidTapBgToClose", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        return i16;
    }

    public void r() {
        SnsMethodCalculate.markStartTimeMs("initExpandAreaClick", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        FrameLayout frameLayout = this.f152918t;
        if (frameLayout != null) {
            frameLayout.setOnClickListener(new t(this));
        }
        FrameLayout frameLayout2 = this.f152919u;
        if (frameLayout2 != null) {
            frameLayout2.setOnClickListener(new u(this));
        }
        SnsMethodCalculate.markEndTimeMs("initExpandAreaClick", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
    }

    public final void s(List list) {
        SnsMethodCalculate.markStartTimeMs("refreshGalleryUI", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        if (g() == null) {
            SnsMethodCalculate.markEndTimeMs("refreshGalleryUI", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
            return;
        }
        int i16 = nk.b(a3.f181960a).x;
        int iB = a.b(g(), 55) * 2;
        int iB2 = a.b(g(), 8);
        int i17 = ((i16 - iB) - (iB2 * 2)) / 3;
        int i18 = (i17 * 16) / 9;
        int i19 = 0;
        if (!(list == null || list.isEmpty())) {
            int size = list.size();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int i26 = i19 + 1;
                String str = (String) it.next();
                MMRoundCornerImageView mMRoundCornerImageView = new MMRoundCornerImageView(g());
                mMRoundCornerImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                mMRoundCornerImageView.setRadius(a.b(g(), 6));
                m.a(str, mMRoundCornerImageView);
                LinearLayout linearLayout = this.f152916r;
                if (linearLayout != null) {
                    linearLayout.addView(mMRoundCornerImageView);
                }
                ViewGroup.LayoutParams layoutParams = mMRoundCornerImageView.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.width = i17;
                    marginLayoutParams.height = i18;
                } else {
                    marginLayoutParams = null;
                }
                if (i19 != size - 1 && marginLayoutParams != null) {
                    marginLayoutParams.rightMargin = iB2;
                }
                i19 = i26;
            }
        }
        LinearLayout linearLayout2 = this.f152916r;
        Object layoutParams2 = linearLayout2 != null ? linearLayout2.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.height = i18;
        }
        SnsMethodCalculate.markEndTimeMs("refreshGalleryUI", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
    }

    public void t() {
        SnsMethodCalculate.markStartTimeMs("setOnBottomSheetDismissListener", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        i1 i1Var = this.f152914p;
        if (i1Var != null) {
            i1Var.p(new v(this));
        }
        SnsMethodCalculate.markEndTimeMs("setOnBottomSheetDismissListener", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
    }

    public final void u(b bVar) {
        i1 i1Var;
        i1 i1Var2;
        ViewTreeObserver viewTreeObserver;
        SnsMethodCalculate.markStartTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        if (bVar == null) {
            m2.e(i(), "showBottomSheet, adOpenAppParams is null", null);
            SnsMethodCalculate.markEndTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
            return;
        }
        m(bVar);
        SnsMethodCalculate.markStartTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        boolean z16 = false;
        if (this.f152914p == null) {
            k();
            View viewF = f();
            WeImageView weImageView = viewF != null ? (WeImageView) viewF.findViewById(R.id.close_icon) : null;
            View viewF2 = f();
            this.f152915q = viewF2 != null ? (TextView) viewF2.findViewById(R.id.a0x) : null;
            View viewF3 = f();
            this.f152916r = viewF3 != null ? (LinearLayout) viewF3.findViewById(R.id.ghu) : null;
            if (weImageView != null) {
                weImageView.setOnClickListener(new w(this));
            }
            if (p() == 1) {
                View viewF4 = f();
                this.f152917s = viewF4 != null ? (LinearLayout) viewF4.findViewById(R.id.qep) : null;
                View viewF5 = f();
                this.f152918t = viewF5 != null ? (FrameLayout) viewF5.findViewById(R.id.qer) : null;
                View viewF6 = f();
                this.f152919u = viewF6 != null ? (FrameLayout) viewF6.findViewById(R.id.qeq) : null;
                View viewF7 = f();
                this.f152920v = viewF7 != null ? (FrameLayout) viewF7.findViewById(R.id.mbp) : null;
                r();
                FrameLayout frameLayout = this.f152919u;
                if (frameLayout != null) {
                    frameLayout.setOnTouchListener(new x(this));
                }
                SnsMethodCalculate.markStartTimeMs("doExpandClickAreaLogic", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
                View viewF8 = f();
                if (viewF8 != null && (viewTreeObserver = viewF8.getViewTreeObserver()) != null) {
                    viewTreeObserver.addOnPreDrawListener(new s(this));
                }
                SnsMethodCalculate.markEndTimeMs("doExpandClickAreaLogic", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
            }
            this.f152914p = new i1(g(), 1, false);
            View viewF9 = f();
            ViewGroup.LayoutParams layoutParams = viewF9 != null ? viewF9.getLayoutParams() : null;
            if (layoutParams != null) {
                layoutParams.width = -1;
            }
            View viewF10 = f();
            ViewGroup.LayoutParams layoutParams2 = viewF10 != null ? viewF10.getLayoutParams() : null;
            if (layoutParams2 != null) {
                layoutParams2.height = -2;
            }
            i1 i1Var3 = this.f152914p;
            if (i1Var3 != null) {
                i1Var3.r(f(), true);
            }
            i1 i1Var4 = this.f152914p;
            if (i1Var4 != null) {
                i1Var4.M1 = true;
            }
            if (i1Var4 != null) {
                i1Var4.e(true);
            }
            if (q() == 1 && (i1Var2 = this.f152914p) != null) {
                i1Var2.n(false);
            }
            t();
        }
        a();
        n();
        i1 i1Var5 = this.f152914p;
        if (i1Var5 != null && !i1Var5.i()) {
            z16 = true;
        }
        if (z16 && (i1Var = this.f152914p) != null) {
            i1Var.u();
        }
        SnsMethodCalculate.markEndTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        SnsMethodCalculate.markEndTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
    }
}
