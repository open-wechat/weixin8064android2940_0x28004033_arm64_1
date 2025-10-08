package com.tencent.mm.plugin.sns.ad.download;

import android.content.Context;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import au3.k;
import b32.h1;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.j3;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r3;
import cr3.a0;
import cr3.b0;
import cr3.d0;
import cr3.o;
import cr3.w;
import cr3.y;
import cr3.z;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.q2;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import lr3.a;
import lr3.j;
import oh5.g;
import oh5.h;
import oh5.n;
import pw3.c;
import rd5.f;
import zk5.u;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B?\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0004\u001a\u00020\u0003H\u0007J\b\u0010\u0005\u001a\u00020\u0003H\u0007\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/download/DownloadHelper;", "Llr3/a;", "Landroidx/lifecycle/x;", "Loh5/f0;", "onUIPause", "onUIDestroy", "Landroid/content/Context;", "mContext", "Ljr3/a;", "mDownloadParams", "Lb32/h1;", "mHalfScreenListener", "Lau3/k;", "mAdClickActionStateChangeListener", "Lcom/tencent/mm/plugin/sns/ad/adxml/AdClickActionInfo;", "mAdClickActionInfo", "<init>", "(Landroid/content/Context;Ljr3/a;Lb32/h1;Lau3/k;Lcom/tencent/mm/plugin/sns/ad/adxml/AdClickActionInfo;)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class DownloadHelper implements a, x {

    /* renamed from: d */
    public final Context f152890d;

    /* renamed from: e */
    public final jr3.a f152891e;

    /* renamed from: f */
    public final h1 f152892f;

    /* renamed from: g */
    public final k f152893g;

    /* renamed from: h */
    public final AdClickActionInfo f152894h;

    /* renamed from: i */
    public final g f152895i;

    /* renamed from: m */
    public final g f152896m;

    /* renamed from: n */
    public final g f152897n;

    /* renamed from: o */
    public x0 f152898o;

    /* renamed from: p */
    public r3 f152899p;

    /* renamed from: q */
    public boolean f152900q;

    /* renamed from: r */
    public int f152901r;

    /* renamed from: s */
    public final h2 f152902s;

    /* renamed from: t */
    public r3 f152903t;

    /* renamed from: u */
    public final q0 f152904u;

    public DownloadHelper(Context context, jr3.a aVar, h1 h1Var, k kVar, AdClickActionInfo adClickActionInfo) {
        this.f152890d = context;
        this.f152891e = aVar;
        this.f152892f = h1Var;
        this.f152893g = kVar;
        this.f152894h = adClickActionInfo;
        this.f152895i = h.a(new z(this));
        this.f152896m = h.a(new a0(this));
        this.f152897n = h.a(b0.f205559d);
        this.f152902s = q2.a(1, 0, u.DROP_OLDEST);
        int i16 = q0.J0;
        this.f152904u = new d0(p0.f293213d);
    }

    public static final /* synthetic */ q0 b(DownloadHelper downloadHelper) {
        SnsMethodCalculate.markStartTimeMs("access$getExceptionHandler$p", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        q0 q0Var = downloadHelper.f152904u;
        SnsMethodCalculate.markEndTimeMs("access$getExceptionHandler$p", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        return q0Var;
    }

    public static final /* synthetic */ j c(DownloadHelper downloadHelper) {
        SnsMethodCalculate.markStartTimeMs("access$getMAdDownloadAppHalfScreenHelper", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        j jVarH = downloadHelper.h();
        SnsMethodCalculate.markEndTimeMs("access$getMAdDownloadAppHalfScreenHelper", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        return jVarH;
    }

    public static final o d(DownloadHelper downloadHelper) {
        SnsMethodCalculate.markStartTimeMs("access$getMDownloadCallback", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        downloadHelper.getClass();
        SnsMethodCalculate.markStartTimeMs("getMDownloadCallback", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        o oVar = (o) ((n) downloadHelper.f152896m).getValue();
        SnsMethodCalculate.markEndTimeMs("getMDownloadCallback", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        SnsMethodCalculate.markEndTimeMs("access$getMDownloadCallback", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        return oVar;
    }

    public static final /* synthetic */ jr3.a e(DownloadHelper downloadHelper) {
        SnsMethodCalculate.markStartTimeMs("access$getMDownloadParams$p", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        jr3.a aVar = downloadHelper.f152891e;
        SnsMethodCalculate.markEndTimeMs("access$getMDownloadParams$p", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        return aVar;
    }

    public final void f() {
        String strB;
        SnsMethodCalculate.markStartTimeMs("doExternalClick", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        jr3.a aVar = this.f152891e;
        if (aVar == null) {
            m2.e("DownloadHelper", "doClick, mDownloadParams is null", null);
            SnsMethodCalculate.markEndTimeMs("doExternalClick", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
            return;
        }
        String strB2 = aVar.b();
        if (x8.K0(strB2)) {
            m2.e("DownloadHelper", "doClick, appId is null", null);
            SnsMethodCalculate.markEndTimeMs("doExternalClick", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
            return;
        }
        mr3.g gVarD = aVar.d();
        if (gVarD == null) {
            m2.e("DownloadHelper", "doClick, downloadInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("doExternalClick", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
            return;
        }
        int i16 = kotlin.jvm.internal.o.b(aVar.j(), Boolean.TRUE) ? 1 : 2;
        SnsMethodCalculate.markStartTimeMs("getAId", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdDownloadParams");
        String str = aVar.f283239k;
        SnsMethodCalculate.markEndTimeMs("getAId", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdDownloadParams");
        String strH = aVar.h();
        String strI = aVar.i();
        String strA = aVar.a();
        SnsMethodCalculate.markStartTimeMs("getPId", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdDownloadParams");
        String str2 = aVar.f283241m;
        SnsMethodCalculate.markEndTimeMs("getPId", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdDownloadParams");
        j3 j3Var = new j3(str, strH, strI, "", 0, strA, str2, i16, 5, 1);
        c cVar = new c(strI, "", 0, strA, str, strH, str2);
        j jVarH = h();
        jVarH.getClass();
        SnsMethodCalculate.markStartTimeMs("setHalfScreenBtnClickListener", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        jVarH.f299368u = this;
        SnsMethodCalculate.markEndTimeMs("setHalfScreenBtnClickListener", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        j jVarH2 = h();
        jVarH2.getClass();
        SnsMethodCalculate.markStartTimeMs("initAdConversionOnlineParams", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        jVarH2.f299369v = new c(cVar.f331387a, cVar.f331388b, 0, cVar.f331390d, cVar.f331392f, cVar.f331393g, cVar.f331394h);
        SnsMethodCalculate.markEndTimeMs("initAdConversionOnlineParams", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        j jVarH3 = h();
        jVarH3.getClass();
        SnsMethodCalculate.markStartTimeMs("setAdDownloadParams", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        jVarH3.f299367t = aVar;
        SnsMethodCalculate.markEndTimeMs("setAdDownloadParams", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        Integer numE = aVar.e();
        int iIntValue = numE != null ? numE.intValue() : 0;
        if (iIntValue == 4) {
            j3Var.f155551p = 5;
        }
        m70.a aVar2 = m70.a.f302915a;
        mr3.g gVarD2 = aVar.d();
        if (gVarD2 == null || (strB = gVarD2.b()) == null) {
            strB = "";
        }
        String strH2 = aVar.h();
        aVar2.a(strB, strH2 != null ? strH2 : "");
        x0 x0Var = this.f152898o;
        if (x0Var != null) {
            y0.c(x0Var, null);
        }
        x0 x0VarB = y0.b();
        this.f152898o = x0VarB;
        o0 o0Var = p1.f293214a;
        l.d(x0VarB, kotlinx.coroutines.internal.b0.f293133a.plus(this.f152904u), null, new w(this, j3Var, cVar, iIntValue, i16, strB2, gVarD, null), 2, null);
        SnsMethodCalculate.markEndTimeMs("doExternalClick", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
    }

    public final int g() {
        SnsMethodCalculate.markStartTimeMs("getExternalClickDownloadStatus", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        int i16 = this.f152901r;
        SnsMethodCalculate.markEndTimeMs("getExternalClickDownloadStatus", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        return i16;
    }

    public final j h() {
        SnsMethodCalculate.markStartTimeMs("getMAdDownloadAppHalfScreenHelper", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        j jVar = (j) ((n) this.f152895i).getValue();
        SnsMethodCalculate.markEndTimeMs("getMAdDownloadAppHalfScreenHelper", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        return jVar;
    }

    public final Context i() {
        SnsMethodCalculate.markStartTimeMs("getMContext", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        SnsMethodCalculate.markEndTimeMs("getMContext", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        return this.f152890d;
    }

    public final f j() {
        SnsMethodCalculate.markStartTimeMs("getMDownloadExecutorService", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        f fVar = (f) ((n) this.f152897n).getValue();
        SnsMethodCalculate.markEndTimeMs("getMDownloadExecutorService", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        return fVar;
    }

    public final r3 k() {
        SnsMethodCalculate.markStartTimeMs("getProgressDialog", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        r3 r3Var = this.f152899p;
        SnsMethodCalculate.markEndTimeMs("getProgressDialog", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        return r3Var;
    }

    public void l(boolean z16) {
        String strB;
        SnsMethodCalculate.markStartTimeMs("onHalfScreenBtnClick", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        SnsMethodCalculate.markStartTimeMs("doHalfScreenClick", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        jr3.a aVar = this.f152891e;
        if (aVar == null) {
            m2.e("DownloadHelper", "doClick, mDownloadParams is null", null);
            SnsMethodCalculate.markEndTimeMs("doHalfScreenClick", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        } else {
            String strB2 = aVar.b();
            if (x8.K0(strB2)) {
                m2.e("DownloadHelper", "doClick, appId is null", null);
                SnsMethodCalculate.markEndTimeMs("doHalfScreenClick", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
            } else {
                mr3.g gVarD = aVar.d();
                if (gVarD == null) {
                    m2.e("DownloadHelper", "doClick, downloadInfo is null", null);
                    SnsMethodCalculate.markEndTimeMs("doHalfScreenClick", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
                } else {
                    int i16 = kotlin.jvm.internal.o.b(aVar.j(), Boolean.TRUE) ? 1 : 2;
                    SnsMethodCalculate.markStartTimeMs("getAId", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdDownloadParams");
                    String str = aVar.f283239k;
                    SnsMethodCalculate.markEndTimeMs("getAId", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdDownloadParams");
                    String strH = aVar.h();
                    String strI = aVar.i();
                    String strA = aVar.a();
                    SnsMethodCalculate.markStartTimeMs("getPId", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdDownloadParams");
                    String str2 = aVar.f283241m;
                    SnsMethodCalculate.markEndTimeMs("getPId", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdDownloadParams");
                    j3 j3Var = new j3(str, strH, strI, "", 0, strA, str2, i16, 5, 3);
                    Integer numE = aVar.e();
                    int iIntValue = numE != null ? numE.intValue() : 0;
                    if (iIntValue == 4) {
                        j3Var.f155551p = 4;
                    }
                    m70.a aVar2 = m70.a.f302915a;
                    mr3.g gVarD2 = aVar.d();
                    if (gVarD2 == null || (strB = gVarD2.b()) == null) {
                        strB = "";
                    }
                    String strH2 = aVar.h();
                    aVar2.a(strB, strH2 != null ? strH2 : "");
                    x0 x0Var = this.f152898o;
                    if (x0Var != null) {
                        y0.c(x0Var, null);
                    }
                    x0 x0VarB = y0.b();
                    this.f152898o = x0VarB;
                    o0 o0Var = p1.f293214a;
                    l.d(x0VarB, kotlinx.coroutines.internal.b0.f293133a.plus(this.f152904u), null, new y(this, j3Var, strB2, i16, iIntValue, z16, gVarD, null), 2, null);
                    SnsMethodCalculate.markEndTimeMs("doHalfScreenClick", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onHalfScreenBtnClick", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
    }

    public final void m() {
        SnsMethodCalculate.markStartTimeMs("refreshActionBtnUI", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        k kVar = this.f152893g;
        if (kVar == null) {
            SnsMethodCalculate.markEndTimeMs("refreshActionBtnUI", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
            return;
        }
        AdClickActionInfo adClickActionInfo = this.f152894h;
        if (adClickActionInfo == null) {
            SnsMethodCalculate.markEndTimeMs("refreshActionBtnUI", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        } else {
            kVar.a(adClickActionInfo);
            SnsMethodCalculate.markEndTimeMs("refreshActionBtnUI", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        }
    }

    @l0(m.ON_DESTROY)
    public final void onUIDestroy() {
        SnsMethodCalculate.markStartTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        m2.j("DownloadHelper", "onDestroy and unInitDownloadHandlerThread", null);
        SnsMethodCalculate.markStartTimeMs("unInitDownloadHandlerThread", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        j().shutdown();
        SnsMethodCalculate.markEndTimeMs("unInitDownloadHandlerThread", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        SnsMethodCalculate.markStartTimeMs("removeObserver", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        Object obj = this.f152890d;
        if (obj instanceof androidx.lifecycle.y) {
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            ((androidx.lifecycle.y) obj).getLifecycle().c(this);
        }
        SnsMethodCalculate.markEndTimeMs("removeObserver", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        SnsMethodCalculate.markEndTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
    }

    @l0(m.ON_PAUSE)
    public final void onUIPause() {
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        h().l();
        m2.j("DownloadHelper", "onUIPause", null);
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
    }

    public /* synthetic */ DownloadHelper(Context context, jr3.a aVar, h1 h1Var, k kVar, AdClickActionInfo adClickActionInfo, int i16, i iVar) {
        this(context, aVar, (i16 & 4) != 0 ? null : h1Var, (i16 & 8) != 0 ? null : kVar, (i16 & 16) != 0 ? null : adClickActionInfo);
    }
}
