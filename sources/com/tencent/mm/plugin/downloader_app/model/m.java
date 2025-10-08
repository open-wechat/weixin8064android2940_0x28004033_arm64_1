package com.tencent.mm.plugin.downloader_app.model;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class m implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ os1.a f91930d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ts1.b f91931e;

    public m(os1.a aVar, ts1.b bVar) {
        this.f91930d = aVar;
        this.f91931e = bVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        os1.a aVar = this.f91930d;
        aVar.field_status = 4;
        com.tencent.mm.plugin.downloader.model.m0.k(aVar);
        x.a(aVar.field_downloadId);
        ts1.a aVar2 = ts1.a.FAIL;
        ts1.b bVar = this.f91931e;
        if (bVar != null) {
            bVar.a(aVar2, aVar.field_downloadId);
        }
        if (bVar != null) {
            bVar.a(aVar2, aVar.field_downloadId);
        }
    }
}
