package xk3;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes6.dex */
public class a implements o4 {

    /* renamed from: d */
    public final /* synthetic */ i f424452d;

    public a(i iVar) {
        this.f424452d = iVar;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        i iVar = this.f424452d;
        g4Var.add(0, 0, 0, iVar.f424481d.getString(R.string.aea));
        g4Var.add(0, 1, 0, iVar.f424481d.getString(R.string.ae_));
    }
}
