package com.tencent.mm.plugin.downloader_app.model;

import android.content.Context;

/* loaded from: classes9.dex */
public class i implements ts1.b {

    /* renamed from: a */
    public final /* synthetic */ Context f91914a;

    /* renamed from: b */
    public final /* synthetic */ ts1.b f91915b;

    public i(Context context, ts1.b bVar) {
        this.f91914a = context;
        this.f91915b = bVar;
    }

    @Override // ts1.b
    public void a(ts1.a aVar, long j16) {
        if (aVar == ts1.a.OK) {
            o.a(this.f91914a);
        }
        ts1.b bVar = this.f91915b;
        if (bVar != null) {
            bVar.a(aVar, j16);
        }
    }
}
