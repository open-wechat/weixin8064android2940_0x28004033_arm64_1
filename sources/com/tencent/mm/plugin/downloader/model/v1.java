package com.tencent.mm.plugin.downloader.model;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class v1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ os1.a f91822d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f91823e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ hx.z1 f91824f;

    public v1(os1.a aVar, boolean z16, hx.z1 z1Var) {
        this.f91822d = aVar;
        this.f91823e = z16;
        this.f91824f = z1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGameDownloadManager", "resume, new style, not wifi, reserve download task for wifi", null);
        j1.g(this.f91822d, true, this.f91823e, true, this.f91824f);
    }
}
