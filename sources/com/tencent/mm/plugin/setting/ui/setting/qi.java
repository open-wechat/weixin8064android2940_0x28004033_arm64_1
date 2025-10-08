package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;

/* loaded from: classes9.dex */
public class qi implements pp4.g0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ri f151937a;

    public qi(ri riVar) {
        this.f151937a = riVar;
    }

    @Override // pp4.g0
    public void a(int i16, int i17, Intent intent) {
        boolean zR = ho.b.r();
        ri riVar = this.f151937a;
        if (!zR) {
            riVar.f151981a.initView();
            return;
        }
        ho.l.n(true);
        riVar.f151981a.initView();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(500L, 0L, 1L, false);
        nt0.k8.b(true, false);
    }
}
