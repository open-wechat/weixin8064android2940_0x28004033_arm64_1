package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes3.dex */
public final class o6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f99966d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o6(Map.Entry entry) {
        super(1);
        this.f99966d = entry;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ra it = (ra) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(((LinkedList) this.f99966d.getValue()).indexOf(it) >= 0);
    }
}
