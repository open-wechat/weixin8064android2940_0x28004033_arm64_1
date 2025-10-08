package com.tencent.mm.plugin.sns.ad.halfscreen.service;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import jr3.b;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lr3.k;
import mr3.h;
import mt3.o0;
import nr3.z;
import pw3.b0;
import pw3.c;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0003\u001a\u00020\u0002H\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/halfscreen/service/HalfScreenOpenAppHelper;", "Landroidx/lifecycle/x;", "Loh5/f0;", "onUIPause", "Landroid/content/Context;", "mContext", "<init>", "(Landroid/content/Context;)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public abstract class HalfScreenOpenAppHelper implements x {

    /* renamed from: d */
    public final Context f152930d;

    /* renamed from: e */
    public final String f152931e = "AdOpenAppHalfScreenHelper";

    /* renamed from: f */
    public MMRoundCornerImageView f152932f;

    /* renamed from: g */
    public TextView f152933g;

    /* renamed from: h */
    public Button f152934h;

    /* renamed from: i */
    public View f152935i;

    /* renamed from: m */
    public b f152936m;

    /* renamed from: n */
    public c f152937n;

    public HalfScreenOpenAppHelper(Context context) {
        this.f152930d = context;
    }

    public final void a() {
        SnsMethodCalculate.markStartTimeMs("addObserver", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
        Object obj = this.f152930d;
        if (obj instanceof y) {
            o.e(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            ((y) obj).getLifecycle().a(this);
            m2.j(i(), "addObserver", null);
        }
        SnsMethodCalculate.markEndTimeMs("addObserver", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
    }

    public final c b() {
        SnsMethodCalculate.markStartTimeMs("getAdConversionOnlineParams", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
        c cVar = this.f152937n;
        SnsMethodCalculate.markEndTimeMs("getAdConversionOnlineParams", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
        return cVar;
    }

    public abstract int c();

    public final b d() {
        SnsMethodCalculate.markStartTimeMs("getMAdOpenAppParams", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
        b bVar = this.f152936m;
        SnsMethodCalculate.markEndTimeMs("getMAdOpenAppParams", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
        return bVar;
    }

    public final MMRoundCornerImageView e() {
        SnsMethodCalculate.markStartTimeMs("getMAppIcon", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
        MMRoundCornerImageView mMRoundCornerImageView = this.f152932f;
        SnsMethodCalculate.markEndTimeMs("getMAppIcon", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
        return mMRoundCornerImageView;
    }

    public final View f() {
        SnsMethodCalculate.markStartTimeMs("getMContentView", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
        View view = this.f152935i;
        SnsMethodCalculate.markEndTimeMs("getMContentView", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
        return view;
    }

    public final Context g() {
        SnsMethodCalculate.markStartTimeMs("getMContext", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
        SnsMethodCalculate.markEndTimeMs("getMContext", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
        return this.f152930d;
    }

    public final Button h() {
        SnsMethodCalculate.markStartTimeMs("getMOpenAppBtn", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
        Button button = this.f152934h;
        SnsMethodCalculate.markEndTimeMs("getMOpenAppBtn", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
        return button;
    }

    public String i() {
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
        return this.f152931e;
    }

    public abstract void j();

    public final void k() {
        SnsMethodCalculate.markStartTimeMs("initContentView", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
        View viewInflate = LayoutInflater.from(this.f152930d).inflate(c(), (ViewGroup) null);
        o.f(viewInflate, "inflate(...)");
        this.f152932f = (MMRoundCornerImageView) viewInflate.findViewById(R.id.a15);
        this.f152933g = (TextView) viewInflate.findViewById(R.id.a1o);
        this.f152934h = (Button) viewInflate.findViewById(R.id.kim);
        this.f152935i = viewInflate;
        l();
        SnsMethodCalculate.markEndTimeMs("initContentView", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
    }

    public void l() {
        SnsMethodCalculate.markStartTimeMs("initOpenAppBtnClick", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
        Button button = this.f152934h;
        if (button != null) {
            button.setOnClickListener(new k(this));
        }
        SnsMethodCalculate.markEndTimeMs("initOpenAppBtnClick", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
    }

    public void m(b adOpenAppParams) {
        SnsMethodCalculate.markStartTimeMs("initParamsAndReport", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
        o.g(adOpenAppParams, "adOpenAppParams");
        this.f152936m = adOpenAppParams;
        o0 o0VarD = adOpenAppParams.d();
        if (o0VarD != null) {
            o0VarD.f306774j = 106;
        }
        o0 o0VarD2 = adOpenAppParams.d();
        String str = o0VarD2 != null ? o0VarD2.f306765a : null;
        SnsMethodCalculate.markStartTimeMs("getAppId", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdOpenAppParams");
        String str2 = adOpenAppParams.f283243a;
        SnsMethodCalculate.markEndTimeMs("getAppId", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdOpenAppParams");
        o0 o0VarD3 = adOpenAppParams.d();
        String str3 = o0VarD3 != null ? o0VarD3.f306766b : null;
        o0 o0VarD4 = adOpenAppParams.d();
        String str4 = o0VarD4 != null ? o0VarD4.f306767c : null;
        o0 o0VarD5 = adOpenAppParams.d();
        boolean z16 = false;
        b0.f(str, str2, 0, 2, str3, str4, o0VarD5 != null ? o0VarD5.f306768d : 0, 1);
        o0 o0VarD6 = adOpenAppParams.d();
        String str5 = o0VarD6 != null ? o0VarD6.f306766b : null;
        o0 o0VarD7 = adOpenAppParams.d();
        String str6 = o0VarD7 != null ? o0VarD7.f306769e : null;
        o0 o0VarD8 = adOpenAppParams.d();
        int i16 = o0VarD8 != null ? o0VarD8.f306770f : 0;
        o0 o0VarD9 = adOpenAppParams.d();
        String str7 = o0VarD9 != null ? o0VarD9.f306767c : null;
        o0 o0VarD10 = adOpenAppParams.d();
        String str8 = o0VarD10 != null ? o0VarD10.f306771g : null;
        o0 o0VarD11 = adOpenAppParams.d();
        String str9 = o0VarD11 != null ? o0VarD11.f306772h : null;
        o0 o0VarD12 = adOpenAppParams.d();
        c cVar = new c(str5, str6, i16, str7, str8, str9, o0VarD12 != null ? o0VarD12.f306773i : null);
        this.f152937n = cVar;
        cVar.c(106);
        o0 o0VarD13 = adOpenAppParams.d();
        if (o0VarD13 != null && o0VarD13.f306768d == 1) {
            z16 = true;
        }
        if (z16) {
            c cVar2 = this.f152937n;
            if (cVar2 != null) {
                cVar2.b(4);
            }
        } else {
            c cVar3 = this.f152937n;
            if (cVar3 != null) {
                cVar3.b(1);
            }
        }
        z.k(this.f152937n);
        z.j(this.f152937n);
        SnsMethodCalculate.markEndTimeMs("initParamsAndReport", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
    }

    public void n() {
        String str;
        String str2;
        Button button;
        h hVarB;
        h hVarB2;
        TextView textView;
        h hVarB3;
        h hVarB4;
        String str3;
        h hVarB5;
        h hVarB6;
        SnsMethodCalculate.markStartTimeMs("refreshUI", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
        b bVar = this.f152936m;
        String str4 = null;
        if (bVar == null || (hVarB6 = bVar.b()) == null) {
            str = null;
        } else {
            SnsMethodCalculate.markStartTimeMs("getAppIcon", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
            SnsMethodCalculate.markEndTimeMs("getAppIcon", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
            str = hVarB6.f306388a;
        }
        if (!x8.K0(str)) {
            b bVar2 = this.f152936m;
            if (bVar2 == null || (hVarB5 = bVar2.b()) == null) {
                str3 = null;
            } else {
                SnsMethodCalculate.markStartTimeMs("getAppIcon", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
                SnsMethodCalculate.markEndTimeMs("getAppIcon", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
                str3 = hVarB5.f306388a;
            }
            bv3.z.c(str3, this.f152932f);
        }
        b bVar3 = this.f152936m;
        if (!x8.K0((bVar3 == null || (hVarB4 = bVar3.b()) == null) ? null : hVarB4.a()) && (textView = this.f152933g) != null) {
            b bVar4 = this.f152936m;
            textView.setText((bVar4 == null || (hVarB3 = bVar4.b()) == null) ? null : hVarB3.a());
        }
        b bVar5 = this.f152936m;
        if (bVar5 == null || (hVarB2 = bVar5.b()) == null) {
            str2 = null;
        } else {
            SnsMethodCalculate.markStartTimeMs("getBtnTitle", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
            SnsMethodCalculate.markEndTimeMs("getBtnTitle", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
            str2 = hVarB2.f306390c;
        }
        if (!x8.K0(str2) && (button = this.f152934h) != null) {
            b bVar6 = this.f152936m;
            if (bVar6 != null && (hVarB = bVar6.b()) != null) {
                SnsMethodCalculate.markStartTimeMs("getBtnTitle", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
                SnsMethodCalculate.markEndTimeMs("getBtnTitle", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
                str4 = hVarB.f306390c;
            }
            button.setText(str4);
        }
        SnsMethodCalculate.markEndTimeMs("refreshUI", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
    }

    public final void o() {
        SnsMethodCalculate.markStartTimeMs("removeObserver", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
        Object obj = this.f152930d;
        if (obj instanceof y) {
            o.e(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            ((y) obj).getLifecycle().c(this);
            m2.j(i(), "removeObserver", null);
        }
        SnsMethodCalculate.markEndTimeMs("removeObserver", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
    }

    @l0(m.ON_PAUSE)
    public final void onUIPause() {
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
        j();
        m2.j(i(), "onUIPause", null);
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
    }
}
