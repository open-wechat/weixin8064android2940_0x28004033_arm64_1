package a53;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.widget.dialog.i1;
import qo4.w1;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class b implements o4 {

    /* renamed from: d */
    public final /* synthetic */ w1 f1226d;

    /* renamed from: e */
    public final /* synthetic */ k f1227e;

    public b(w1 w1Var, k kVar) {
        this.f1226d = w1Var;
        this.f1227e = kVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var != null) {
            g4Var.clear();
        }
        k kVar = this.f1227e;
        AppCompatActivity activity = kVar.getActivity();
        kotlin.jvm.internal.o.d(g4Var);
        i1 i1Var = kVar.f1241d;
        kotlin.jvm.internal.o.d(i1Var);
        ((com.tencent.mm.pluginsdk.forward.m) this.f1226d).aa(activity, g4Var, i1Var);
    }
}
