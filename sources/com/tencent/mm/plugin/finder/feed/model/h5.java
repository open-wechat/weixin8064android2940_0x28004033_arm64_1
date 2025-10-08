package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import wq4.jp1;

/* loaded from: classes.dex */
public final class h5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final h5 f102047d = new h5();

    public h5() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderItem feedObject;
        jp1 liveInfo;
        sf2.j5 it = (sf2.j5) obj;
        kotlin.jvm.internal.o.g(it, "it");
        sf2.f1 f1Var = it instanceof sf2.f1 ? (sf2.f1) it : null;
        return Boolean.valueOf(((f1Var == null || (feedObject = f1Var.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null) ? 1 : liveInfo.getInteger(2)) != 1);
    }
}
