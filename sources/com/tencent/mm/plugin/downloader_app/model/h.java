package com.tencent.mm.plugin.downloader_app.model;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class h implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f91911d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ts1.b f91912e;

    public h(a aVar, ts1.b bVar) {
        this.f91911d = aVar;
        this.f91912e = bVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        a aVar = this.f91911d;
        os1.a aVarD = com.tencent.mm.plugin.downloader.model.m0.d(aVar.f91874d);
        if (aVarD != null) {
            aVarD.field_status = 4;
            com.tencent.mm.plugin.downloader.model.m0.k(aVarD);
        } else {
            aVarD = new os1.a();
            aVarD.field_downloadId = System.currentTimeMillis();
            aVarD.field_appId = aVar.f91874d;
            aVarD.field_downloadUrl = aVar.f91871a;
            aVarD.field_status = 4;
            com.tencent.mm.plugin.downloader.model.m0.a(aVarD);
        }
        x.a(aVarD.field_downloadId);
        ts1.b bVar = this.f91912e;
        if (bVar != null) {
            bVar.a(ts1.a.FAIL, aVarD.field_downloadId);
        }
    }
}
