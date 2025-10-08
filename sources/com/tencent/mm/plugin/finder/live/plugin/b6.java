package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import wq4.db1;

/* loaded from: classes3.dex */
public final class b6 implements ul0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f106055d;

    /* renamed from: e, reason: collision with root package name */
    public final tb2.e f106056e;

    /* renamed from: f, reason: collision with root package name */
    public final aj0.c f106057f;

    /* renamed from: g, reason: collision with root package name */
    public final i f106058g;

    /* renamed from: h, reason: collision with root package name */
    public final qd2.t f106059h;

    /* renamed from: i, reason: collision with root package name */
    public final String f106060i;

    /* renamed from: m, reason: collision with root package name */
    public final ViewGroup f106061m;

    /* renamed from: n, reason: collision with root package name */
    public kotlinx.coroutines.q2 f106062n;

    /* renamed from: o, reason: collision with root package name */
    public final TextView f106063o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f106064p;

    public b6(Context context, tb2.e buContext, aj0.c statusMonitor, i basePlugin, di5.l lVar, qd2.t tVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f106055d = context;
        this.f106056e = buContext;
        this.f106057f = statusMonitor;
        this.f106058g = basePlugin;
        this.f106059h = tVar;
        this.f106060i = "FinderLiveAnchorInviteMicBubble";
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.dkj, (ViewGroup) null);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.f106061m = viewGroup;
        TextView textView = (TextView) viewGroup.findViewById(R.id.odb);
        kotlin.jvm.internal.o.d(textView);
        com.tencent.mm.ui.sj.a(textView);
        TextView textView2 = (TextView) viewGroup.findViewById(R.id.f39076bp);
        kotlin.jvm.internal.o.d(textView2);
        com.tencent.mm.ui.sj.a(textView2);
        this.f106063o = textView2;
        this.f106064p = oh5.h.a(new x5(this));
        WeImageView weImageView = (WeImageView) viewGroup.findViewById(R.id.o6s);
        if (((zd2.x0) buContext.a(zd2.x0.class)).S3()) {
            weImageView.setImageResource(R.raw.finder_icons_filled_link_mic);
        } else {
            weImageView.setImageResource(R.raw.icons_filled_call);
        }
        TextView textView3 = (TextView) viewGroup.findViewById(R.id.odb);
        if (textView3 != null) {
            textView3.setText(((zd2.x0) buContext.a(zd2.x0.class)).S3() ? context.getResources().getString(R.string.f_3) : context.getResources().getString(R.string.lyw));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public qd2.t A() {
        return this.f106059h;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void B(Bundle bundle, Object obj, long j16) {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void U() {
    }

    public final void a() {
        kotlinx.coroutines.q2 q2Var = this.f106062n;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        ((zd2.e5) this.f106056e.a(zd2.e5.class)).f443750f.postValue(null);
    }

    public final void b(db1 db1Var) {
        String str = this.f106060i;
        com.tencent.mm.sdk.platformtools.m2.j(str, "SHEET_MORE_ACTION_AUDIO_LINK", null);
        i iVar = this.f106058g;
        if (((zd2.d4) iVar.P0(zd2.d4.class)).f443714w.size() >= 8) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "skip apply mic, disable mic", null);
            Context context = this.f106055d;
            tw4.u7.makeText(context, context.getResources().getString(R.string.m38), 0).show();
            return;
        }
        qa2.j jVar = qa2.j.f334069a;
        String str2 = this.f106060i;
        Context context2 = this.f106061m.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        if (jVar.d(str2, context2, this.f106057f, this.f106058g, db1Var.getInteger(1), iVar.Y0(), 1, null)) {
            Bundle bundle = new Bundle();
            bundle.putInt("PARAM_FINDER_LIVE_LINK_MIC_TYPE", 1);
            bundle.putInt("PARAM_FINDER_LIVE_LINK_MIC_POSITION", db1Var.getInteger(1));
            bundle.putBoolean("PARAM_FINDER_LIVE_LINK_MIC_CAN_AUTO_LINK", true);
            bundle.putInt("PARAM_FINDER_LIVE_LINK_MIC_SOURCE", 4);
            this.f106057f.statusChange(aj0.b.f3806r3, bundle);
        }
        a();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int b0() {
        return R.id.eqy;
    }

    public final void c(qd2.w wVar) {
        this.f106063o.setOnClickListener(new y5(this, wVar));
        ((View) ((oh5.n) this.f106064p).getValue()).setOnClickListener(new z5(this));
        db1 db1Var = wVar.f335644v;
        kotlinx.coroutines.q2 q2Var = this.f106062n;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        long j16 = (db1Var != null ? db1Var.getLong(2) : 0L) - (nt0.kc.c() / 1000);
        StringBuilder sb6 = new StringBuilder("checkDismissJob. inviteInfo:");
        sb6.append(db1Var != null ? Integer.valueOf(db1Var.getInteger(0)) : null);
        sb6.append(", invite_seat_id:");
        sb6.append(db1Var != null ? Integer.valueOf(db1Var.getInteger(1)) : null);
        sb6.append(", confirm_expired_time:");
        sb6.append(db1Var != null ? Long.valueOf(db1Var.getLong(2)) : null);
        sb6.append(" showTime: ");
        sb6.append(j16);
        com.tencent.mm.sdk.platformtools.m2.j(this.f106060i, sb6.toString(), null);
        this.f106062n = ld2.u.e(this.f106058g, null, null, new w5(j16 > 0 ? (int) j16 : 15, this, null), 3, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void c0(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.w) {
            c((qd2.w) data);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void g0() {
        kotlinx.coroutines.q2 q2Var = this.f106062n;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public View getView() {
        return this.f106061m;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void j(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.w) {
            c((qd2.w) data);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int m0() {
        return R.id.hhj;
    }
}
