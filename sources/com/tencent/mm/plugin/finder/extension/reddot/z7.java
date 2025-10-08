package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class z7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f100269d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z7(Map.Entry entry) {
        super(1);
        this.f100269d = entry;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ra it = (ra) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(((List) this.f100269d.getValue()).indexOf(it) >= 0);
    }
}
