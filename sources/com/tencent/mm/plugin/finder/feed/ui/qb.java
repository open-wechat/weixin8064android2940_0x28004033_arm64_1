package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes.dex */
public final class qb extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f104658d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb(String str) {
        super(1);
        this.f104658d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(com.tencent.mm.sdk.platformtools.x8.D0(this.f104658d, it));
    }
}
