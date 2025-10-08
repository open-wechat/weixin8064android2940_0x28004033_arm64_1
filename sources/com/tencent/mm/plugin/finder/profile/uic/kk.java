package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes.dex */
public final class kk extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f117036d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk(long j16) {
        super(1);
        this.f117036d = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        sf2.j5 it = (sf2.j5) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(it.getItemId() == this.f117036d);
    }
}
