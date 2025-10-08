package com.tencent.mm.plugin.textstatus.convert.topic;

import android.view.View;
import c75.s0;

/* loaded from: classes10.dex */
public final class m implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ q f163404d;

    /* renamed from: e */
    public final /* synthetic */ s0 f163405e;

    /* renamed from: f */
    public final /* synthetic */ c64.c f163406f;

    /* renamed from: g */
    public final /* synthetic */ View f163407g;

    public m(q qVar, s0 s0Var, c64.c cVar, View view) {
        this.f163404d = qVar;
        this.f163405e = s0Var;
        this.f163406f = cVar;
        this.f163407g = view;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        qb3.p pVar = ((qb3.o) obj).f335231a;
        View llList = this.f163407g;
        kotlin.jvm.internal.o.f(llList, "$llList");
        q.o(this.f163404d, pVar, this.f163405e, this.f163406f, llList);
    }
}
