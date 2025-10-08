package com.tencent.mm.plugin.downloader.model;

import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes9.dex */
public class n1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PBool f91726d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ os1.a f91727e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f91728f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ hx.z1 f91729g;

    public n1(PBool pBool, os1.a aVar, boolean z16, hx.z1 z1Var) {
        this.f91726d = pBool;
        this.f91727e = aVar;
        this.f91728f = z16;
        this.f91729g = z1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f91726d.value = true;
        j1.g(this.f91727e, false, this.f91728f, false, this.f91729g);
    }
}
