package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;

/* loaded from: classes2.dex */
public final class j90 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f126751d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j90(Context context) {
        super(1);
        this.f126751d = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xm2.o9 it = (xm2.o9) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(it.getF118012z() == this.f126751d.hashCode());
    }
}
