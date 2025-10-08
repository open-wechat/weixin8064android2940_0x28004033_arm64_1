package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class kk extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dj f101340d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk(dj djVar) {
        super(1);
        this.f101340d = djVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (!it.getHasMore()) {
            this.f101340d.f100710c.h();
        }
        return oh5.f0.f319900a;
    }
}
