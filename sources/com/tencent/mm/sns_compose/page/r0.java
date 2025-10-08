package com.tencent.mm.sns_compose.page;

import android.content.Context;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes12.dex */
public final class r0 implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f183093a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f183094b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ iu4.t f183095c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f183096d;

    public r0(Context context, kotlinx.coroutines.x0 x0Var, iu4.t tVar, p1 p1Var) {
        this.f183093a = context;
        this.f183094b = x0Var;
        this.f183095c = tVar;
        this.f183096d = p1Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        iu4.t tVar = this.f183095c;
        String seq = tVar.f272585f;
        p1 p1Var = this.f183096d;
        Context context = this.f183093a;
        new q0(p1Var, tVar, context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlinx.coroutines.x0 scope = this.f183094b;
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(seq, "seq");
    }
}
