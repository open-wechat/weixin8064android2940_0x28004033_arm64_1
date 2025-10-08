package com.tencent.mm.plugin.downloader.model;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class t1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ os1.a f91813d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f91814e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ hx.z1 f91815f;

    public t1(os1.a aVar, boolean z16, hx.z1 z1Var) {
        this.f91813d = aVar;
        this.f91814e = z16;
        this.f91815f = z1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGameDownloadManager", "resume, new style, not wifi, but download straight", null);
        j1.g(this.f91813d, false, this.f91814e, true, this.f91815f);
    }
}
