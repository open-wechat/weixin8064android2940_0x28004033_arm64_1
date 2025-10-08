package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;

/* loaded from: classes2.dex */
public final class k90 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f126888d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f126889e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderVideoRecycler f126890f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k90(Context context, kotlin.jvm.internal.f0 f0Var, FinderVideoRecycler finderVideoRecycler) {
        super(1);
        this.f126888d = context;
        this.f126889e = f0Var;
        this.f126890f = finderVideoRecycler;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        xm2.o9 it = (xm2.o9) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (it.getI() == this.f126888d.hashCode()) {
            z16 = true;
            this.f126889e.f292775d++;
            it.c();
            it.b();
            this.f126890f.R3(it.getVideoView());
        } else {
            z16 = false;
        }
        return Boolean.valueOf(z16);
    }
}
