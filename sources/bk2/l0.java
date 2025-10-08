package bk2;

import android.content.Context;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class l0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f16734d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qo4.w1 f16735e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f16736f;

    public l0(com.tencent.mm.ui.widget.dialog.i1 i1Var, qo4.w1 w1Var, Context context) {
        this.f16734d = i1Var;
        this.f16735e = w1Var;
        this.f16736f = context;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f16734d;
        Context context = this.f16736f;
        kotlin.jvm.internal.o.d(g4Var);
        ((com.tencent.mm.pluginsdk.forward.m) this.f16735e).da(context, g4Var, i1Var, 2, k0.f16731d);
    }
}
