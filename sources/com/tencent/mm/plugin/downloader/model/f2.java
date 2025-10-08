package com.tencent.mm.plugin.downloader.model;

import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes9.dex */
public class f2 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PBool f91672d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.downloader_app.model.a f91673e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ hx.z1 f91674f;

    public f2(PBool pBool, com.tencent.mm.plugin.downloader_app.model.a aVar, hx.z1 z1Var) {
        this.f91672d = pBool;
        this.f91673e = aVar;
        this.f91674f = z1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f91672d.value = true;
        com.tencent.mm.plugin.downloader_app.model.a aVar = this.f91673e;
        j1.d(aVar, this.f91674f, true, false);
        ns1.b.c(11, new ns1.c(aVar.f91874d, aVar.f91881k, -1L, "", null, 1));
    }
}
