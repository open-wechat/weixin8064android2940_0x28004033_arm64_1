package com.tencent.mm.plugin.finder.extension.reddot;

/* loaded from: classes.dex */
public final class ma extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f99935d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma(String str) {
        super(1);
        this.f99935d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(kotlin.jvm.internal.o.b(it, this.f99935d));
    }
}
