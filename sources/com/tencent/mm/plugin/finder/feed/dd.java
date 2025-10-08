package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.FinderItem;

/* loaded from: classes2.dex */
public final class dd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hd f100692d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderItem f100693e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd(hd hdVar, FinderItem finderItem) {
        super(0);
        this.f100692d = hdVar;
        this.f100693e = finderItem;
    }

    @Override // di5.a
    public Object invoke() {
        hd hdVar = this.f100692d;
        tn2.f fVar = hdVar.f101043p;
        if (fVar != null) {
            fVar.p();
        }
        FinderItem finderItem = this.f100693e;
        if (finderItem == null) {
            hdVar.getClass();
        } else {
            pj0.t tVar = hdVar.f101039i;
            if (tVar != null) {
                tVar.b(new pj0.r(new fd(true, finderItem, hdVar, null), null, 2, null));
            }
        }
        return oh5.f0.f319900a;
    }
}
