package com.tencent.mm.plugin.finder.feed;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class gf extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f100943d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gf(HashMap map) {
        super(1);
        this.f100943d = map;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return (xd2.p) this.f100943d.get(it);
    }
}
