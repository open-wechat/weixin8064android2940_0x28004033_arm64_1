package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;

/* loaded from: classes2.dex */
public final class p80 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f127360d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f127361e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p80(Context context, kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f127360d = context;
        this.f127361e = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xm2.o9 it = (xm2.o9) obj;
        kotlin.jvm.internal.o.g(it, "it");
        int f118012z = it.getF118012z();
        Context context = this.f127360d;
        if (f118012z == (context != null ? context.hashCode() : -1) && (it.getIsViewFocused() || it.getF118006t())) {
            this.f127361e.f292782d = it;
        }
        return Boolean.FALSE;
    }
}
