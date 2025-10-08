package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;

/* loaded from: classes2.dex */
public final class d90 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoRecycler f126080d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f126081e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d90(FinderVideoRecycler finderVideoRecycler, Context context) {
        super(0);
        this.f126080d = finderVideoRecycler;
        this.f126081e = context;
    }

    @Override // di5.a
    public Object invoke() {
        this.f126080d.B3(new c90(this.f126081e));
        return oh5.f0.f319900a;
    }
}
