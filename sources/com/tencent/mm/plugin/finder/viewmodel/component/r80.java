package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;

/* loaded from: classes2.dex */
public final class r80 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Class f127642d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f127643e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r80(Class cls, Context context) {
        super(1);
        this.f127642d = cls;
        this.f127643e = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xm2.o9 it = (xm2.o9) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(this.f127642d.isAssignableFrom(it.getClass()) && it.getF118012z() == this.f127643e.hashCode());
    }
}
