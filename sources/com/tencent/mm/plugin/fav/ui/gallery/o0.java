package com.tencent.mm.plugin.fav.ui.gallery;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f95414d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f95415e;

    public o0(p0 p0Var, int i16) {
        this.f95415e = p0Var;
        this.f95414d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f95414d;
        m2.j("MicroMsg.MediaHistoryGalleryAdapter", "notifyIndex :%s", Integer.valueOf(i16));
        this.f95415e.f95423d.notifyItemChanged(i16);
    }
}
