package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class o implements ul0 {

    /* renamed from: n */
    public static final j f107658n = new j(null);

    /* renamed from: d */
    public final Context f107659d;

    /* renamed from: e */
    public final tb2.e f107660e;

    /* renamed from: f */
    public final aj0.c f107661f;

    /* renamed from: g */
    public final di5.l f107662g;

    /* renamed from: h */
    public final qd2.t f107663h;

    /* renamed from: i */
    public final String f107664i;

    /* renamed from: m */
    public final ViewGroup f107665m;

    public o(Context context, tb2.e buContext, aj0.c statusMonitor, di5.l lVar, qd2.t tVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107659d = context;
        this.f107660e = buContext;
        this.f107661f = statusMonitor;
        this.f107662g = lVar;
        this.f107663h = tVar;
        this.f107664i = "FinderLiveAdBubble";
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.al3, (ViewGroup) null);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.f107665m = (ViewGroup) viewInflate;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public qd2.t A() {
        return this.f107663h;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void B(Bundle bundle, Object obj, long j16) {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void U() {
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(qd2.h0 r21) {
        /*
            Method dump skipped, instructions count: 499
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.o.a(qd2.h0):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int b0() {
        return R.id.eqy;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void c0(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.h0) {
            a((qd2.h0) data);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void g0() {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public View getView() {
        ViewGroup viewGroup = this.f107665m;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void j(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.h0) {
            qd2.h0 h0Var = (qd2.h0) data;
            a(h0Var);
            w62.c.c(w62.c.f389175a, this.f107660e, 1, 4, ah0.v.t(h0Var.f335587w), h0Var.F, null, 0, 0, null, 0, 992, null);
            ViewGroup viewGroup = this.f107665m;
            if (viewGroup != null) {
                s65.a1.h(viewGroup, new k(data));
            } else {
                kotlin.jvm.internal.o.o("root");
                throw null;
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int m0() {
        return R.id.eiq;
    }
}
