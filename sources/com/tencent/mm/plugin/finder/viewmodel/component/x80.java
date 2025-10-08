package com.tencent.mm.plugin.finder.viewmodel.component;

import java.util.Iterator;

/* loaded from: classes2.dex */
public final class x80 implements vp2.b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoRecycler f128269d;

    public x80(FinderVideoRecycler finderVideoRecycler) {
        this.f128269d = finderVideoRecycler;
    }

    @Override // vp2.b
    public void X3(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoRecycler", "onHeadsetStateChange on:" + z16, null);
        Iterator it = this.f128269d.f125674s.iterator();
        while (it.hasNext()) {
            ((vp2.b) it.next()).X3(z16);
        }
    }
}
