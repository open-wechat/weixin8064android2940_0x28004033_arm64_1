package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.notice.NoticeCouponMiniInfoView;
import wq4.rv1;
import wq4.ym2;

/* loaded from: classes3.dex */
public final class i00 implements ul0 {

    /* renamed from: d */
    public final Context f106927d;

    /* renamed from: e */
    public final tb2.e f106928e;

    /* renamed from: f */
    public final aj0.c f106929f;

    /* renamed from: g */
    public final di5.l f106930g;

    /* renamed from: h */
    public final qd2.t f106931h;

    /* renamed from: i */
    public final String f106932i;

    /* renamed from: m */
    public final ViewGroup f106933m;

    /* renamed from: n */
    public final NoticeCouponMiniInfoView f106934n;

    /* renamed from: o */
    public final TextView f106935o;

    /* renamed from: p */
    public final long f106936p;

    /* renamed from: q */
    public kotlinx.coroutines.q2 f106937q;

    /* renamed from: r */
    public rv1 f106938r;

    /* renamed from: s */
    public final uz f106939s;

    /* renamed from: t */
    public boolean f106940t;

    /* renamed from: u */
    public di5.p f106941u;

    /* renamed from: v */
    public Integer f106942v;

    public i00(Context context, tb2.e buContext, aj0.c statusMonitor, di5.l lVar, qd2.t tVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f106927d = context;
        this.f106928e = buContext;
        this.f106929f = statusMonitor;
        this.f106930g = lVar;
        this.f106931h = tVar;
        this.f106932i = "FinderLiveNoticeBubble";
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.aw2, (ViewGroup) null);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.f106933m = viewGroup;
        View viewFindViewById = viewGroup.findViewById(R.id.jkq);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f106934n = (NoticeCouponMiniInfoView) viewFindViewById;
        View viewFindViewById2 = viewGroup.findViewById(R.id.fdr);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f106935o = (TextView) viewFindViewById2;
        this.f106936p = 5000L;
        this.f106939s = new uz(this);
        this.f106940t = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(com.tencent.mm.plugin.finder.live.plugin.i00 r36, com.tencent.mm.plugin.finder.view.notice.NoticeStatusView r37) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.i00.a(com.tencent.mm.plugin.finder.live.plugin.i00, com.tencent.mm.plugin.finder.view.notice.NoticeStatusView):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public qd2.t A() {
        return this.f106931h;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void B(Bundle bundle, Object obj, long j16) {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void U() {
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(qd2.y r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 566
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.i00.b(qd2.y):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int b0() {
        return R.id.eqy;
    }

    public final void c() {
        ym2 ym2VarA;
        rv1 rv1Var = this.f106938r;
        TextView textView = this.f106935o;
        oh5.f0 f0Var = null;
        if (rv1Var != null && (ym2VarA = md2.o.a(rv1Var)) != null) {
            ym2 ym2Var = com.tencent.mm.plugin.finder.assist.s7.a(ym2VarA) ? ym2VarA : null;
            if (ym2Var != null) {
                NoticeCouponMiniInfoView noticeCouponMiniInfoView = this.f106934n;
                rv1 rv1Var2 = this.f106938r;
                NoticeCouponMiniInfoView.a(noticeCouponMiniInfoView, rv1Var2 != null ? md2.o.c(rv1Var2) : true, ym2Var, false, false, true, 12, null);
                textView.setVisibility(8);
                f0Var = oh5.f0.f319900a;
            }
        }
        if (f0Var == null) {
            this.f106934n.setVisibility(8);
            textView.setVisibility(0);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void c0(Object data) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.y) {
            b((qd2.y) data);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void g0() {
        rg0.j1.d().s(6276, this.f106939s);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public View getView() {
        return this.f106933m;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void j(Object data) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.y) {
            qd2.y yVar = (qd2.y) data;
            b(yVar);
            View viewFindViewById = this.f106933m.findViewById(R.id.fek);
            kotlin.jvm.internal.o.d(viewFindViewById);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(viewFindViewById, "live_reserve_room");
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(viewFindViewById, 8, 25653);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(viewFindViewById, 32, 25652);
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            yc2.m1 m1Var = yc2.m1.f434097d;
            oh5.l lVar = new oh5.l("comment_scene", "temp_30");
            rv1 rv1Var = yVar.f335646v;
            ((kq1.a) vVar).Xd(viewFindViewById, ph5.c1.l(ph5.c1.j(lVar, new oh5.l("live_notice_id", rv1Var.getString(4))), md2.k4.f304092a.V(this.f106928e)));
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(viewFindViewById, new c00(rv1Var));
            s65.a1.h(viewFindViewById, new d00(this, rv1Var));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int m0() {
        return R.id.hhj;
    }
}
