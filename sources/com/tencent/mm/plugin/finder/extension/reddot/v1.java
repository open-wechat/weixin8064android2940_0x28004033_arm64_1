package com.tencent.mm.plugin.finder.extension.reddot;

/* loaded from: classes2.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ String f100170d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(String str) {
        super(1);
        this.f100170d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ra it = (ra) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(kotlin.jvm.internal.o.b(it.field_tipsId, this.f100170d));
    }
}
