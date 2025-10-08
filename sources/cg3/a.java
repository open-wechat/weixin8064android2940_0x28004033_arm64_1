package cg3;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.jvm.internal.c0;
import tw4.e1;

/* loaded from: classes.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c0 f23659d;

    /* renamed from: e */
    public final /* synthetic */ o f23660e;

    public a(c0 c0Var, o oVar) {
        this.f23659d = c0Var;
        this.f23660e = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f23659d.f292771d) {
            return;
        }
        o oVar = this.f23660e;
        if (oVar.getActivity().isFinishing()) {
            return;
        }
        r3 r3Var = oVar.f23693i;
        if (r3Var != null) {
            r3Var.dismiss();
            oVar.f23693i = null;
        }
        oVar.f23693i = e1.P(oVar.getContext(), null, oVar.getString(R.string.zq), true, true, n.f23686d);
    }
}
