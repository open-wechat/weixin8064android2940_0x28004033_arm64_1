package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;

/* loaded from: classes3.dex */
public final class ai implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di f111264d;

    public ai(di diVar) {
        this.f111264d = diVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_HAS_OPEN_FAN_CLUB_BOTTTOM_SHEET_BOOLEAN_SYNC, Boolean.TRUE);
        this.f111264d.I.setCurrentItem(1);
    }
}
