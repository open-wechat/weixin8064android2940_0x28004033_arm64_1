package com.tencent.mm.plugin.finder.feed.ui;

import java.util.LinkedList;

/* loaded from: classes.dex */
public final class ub extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f104783d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub(LinkedList linkedList) {
        super(1);
        this.f104783d = linkedList;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(this.f104783d.contains(it));
    }
}
