package com.tencent.mm.plugin.downloader_app.model;

import android.content.Context;

/* loaded from: classes9.dex */
public class l implements ts1.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f91928a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ts1.b f91929b;

    public l(Context context, ts1.b bVar) {
        this.f91928a = context;
        this.f91929b = bVar;
    }

    @Override // ts1.b
    public void a(ts1.a aVar, long j16) {
        o.a(this.f91928a);
        ts1.b bVar = this.f91929b;
        if (bVar != null) {
            bVar.a(aVar, j16);
        }
    }
}
