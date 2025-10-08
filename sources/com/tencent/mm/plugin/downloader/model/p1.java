package com.tencent.mm.plugin.downloader.model;

import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes9.dex */
public class p1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PBool f91748d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ os1.a f91749e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f91750f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ hx.z1 f91751g;

    public p1(PBool pBool, os1.a aVar, boolean z16, hx.z1 z1Var) {
        this.f91748d = pBool;
        this.f91749e = aVar;
        this.f91750f = z16;
        this.f91751g = z1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f91748d.value = true;
        os1.a aVar = this.f91749e;
        j1.g(aVar, true, this.f91750f, false, this.f91751g);
        ns1.b.c(11, new ns1.c(aVar.field_appId, aVar.field_scene, aVar.field_downloadId, "", null, 1));
    }
}
