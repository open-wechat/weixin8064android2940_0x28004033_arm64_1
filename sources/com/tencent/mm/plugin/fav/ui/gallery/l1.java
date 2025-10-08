package com.tencent.mm.plugin.fav.ui.gallery;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class l1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f95402d;

    public l1(r1 r1Var) {
        this.f95402d = r1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.MediaHistoryGalleryPresenter", "uiCallback()", null);
        this.f95402d.d(true, -1);
    }
}
