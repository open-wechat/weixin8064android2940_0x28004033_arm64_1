package com.tencent.mm.plugin.finder.gallery;

import android.content.res.Resources;

/* loaded from: classes2.dex */
public final class g implements im2.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f105531d;

    public g(i iVar) {
        this.f105531d = iVar;
    }

    @Override // im2.u0
    public void onPostStart(long j16) throws Resources.NotFoundException {
        i iVar = this.f105531d;
        iVar.f105546j.a(iVar.f105545i);
        iVar.f105543g.setCurrentItem(iVar.f105545i, false);
    }
}
