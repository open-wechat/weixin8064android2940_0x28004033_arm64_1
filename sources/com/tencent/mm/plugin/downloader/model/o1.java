package com.tencent.mm.plugin.downloader.model;

import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes9.dex */
public class o1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PBool f91732d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ os1.a f91733e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f91734f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ hx.z1 f91735g;

    public o1(PBool pBool, os1.a aVar, boolean z16, hx.z1 z1Var) {
        this.f91732d = pBool;
        this.f91733e = aVar;
        this.f91734f = z16;
        this.f91735g = z1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f91732d.value = true;
        os1.a aVar = this.f91733e;
        j1.g(aVar, true, this.f91734f, false, this.f91735g);
        ns1.b.c(11, new ns1.c(aVar.field_appId, aVar.field_scene, aVar.field_downloadId, "", null, 1));
    }
}
