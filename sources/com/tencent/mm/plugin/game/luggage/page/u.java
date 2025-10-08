package com.tencent.mm.plugin.game.luggage.page;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.luggage.DownloadProgressImageView;
import com.tencent.mm.plugin.webview.luggage.RedDotView;
import com.tencent.mm.plugin.webview.luggage.g2;
import com.tencent.mm.plugin.webview.luggage.h2;
import com.tencent.mm.plugin.webview.luggage.y1;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import hx.x1;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class u extends y1 {
    public final x0 E;
    public kv2.c F;
    public jv2.b G;
    public kv2.f H;
    public View I;

    /* renamed from: J */
    public DownloadProgressImageView f131524J;
    public RedDotView K;
    public ts1.u L;
    public View M;
    public View N;
    public TextView P;
    public String Q;
    public String R;
    public int S;
    public String T;
    public String U;

    public u(x0 x0Var) {
        super(x0Var);
        this.E = x0Var;
        if (!(x0Var.f443453n.getInt("share_report_from_scene", -1) >= 0)) {
            setBackBtn(R.raw.actionbar_icon_light_back);
        }
        View viewInflate = ad.b(getContext()).inflate(R.layout.bgv, (ViewGroup) this.f172663g, false);
        this.M = viewInflate;
        this.N = viewInflate.findViewById(R.id.piw);
        this.P = (TextView) this.M.findViewById(R.id.kbq);
    }

    public kv2.c getH5GameMenuHelp() {
        if (this.F == null) {
            this.F = new kv2.c(this.E.f443453n.getString("game_hv_menu_appid"));
        }
        return this.F;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.y1
    public void c() {
        x0 x0Var = this.E;
        if (!pv2.j.b(x0Var)) {
            x0Var.p(!(x0Var instanceof a));
            return;
        }
        if (pv2.j.f331130d == 0) {
            return;
        }
        ((x1) bv4.n0.c(x1.class)).getClass();
        Context context = this.f172662f;
        String appId = pv2.j.f331128b;
        String str = pv2.j.f331129c;
        m mVar = new m(this);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(appId, "appId");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        js1.l lVar2 = new js1.l();
        lVar2.f283861d = appId;
        lVar.f66574a = lVar2;
        lVar.f66575b = new js1.m();
        lVar.f66576c = "/cgi-bin/mmgame-bin/getcloudgamedownloadinfo";
        lVar.f66577d = 4786;
        com.tencent.mm.ipcinvoker.wx_extension.h0.a(lVar.a(), new rs1.q(mVar, context, str, appId, 1));
    }

    @Override // com.tencent.mm.plugin.webview.luggage.y1
    public void d() {
        ts1.s sVar = (ts1.s) bv4.n0.c(ts1.s.class);
        ts1.u uVar = this.L;
        ((ss1.q) sVar).getClass();
        LinkedList linkedList = com.tencent.mm.plugin.downloader_app.model.k0.f91919v;
        com.tencent.mm.plugin.downloader_app.model.i0.f91916a.getClass();
        com.tencent.mm.plugin.downloader_app.model.k0.f91919v.remove(uVar);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.y1
    public void e(boolean z16) {
        ImageView imageView = this.f172669p;
        ImageView imageView2 = this.f172666m;
        TextView textView = this.f172667n;
        if (z16) {
            textView.setTextColor(-1);
            imageView2.postDelayed(new h2(this), 100L);
            if (!this.f172675v) {
                imageView.setImageResource(R.raw.actionbar_icon_light_more);
            }
        } else {
            textView.setTextColor(-16777216);
            imageView2.postDelayed(new g2(this), 100L);
            if (!this.f172675v) {
                imageView.setImageResource(R.raw.actionbar_icon_dark_more);
            }
        }
        DownloadProgressImageView downloadProgressImageView = this.f131524J;
        if (downloadProgressImageView != null) {
            downloadProgressImageView.setDarkMode(z16);
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.y1
    public com.tencent.mm.plugin.webview.luggage.menu.y getMenuHelp() {
        if (this.f172671r == null) {
            this.f172671r = new jv2.a();
        }
        return this.f172671r;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.y1
    public void i() {
        x3.i(new n(this), getContext() instanceof MMActivity ? ((MMActivity) getContext()).hideVKBHavingResult() : false ? 100L : 0L);
    }

    public synchronized void k() {
        if (this.I != null) {
            return;
        }
        View viewInflate = ad.b(getContext()).inflate(R.layout.bdo, (ViewGroup) this.f172668o, false);
        this.I = viewInflate;
        this.f131524J = (DownloadProgressImageView) viewInflate.findViewById(R.id.d3w);
        this.K = (RedDotView) this.I.findViewById(R.id.d3y);
        this.f172668o.addView(this.I, 0);
        l();
        this.L = new p(this);
        ts1.s sVar = (ts1.s) bv4.n0.c(ts1.s.class);
        ts1.u uVar = this.L;
        ((ss1.q) sVar).getClass();
        LinkedList linkedList = com.tencent.mm.plugin.downloader_app.model.k0.f91919v;
        com.tencent.mm.plugin.downloader_app.model.i0.f91916a.getClass();
        com.tencent.mm.plugin.downloader_app.model.k0.f91919v.add(uVar);
    }

    public void l() {
        if (this.K == null) {
            return;
        }
        if (((ss1.q) ((ts1.s) bv4.n0.c(ts1.s.class))).ma()) {
            this.K.setVisibility(0);
        } else {
            this.K.setVisibility(8);
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.y1, android.view.View
    public void setAlpha(float f16) throws Resources.NotFoundException {
        super.setAlpha(f16);
        if (f16 == 0.0f) {
            f16 = 1.0f;
        }
        if (f16 < 0.0f || f16 > 1.0f) {
            return;
        }
        int i16 = (int) (f16 * 255.0f);
        DownloadProgressImageView downloadProgressImageView = this.f131524J;
        if (downloadProgressImageView != null) {
            downloadProgressImageView.setImageAlpha(i16);
        }
    }
}
