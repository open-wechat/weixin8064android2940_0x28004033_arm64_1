package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class cj implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f97528d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.b f97529e;

    /* renamed from: f */
    public final /* synthetic */ ej f97530f;

    /* renamed from: g */
    public final /* synthetic */ BaseFinderFeed f97531g;

    /* renamed from: h */
    public final /* synthetic */ int f97532h;

    public cj(c75.s0 s0Var, com.tencent.mm.plugin.finder.feed.model.b bVar, ej ejVar, BaseFinderFeed baseFinderFeed, int i16) {
        this.f97528d = s0Var;
        this.f97529e = bVar;
        this.f97530f = ejVar;
        this.f97531g = baseFinderFeed;
        this.f97532h = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedSnsAdUIC$refreshAdDetail$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedSnsAdUIC", "refreshAdDetail onClick", null);
        c75.s0 s0Var = this.f97528d;
        if (s0Var.getAdapterPosition() == 0) {
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            wl2.q qVar = ((wl2.w) zVar.a((AppCompatActivity) context).a(wl2.w.class)).f393450f;
            if (qVar != null) {
                qVar.a();
                qVar.b("big_btn_click");
            }
        }
        com.tencent.mm.plugin.finder.feed.model.b bVar = this.f97529e;
        if (bVar != null) {
            ej.E3(this.f97530f, 2, this.f97531g.getFeedObject().getId(), this.f97532h, this.f97528d, 0, 0, 48, null);
            ((rq3.t) ((cw3.c0) bv4.n0.c(cw3.c0.class))).getClass();
            SnsMethodCalculate.markStartTimeMs("getAdInfoXml", "com.tencent.mm.plugin.sns.ad.SnsAdService");
            String strW = pw3.l0.w(bVar.f101845h);
            SnsMethodCalculate.markEndTimeMs("getAdInfoXml", "com.tencent.mm.plugin.sns.ad.SnsAdService");
            ((rq3.t) ((cw3.c0) bv4.n0.c(cw3.c0.class))).getClass();
            SnsMethodCalculate.markStartTimeMs("openAdCanvasById", "com.tencent.mm.plugin.sns.ad.SnsAdService");
            StringBuilder sb6 = new StringBuilder("openAdCanvasById, canvasId=");
            long j16 = bVar.f101844g;
            sb6.append(j16);
            sb6.append(", source=30, adInfoXml=");
            sb6.append(strW);
            sb6.append(", extra=");
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdService", sb6.toString(), null);
            pw3.l0.d0(j16, strW, "", 30);
            SnsMethodCalculate.markEndTimeMs("openAdCanvasById", "com.tencent.mm.plugin.sns.ad.SnsAdService");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedSnsAdUIC$refreshAdDetail$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
