package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import com.tencent.mm.autogen.events.WalletRealNameResultNotifyEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import wq4.aj1;

/* loaded from: classes3.dex */
public final class o5 extends i {

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f107681p;

    /* renamed from: q, reason: collision with root package name */
    public final String f107682q;

    /* renamed from: r, reason: collision with root package name */
    public final int f107683r;

    /* renamed from: s, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.live.widget.vd f107684s;

    /* renamed from: t, reason: collision with root package name */
    public final IListener f107685t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107681p = statusMonitor;
        this.f107682q = "Finder.LiveAnchorExceptionPlugin";
        this.f107683r = 10000;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f107685t = new IListener<WalletRealNameResultNotifyEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.live.plugin.FinderLiveAnchorExceptionPlugin$realnameNotifyListener$1
            {
                this.__eventId = 323604482;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WalletRealNameResultNotifyEvent event = (WalletRealNameResultNotifyEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dead();
                int i16 = event.f52314g.f214693a;
                o5 o5Var = this.f105883d;
                com.tencent.mm.plugin.finder.live.widget.vd vdVar = o5Var.f107684s;
                if (vdVar != null) {
                    ah0.v.V(new com.tencent.mm.plugin.finder.live.widget.nd(vdVar));
                }
                aj0.c cVar = o5Var.f107681p;
                ViewGroup viewGroup = o5Var.f106919f;
                if (i16 != -1) {
                    yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
                    yc2.w2 w2Var = yc2.w2.f434664h;
                    Context context = viewGroup.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    h0Var.qc(w2Var, np2.c.e(context));
                    aj0.c.e(cVar, aj0.b.f3766i, null, 2, null);
                    return false;
                }
                aj0.b bVar = aj0.b.D1;
                Bundle bundle = new Bundle();
                bundle.putBoolean("PARAM_FINDER_LIVE_POST_AFTER_FACE_VERIFY", true);
                cVar.statusChange(bVar, bundle);
                yc2.h0 h0Var2 = (yc2.h0) bv4.n0.c(yc2.h0.class);
                yc2.w2 w2Var2 = yc2.w2.f434663g;
                Context context2 = viewGroup.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                h0Var2.qc(w2Var2, np2.c.e(context2));
                return false;
            }
        };
    }

    @Override // aj0.a
    public void A0(int i16, int i17, Intent intent) {
        String stringExtra;
        if (i16 == this.f107683r) {
            com.tencent.mm.plugin.finder.live.widget.vd vdVar = this.f107684s;
            if (vdVar != null) {
                ah0.v.V(new com.tencent.mm.plugin.finder.live.widget.nd(vdVar));
            }
            Bundle bundleExtra = intent != null ? intent.getBundleExtra("result_data") : null;
            if (intent == null || (stringExtra = intent.getStringExtra("srcUsername")) == null) {
                stringExtra = "";
            }
            aj0.c cVar = this.f107681p;
            if (i17 == -1 && bundleExtra != null) {
                String string = bundleExtra.getString("go_next", "");
                String string2 = bundleExtra.getString("result_json");
                if (!com.tencent.mm.sdk.platformtools.x8.K0(string2)) {
                    int i18 = new lf0.g(string2).getInt("code");
                    if (kotlin.jvm.internal.o.b(string, "roomlive_verify") && i18 == 0) {
                        aj0.b bVar = aj0.b.D1;
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("PARAM_FINDER_LIVE_POST_AFTER_FACE_VERIFY", true);
                        cVar.statusChange(bVar, bundle);
                        ((yc2.h0) bv4.n0.c(yc2.h0.class)).qc(yc2.w2.f434663g, stringExtra);
                        return;
                    }
                }
            }
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).qc(yc2.w2.f434664h, stringExtra);
            aj0.c.e(cVar, aj0.b.f3766i, null, 2, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void s1(String str) {
        if (this.f107684s == null) {
            com.tencent.mm.plugin.finder.live.widget.vd vdVar = new com.tencent.mm.plugin.finder.live.widget.vd(this.f3734d, str, ((zd2.v0) S0().a(zd2.v0.class)).h4(), this);
            this.f107684s = vdVar;
            vdVar.f113417f = new k5(this);
        }
    }

    public final void t1(String anchorUserName, aj1 aj1Var, int i16) {
        kotlin.jvm.internal.o.g(anchorUserName, "anchorUserName");
        com.tencent.mm.sdk.platformtools.m2.j(this.f107682q, "showAnchorForceQuit anchorUserName:".concat(anchorUserName), null);
        s1(anchorUserName);
        com.tencent.mm.plugin.finder.live.widget.vd vdVar = this.f107684s;
        if (vdVar != null) {
            vdVar.c(3, aj1Var, i16, new l5(this));
        }
    }

    public final void u1(String anchorUserName, aj1 aj1Var, int i16) {
        kotlin.jvm.internal.o.g(anchorUserName, "anchorUserName");
        com.tencent.mm.sdk.platformtools.m2.j(this.f107682q, "showCreateLiveDynamicErrPage anchorUserName:".concat(anchorUserName), null);
        s1(anchorUserName);
        com.tencent.mm.plugin.finder.live.widget.vd vdVar = this.f107684s;
        if (vdVar != null) {
            vdVar.c(7, aj1Var, i16, new m5(this));
        }
    }

    public final void v1(String str, String str2, aj1 aj1Var) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f107682q, "showFaceVerify:" + str, null);
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).qc(yc2.w2.f434661e, str2);
        s1("");
        com.tencent.mm.plugin.finder.live.widget.vd vdVar = this.f107684s;
        if (vdVar != null) {
            com.tencent.mm.plugin.finder.live.widget.vd.d(vdVar, 2, aj1Var, 0, new n5(this, str2), 4, null);
        }
    }
}
