package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.List;

/* loaded from: classes.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f99563d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(List list) {
        super(1);
        this.f99563d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(this.f99563d.contains(it));
    }
}
