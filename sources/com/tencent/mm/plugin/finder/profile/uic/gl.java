package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class gl extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ il f116828d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl(il ilVar) {
        super(1);
        this.f116828d = ilVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        sf2.j5 it = (sf2.j5) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(it.getItemId() == ((long) this.f116828d.f116948r.hashCode()));
    }
}
