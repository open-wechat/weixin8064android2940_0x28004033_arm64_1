package com.tencent.mm.plugin.downloader.model;

import android.content.Context;

/* loaded from: classes.dex */
public class m2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f91722d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.downloader_app.model.a f91723e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ hx.n1 f91724f;

    public m2(Context context, com.tencent.mm.plugin.downloader_app.model.a aVar, hx.n1 n1Var) {
        this.f91722d = context;
        this.f91723e = aVar;
        this.f91724f = n1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        j1.c(this.f91722d, this.f91723e, false, new l2(this));
    }
}
