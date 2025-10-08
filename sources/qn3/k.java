package qn3;

import an3.j0;
import an3.n0;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.scanner.box.BaseBoxDialogView;
import com.tencent.mm.plugin.scanner.box.ScanOCRDialogBackgroundOpView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes14.dex */
public final class k implements xm3.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f338233a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ xm3.o f338234b;

    public k(l lVar, xm3.o oVar) {
        this.f338233a = lVar;
        this.f338234b = oVar;
    }

    @Override // xm3.q
    public final void a(long j16, xm3.p result) {
        kotlin.jvm.internal.o.g(result, "result");
        m2.j("MicroMsg.ImageGalleryImageOCRHelper", "dealWithImageOcr onCallback session: %s, success: %b, errType: %s, errCode: %s, errMsg: %s, result: %s, reqKey: %s", Long.valueOf(j16), Boolean.valueOf(result.f425358c), Integer.valueOf(result.f425359d), Integer.valueOf(result.f425360e), result.f425361f, result.f425367l, result.f425363h);
        l lVar = this.f338233a;
        lVar.f338242h = true;
        m mVar = lVar.f338244j;
        if (mVar != null) {
            ((n) mVar).f338256c = result.f425369n;
        }
        if (!result.f425358c) {
            lVar.f(result.f425359d, result.f425360e);
            return;
        }
        String str = result.f425367l;
        if ((str == null || str.length() == 0) || result.f425368m) {
            lVar.f(4, 202);
            return;
        }
        Context context = lVar.f338235a;
        boolean z16 = context.getResources().getConfiguration().orientation == 2;
        float f16 = !z16 ? 0.7f : 1.0f;
        int i16 = !z16 ? 1 : 2;
        m2.j("MicroMsg.ImageGalleryImageOCRHelper", "showImageOCRResult ocrResultType: %d, isLandscape: %s, dialogHeightRate: %f, animationType: %s", Integer.valueOf(result.f425369n), Boolean.valueOf(z16), Float.valueOf(f16), Integer.valueOf(i16));
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        Bundle bundle = new Bundle();
        bundle.putLong("session_id", result.f425357b);
        bundle.putString("req_key", result.f425363h);
        bundle.putInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, this.f338234b.f425353n);
        bundle.putInt("template_type", 2);
        bundle.putFloat("fixed_dialog_height_rate", f16);
        bundle.putBoolean("enable_dialog_scroll", false);
        bundle.putBoolean("enable_cancel_outside", false);
        bundle.putBoolean("show_after_webview_ready", true);
        xm3.l lVar2 = lVar.f338237c;
        bundle.putBoolean("enable_full_screen", lVar2 != null ? lVar2.f425337a : true);
        xm3.l lVar3 = lVar.f338237c;
        bundle.putBoolean("enable_scroll_right_close", lVar3 != null ? lVar3.f425338b : false);
        p pVar = lVar.f338245k;
        if (pVar != null) {
            View view = lVar.f338239e;
            pVar.f338262h = view;
            if (view != null) {
                pVar.f338264m = view.getMeasuredWidth();
                pVar.f338263i = view.getMeasuredHeight();
            }
            pVar.f338261g = lVar.f338238d;
            pVar.f338271t = i16;
            pVar.f338270s = i16 != 1 ? i16 != 2 ? null : new rn3.a(i16) : new rn3.f(pVar.f338258d, i16);
            pVar.f338260f = lVar.f338237c;
        }
        j0 j0VarB = n0.b(context, bundle, lVar.f338248n);
        kotlin.jvm.internal.o.d(pVar);
        e eVar = new e(lVar, pVar);
        BaseBoxDialogView baseBoxDialogView = j0VarB.f4676q;
        if (baseBoxDialogView != null) {
            baseBoxDialogView.setBackgroundListener(eVar);
        }
        i listener = lVar.f338253s;
        kotlin.jvm.internal.o.g(listener, "listener");
        if (baseBoxDialogView != null) {
            baseBoxDialogView.setBackgroundTouchListener(listener);
        }
        if (i16 == 1) {
            Context context2 = j0VarB.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            ScanOCRDialogBackgroundOpView scanOCRDialogBackgroundOpView = new ScanOCRDialogBackgroundOpView(context2, null);
            lVar.f338249o = scanOCRDialogBackgroundOpView;
            scanOCRDialogBackgroundOpView.setOpListener(lVar.f338250p);
            an3.q qVar = lVar.f338249o;
            kotlin.jvm.internal.o.d(qVar);
            if (baseBoxDialogView != null) {
                baseBoxDialogView.setBackgroundOpView(qVar);
            }
        }
        lVar.f338247m = j0VarB;
    }
}
