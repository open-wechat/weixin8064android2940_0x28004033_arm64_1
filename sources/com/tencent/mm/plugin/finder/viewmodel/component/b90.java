package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class b90 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoRecycler f125849d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f125850e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b90(FinderVideoRecycler finderVideoRecycler, di5.l lVar) {
        super(0);
        this.f125849d = finderVideoRecycler;
        this.f125850e = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        this.f125849d.B3(new a90(this.f125850e));
        return oh5.f0.f319900a;
    }
}
