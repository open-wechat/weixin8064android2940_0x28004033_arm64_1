package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;

/* loaded from: classes2.dex */
public final class m90 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoRecycler f127096d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f127097e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m90(FinderVideoRecycler finderVideoRecycler, Context context) {
        super(0);
        this.f127096d = finderVideoRecycler;
        this.f127097e = context;
    }

    @Override // di5.a
    public Object invoke() {
        this.f127096d.B3(new l90(this.f127097e));
        return oh5.f0.f319900a;
    }
}
