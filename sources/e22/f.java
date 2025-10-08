package e22;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes2.dex */
public final class f implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f218022d;

    public f(i iVar) {
        this.f218022d = iVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            i iVar = this.f218022d;
            g4Var.d(10001, iVar.f441035d.getResources().getColor(R.color.f35373ac), iVar.f441035d.getResources().getString(R.string.cic));
        }
    }
}
