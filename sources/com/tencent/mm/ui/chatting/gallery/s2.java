package com.tencent.mm.ui.chatting.gallery;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewStub;

/* loaded from: classes3.dex */
public final class s2 implements ViewStub.OnInflateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t2 f189317a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f189318b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f189319c;

    public s2(t2 t2Var, int i16, View view) {
        this.f189317a = t2Var;
        this.f189318b = i16;
        this.f189319c = view;
    }

    @Override // android.view.ViewStub.OnInflateListener
    public final void onInflate(ViewStub viewStub, View view) {
        dp.c cVarA = dp.c.a(view);
        final t2 t2Var = this.f189317a;
        SparseArray sparseArray = t2Var.f189351b;
        kotlin.jvm.internal.s sVar = new kotlin.jvm.internal.s(t2Var) { // from class: com.tencent.mm.ui.chatting.gallery.r2
            @Override // kotlin.jvm.internal.s, ki5.s
            public Object get() {
                return Boolean.valueOf(((t2) this.receiver).f189355f);
            }
        };
        int i16 = this.f189318b;
        sparseArray.put(i16, new h3(cVarA, i16, this.f189319c, sVar));
    }
}
