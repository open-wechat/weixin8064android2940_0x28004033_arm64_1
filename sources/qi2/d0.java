package qi2;

import android.app.Activity;
import qo4.w1;
import tw4.g4;
import tw4.o4;

/* loaded from: classes2.dex */
public final class d0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f337296d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j0 f337297e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f337298f;

    public d0(w1 w1Var, j0 j0Var, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f337296d = w1Var;
        this.f337297e = j0Var;
        this.f337298f = i1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        Activity context = this.f337297e.getContext();
        kotlin.jvm.internal.o.d(g4Var);
        ((com.tencent.mm.pluginsdk.forward.m) this.f337296d).aa(context, g4Var, this.f337298f);
    }
}
