package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.FinderItem;

/* loaded from: classes2.dex */
public final class ad implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hd f100390d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderItem f100391e;

    public ad(hd hdVar, FinderItem finderItem) {
        this.f100390d = hdVar;
        this.f100391e = finderItem;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hd hdVar = this.f100390d;
        FinderItem finderItem = this.f100391e;
        if (finderItem == null) {
            hdVar.getClass();
            return;
        }
        pj0.t tVar = hdVar.f101039i;
        if (tVar != null) {
            tVar.b(new pj0.r(new yc(hdVar, finderItem), null, 2, null));
        }
    }
}
