package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class s3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileDrawerUIC f127723d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(FinderProfileDrawerUIC finderProfileDrawerUIC) {
        super(1);
        this.f127723d = finderProfileDrawerUIC;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        w65.d it = (w65.d) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderProfileDrawerUIC finderProfileDrawerUIC = this.f127723d;
        if (finderProfileDrawerUIC != null) {
            finderProfileDrawerUIC.f125618q.add(it);
        }
        return oh5.f0.f319900a;
    }
}
