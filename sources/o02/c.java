package o02;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes9.dex */
public class c implements o4 {

    /* renamed from: d */
    public final /* synthetic */ g f315858d;

    public c(g gVar) {
        this.f315858d = gVar;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        g gVar = this.f315858d;
        g4Var.j(2, gVar.f315861d.getString(R.string.c9y), R.raw.icons_filled_share, gVar.f315861d.getResources().getColor(R.color.m), false);
        g4Var.l(3, gVar.f315861d.getString(R.string.c9z), R.raw.bottomsheet_icon_moment, false);
    }
}
