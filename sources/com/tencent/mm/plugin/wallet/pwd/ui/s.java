package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes4.dex */
public class s implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f169052d;

    public s(t tVar) {
        this.f169052d = tVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        com.tencent.mm.wallet_core.model.p1.c().getClass();
        this.f169052d.f169056d.doSceneProgress(new com.tencent.mm.wallet_core.model.r0(com.tencent.mm.wallet_core.model.p1.b()));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13731, 10);
    }
}
