package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.FinderItem;

/* loaded from: classes2.dex */
public final class qc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hd f102956d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc(hd hdVar) {
        super(0);
        this.f102956d = hdVar;
    }

    @Override // di5.a
    public Object invoke() {
        FinderItem finderItem = this.f102956d.f101036f;
        if (finderItem != null) {
            return finderItem.getFeedObject();
        }
        return null;
    }
}
