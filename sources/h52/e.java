package h52;

import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.i1;
import qo4.w1;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class e implements o4 {

    /* renamed from: d */
    public final /* synthetic */ i f259120d;

    public e(i iVar) {
        this.f259120d = iVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        i iVar = this.f259120d;
        w1 w1Var = iVar.f259133i;
        MMActivity mMActivity = iVar.f259125a;
        kotlin.jvm.internal.o.d(g4Var);
        i1 i1Var = iVar.f259131g;
        if (i1Var != null) {
            ((com.tencent.mm.pluginsdk.forward.m) w1Var).aa(mMActivity, g4Var, i1Var);
        } else {
            kotlin.jvm.internal.o.o("menu");
            throw null;
        }
    }
}
