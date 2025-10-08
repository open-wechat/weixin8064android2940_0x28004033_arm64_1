package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class aa implements ul0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f105947d;

    /* renamed from: e, reason: collision with root package name */
    public final tb2.e f105948e;

    /* renamed from: f, reason: collision with root package name */
    public final qd2.t f105949f;

    /* renamed from: g, reason: collision with root package name */
    public final String f105950g;

    /* renamed from: h, reason: collision with root package name */
    public final ViewGroup f105951h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f105952i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f105953m;

    /* renamed from: n, reason: collision with root package name */
    public final TextView f105954n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f105955o;

    /* renamed from: p, reason: collision with root package name */
    public kotlinx.coroutines.q2 f105956p;

    public aa(Context context, tb2.e buContext, aj0.c statusMonitor, di5.l lVar, qd2.t tVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f105947d = context;
        this.f105948e = buContext;
        this.f105949f = tVar;
        this.f105950g = "FinderLiveAnchorRandomMicBubble";
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.dmh, (ViewGroup) null);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.f105951h = viewGroup;
        TextView textView = (TextView) viewGroup.findViewById(R.id.odb);
        kotlin.jvm.internal.o.d(textView);
        com.tencent.mm.ui.sj.a(textView);
        this.f105952i = textView;
        this.f105953m = (TextView) viewGroup.findViewById(R.id.cus);
        TextView textView2 = (TextView) viewGroup.findViewById(R.id.qz9);
        kotlin.jvm.internal.o.d(textView2);
        com.tencent.mm.ui.sj.a(textView2);
        this.f105954n = textView2;
        this.f105955o = oh5.h.a(new w9(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public qd2.t A() {
        return this.f105949f;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void B(Bundle bundle, Object obj, long j16) {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void U() {
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(qd2.e0 r12) throws org.json.JSONException {
        /*
            r11 = this;
            wq4.dp1 r0 = r12.f335575v
            r1 = 2
            java.lang.String r0 = r0.getString(r1)
            android.widget.TextView r1 = r11.f105952i
            r1.setText(r0)
            wq4.dp1 r12 = r12.f335575v
            r0 = 3
            java.lang.String r1 = r12.getString(r0)
            r2 = 1
            android.widget.TextView r3 = r11.f105953m
            r4 = 0
            if (r1 == 0) goto L36
            int r5 = r1.length()
            r6 = 0
            if (r5 <= 0) goto L22
            r5 = r2
            goto L23
        L22:
            r5 = r6
        L23:
            if (r5 == 0) goto L26
            goto L27
        L26:
            r1 = r4
        L27:
            if (r1 == 0) goto L36
            java.lang.String r12 = r12.getString(r0)
            r3.setText(r12)
            r3.setVisibility(r6)
            oh5.f0 r12 = oh5.f0.f319900a
            goto L37
        L36:
            r12 = r4
        L37:
            if (r12 != 0) goto L3e
            r12 = 8
            r3.setVisibility(r12)
        L3e:
            yc2.m2 r12 = yc2.m2.M
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "report21054 op: "
            r0.<init>(r1)
            r1 = 40
            r0.append(r1)
            r1 = 32
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "FinderLiveMicReportUtil"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r4)
            java.lang.Class<yc2.h0> r0 = yc2.h0.class
            bv4.m r0 = bv4.n0.c(r0)
            yc2.h0 r0 = (yc2.h0) r0
            java.lang.String r1 = ""
            r3 = -1
            r0.rd(r12, r1, r3, r3)
            com.tencent.mm.plugin.finder.live.plugin.x9 r12 = new com.tencent.mm.plugin.finder.live.plugin.x9
            r12.<init>(r11)
            android.widget.TextView r0 = r11.f105954n
            r0.setOnClickListener(r12)
            kotlinx.coroutines.q2 r12 = r11.f105956p
            if (r12 == 0) goto L79
            kotlinx.coroutines.o2.a(r12, r4, r2, r4)
        L79:
            tb2.e r12 = r11.f105948e
            n82.b r5 = r12.f363005i
            kotlinx.coroutines.o0 r12 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r6 = kotlinx.coroutines.internal.b0.f293133a
            r7 = 0
            com.tencent.mm.plugin.finder.live.plugin.y9 r8 = new com.tencent.mm.plugin.finder.live.plugin.y9
            r8.<init>(r11, r4)
            r9 = 2
            r10 = 0
            kotlinx.coroutines.q2 r12 = kotlinx.coroutines.l.d(r5, r6, r7, r8, r9, r10)
            r11.f105956p = r12
            oh5.g r12 = r11.f105955o
            oh5.n r12 = (oh5.n) r12
            java.lang.Object r12 = r12.getValue()
            android.view.View r12 = (android.view.View) r12
            com.tencent.mm.plugin.finder.live.plugin.z9 r0 = new com.tencent.mm.plugin.finder.live.plugin.z9
            r0.<init>(r11)
            r12.setOnClickListener(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.aa.a(qd2.e0):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int b0() {
        return R.id.eqy;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void c0(Object data) throws JSONException {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.e0) {
            a((qd2.e0) data);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void g0() {
        kotlinx.coroutines.q2 q2Var = this.f105956p;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public View getView() {
        return this.f105951h;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void j(Object data) throws JSONException {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.e0) {
            a((qd2.e0) data);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int m0() {
        return R.id.hhj;
    }
}
