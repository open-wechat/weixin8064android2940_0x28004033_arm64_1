package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;

/* loaded from: classes2.dex */
public final class o90 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoRecycler f127277d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f127278e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f127279f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o90(FinderVideoRecycler finderVideoRecycler, Context context, boolean z16) {
        super(0);
        this.f127277d = finderVideoRecycler;
        this.f127278e = context;
        this.f127279f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        this.f127277d.B3(new n90(this.f127278e, this.f127279f));
        return oh5.f0.f319900a;
    }
}
