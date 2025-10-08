package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class bd extends s65.o3 {

    /* renamed from: a */
    public final /* synthetic */ hd f100518a;

    /* renamed from: b */
    public final /* synthetic */ FinderItem f100519b;

    public bd(hd hdVar, FinderItem finderItem) {
        this.f100518a = hdVar;
        this.f100519b = finderItem;
    }

    @Override // s65.o3
    public void b(int i16) {
        ((rd5.t0) rd5.t0.f344539d).g(new ad(this.f100518a, this.f100519b));
    }

    @Override // s65.o3
    public void c(s65.q3 reason) {
        tn2.f fVar;
        kotlin.jvm.internal.o.g(reason, "reason");
        hd hdVar = this.f100518a;
        if (hdVar.f101045r || (fVar = hdVar.f101043p) == null) {
            return;
        }
        RefreshLoadMoreLayout.I(fVar.o(), null, 1, null);
    }
}
