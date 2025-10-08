package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.content.Intent;
import android.widget.TextView;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes.dex */
public final class iq implements com.tencent.mm.pluginsdk.ui.span.u {

    /* renamed from: a */
    public final /* synthetic */ int f126684a;

    /* renamed from: b */
    public final /* synthetic */ String f126685b;

    /* renamed from: c */
    public final /* synthetic */ TextView f126686c;

    /* renamed from: d */
    public final /* synthetic */ String f126687d;

    /* renamed from: e */
    public final /* synthetic */ FinderJumpInfo f126688e;

    public iq(int i16, String str, TextView textView, String str2, FinderJumpInfo finderJumpInfo) {
        this.f126684a = i16;
        this.f126685b = str;
        this.f126686c = textView;
        this.f126687d = str2;
        this.f126688e = finderJumpInfo;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.u
    public final void a(String str) {
        String str2 = this.f126685b;
        TextView textView = this.f126686c;
        int i16 = this.f126684a;
        if (i16 == 0) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str2);
            oq4.l.j(textView.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
            return;
        }
        if (i16 == 1) {
            j11.w0 w0Var = new j11.w0();
            w0Var.f275952b = this.f126687d;
            w0Var.f275960f = str2;
            w0Var.f275967k = 1205;
            ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(textView.getContext(), w0Var);
            return;
        }
        if (i16 != 2) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderLiveIncomeListUIC", "invalid actionType:" + i16, null);
            return;
        }
        FinderJumpInfo finderJumpInfo = this.f126688e;
        if (finderJumpInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderLiveIncomeListUIC", "invalid jumpInfo is null", null);
            return;
        }
        y42.t2 t2Var = y42.t2.f429717a;
        Context context = textView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        y42.t2.g(t2Var, context, new y42.l0(finderJumpInfo), 0, null, 8, null);
    }
}
