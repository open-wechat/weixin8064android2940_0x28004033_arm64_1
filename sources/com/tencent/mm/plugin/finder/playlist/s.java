package com.tencent.mm.plugin.finder.playlist;

import android.content.Context;
import tw4.g4;
import tw4.o4;

/* loaded from: classes2.dex */
public final class s implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qo4.w1 f115513d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f115514e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f115515f;

    public s(qo4.w1 w1Var, Context context, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f115513d = w1Var;
        this.f115514e = context;
        this.f115515f = i1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        kotlin.jvm.internal.o.d(g4Var);
        ((com.tencent.mm.pluginsdk.forward.m) this.f115513d).aa(this.f115514e, g4Var, this.f115515f);
    }
}
