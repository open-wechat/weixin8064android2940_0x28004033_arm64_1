package com.tencent.mm.plugin.textstatus.convert.topic;

import android.view.View;
import c75.s0;

/* loaded from: classes10.dex */
public final class n implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ q f163409d;

    /* renamed from: e */
    public final /* synthetic */ s0 f163410e;

    /* renamed from: f */
    public final /* synthetic */ c64.c f163411f;

    /* renamed from: g */
    public final /* synthetic */ View f163412g;

    public n(q qVar, s0 s0Var, c64.c cVar, View view) {
        this.f163409d = qVar;
        this.f163410e = s0Var;
        this.f163411f = cVar;
        this.f163412g = view;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        qb3.p pVar = ((qb3.o) obj).f335231a;
        View llList = this.f163412g;
        kotlin.jvm.internal.o.f(llList, "$llList");
        q.o(this.f163409d, pVar, this.f163410e, this.f163411f, llList);
    }
}
