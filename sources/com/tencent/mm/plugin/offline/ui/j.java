package com.tencent.mm.plugin.offline.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class j implements com.tencent.mm.pluginsdk.ui.span.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f143838a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ rf4.p0 f143839b;

    public j(OfflineAlertView offlineAlertView, View.OnClickListener onClickListener, rf4.p0 p0Var) {
        this.f143838a = onClickListener;
        this.f143839b = p0Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x
    public Object a(xp4.l3 l3Var) {
        return null;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x
    public Object b(xp4.l3 l3Var) {
        if (l3Var != null && l3Var.e().trim().startsWith("weixin://wcpay/fqf/opentinyapp")) {
            this.f143838a.onClick(null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18930, Integer.valueOf(this.f143839b.f345089a), 3);
        }
        return null;
    }
}
