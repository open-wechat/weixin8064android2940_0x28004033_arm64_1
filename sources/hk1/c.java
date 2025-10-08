package hk1;

import android.content.Intent;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.mmdata.rpt.BizRecentReadReportStruct;
import com.tencent.mm.plugin.brandservice.ui.personalcenter.recentread.BizPCRecentReadUI;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;
import wq4.nj;

/* loaded from: classes3.dex */
public final class c implements c75.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f262346d;

    public c(o oVar) {
        this.f262346d = oVar;
    }

    @Override // c75.u
    public boolean F(View itemView, MotionEvent event, c75.c cVar, int i16) {
        jk1.e item = (jk1.e) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(item, "item");
        if (event.getAction() != 0) {
            return false;
        }
        int rawX = (int) event.getRawX();
        o oVar = this.f262346d;
        oVar.f262387q = rawX;
        oVar.f262388r = (int) event.getRawY();
        return false;
    }

    @Override // c75.u
    public void G(View itemView, c75.c cVar, int i16) {
        jk1.e data = (jk1.e) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(data, "data");
        if (data.f280498e == jk1.n.f280517f) {
            o oVar = this.f262346d;
            oVar.f262377d.add(data);
            BizRecentReadReportStruct bizRecentReadReportStruct = new BizRecentReadReportStruct();
            bizRecentReadReportStruct.f52718d = 1L;
            AppCompatActivity activity = oVar.getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.brandservice.ui.personalcenter.recentread.BizPCRecentReadUI");
            bizRecentReadReportStruct.f52719e = ((BizPCRecentReadUI) activity).f88627f;
            nj njVar = data.f280497d;
            bizRecentReadReportStruct.f52720f = bizRecentReadReportStruct.b("bizuin", njVar.f405694n, true);
            bizRecentReadReportStruct.f52721g = njVar.f405695o;
            bizRecentReadReportStruct.f52722h = njVar.f405696p;
            bizRecentReadReportStruct.f52723i = 0L;
            bizRecentReadReportStruct.f52724j = System.currentTimeMillis();
            bizRecentReadReportStruct.k();
            m2.j(d05.o.TAG, "onClick jump to title:" + njVar.f405689f + ", url:" + njVar.f405688e, null);
            Intent intent = new Intent();
            String strA = rn0.f0.a(njVar.f405688e, 90, 245, ((int) System.currentTimeMillis()) / 1000);
            intent.putExtra("rawUrl", strA);
            intent.putExtra("geta8key_scene", 56);
            intent.putExtra("srcDisplayname", njVar.f405690g);
            intent.putExtra("key_enable_fts_quick", true);
            ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).getClass();
            if (p1.e(1)) {
                if (((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).M(oVar.getContext(), strA, njVar.f405693m, false, 90, 245, intent)) {
                    m2.j(d05.o.TAG, "jump to TmplWebview", null);
                    return;
                }
            }
            oq4.l.j(oVar.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
        }
    }

    @Override // c75.u
    public boolean y(View itemView, c75.c cVar, int i16) throws Resources.NotFoundException {
        jk1.e data = (jk1.e) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(data, "data");
        if (data.f280498e != jk1.n.f280517f) {
            return false;
        }
        o oVar = this.f262346d;
        oVar.getClass();
        StringBuilder sb6 = new StringBuilder("popMenu, title:");
        nj njVar = data.f280497d;
        sb6.append(njVar.f405689f);
        sb6.append(", url:");
        sb6.append(njVar.f405688e);
        m2.j(d05.o.TAG, sb6.toString(), null);
        o55.r rVar = new o55.r(oVar.getContext());
        rVar.C = false;
        rVar.h(itemView, new l(oVar), new m(oVar, data, i16), oVar.f262387q, oVar.f262388r);
        return true;
    }
}
