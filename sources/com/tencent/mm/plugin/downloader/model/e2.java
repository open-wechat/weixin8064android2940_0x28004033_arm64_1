package com.tencent.mm.plugin.downloader.model;

import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes9.dex */
public class e2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PBool f91663d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.downloader_app.model.a f91664e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ hx.z1 f91665f;

    public e2(PBool pBool, com.tencent.mm.plugin.downloader_app.model.a aVar, hx.z1 z1Var) {
        this.f91663d = pBool;
        this.f91664e = aVar;
        this.f91665f = z1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f91663d.value = true;
        com.tencent.mm.plugin.downloader_app.model.a aVar = this.f91664e;
        j1.d(aVar, this.f91665f, true, false);
        ns1.b.c(11, new ns1.c(aVar.f91874d, aVar.f91881k, -1L, "", null, 1));
    }
}
