package com.tencent.mm.plugin.downloader.model;

import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes9.dex */
public class d2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PBool f91656d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.downloader_app.model.a f91657e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ hx.z1 f91658f;

    public d2(PBool pBool, com.tencent.mm.plugin.downloader_app.model.a aVar, hx.z1 z1Var) {
        this.f91656d = pBool;
        this.f91657e = aVar;
        this.f91658f = z1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f91656d.value = true;
        j1.d(this.f91657e, this.f91658f, false, false);
    }
}
