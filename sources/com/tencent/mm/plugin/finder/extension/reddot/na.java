package com.tencent.mm.plugin.finder.extension.reddot;

import wq4.mr2;

/* loaded from: classes4.dex */
public final class na extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f99950d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na(String str) {
        super(1);
        this.f99950d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(kotlin.jvm.internal.o.b(((mr2) obj).f405109d, this.f99950d));
    }
}
