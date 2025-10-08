package l32;

import android.app.Activity;
import com.tencent.mm.ui.widget.dialog.i1;
import qo4.w1;
import tw4.g4;
import tw4.o4;

/* loaded from: classes2.dex */
public final class l implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f295566d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f295567e;

    public l(w wVar, i1 i1Var) {
        this.f295566d = wVar;
        this.f295567e = i1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        w wVar = this.f295566d;
        w1 w1Var = wVar.E;
        Activity context = wVar.getContext();
        kotlin.jvm.internal.o.d(g4Var);
        ((com.tencent.mm.pluginsdk.forward.m) w1Var).aa(context, g4Var, this.f295567e);
    }
}
