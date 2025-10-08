package com.tencent.mm.plugin.finder.megavideo.topstory.flow;

/* loaded from: classes2.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cf2.c f113978d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(cf2.c cVar) {
        super(1);
        this.f113978d = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(((cf2.c) obj).getItemId() == this.f113978d.getItemId());
    }
}
