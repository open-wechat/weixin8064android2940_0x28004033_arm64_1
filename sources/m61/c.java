package m61;

import com.tencent.mm.ui.widget.dialog.i1;
import java.util.Map;
import tw4.g4;
import tw4.o4;

/* loaded from: classes6.dex */
public class c implements o4 {

    /* renamed from: d */
    public final /* synthetic */ i1 f302768d;

    /* renamed from: e */
    public final /* synthetic */ Map f302769e;

    /* renamed from: f */
    public final /* synthetic */ int f302770f;

    /* renamed from: g */
    public final /* synthetic */ f f302771g;

    public c(f fVar, i1 i1Var, Map map, int i16) {
        this.f302771g = fVar;
        this.f302768d = i1Var;
        this.f302769e = map;
        this.f302770f = i16;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        this.f302768d.o(null);
        g4Var.clear();
        int i16 = 0;
        while (true) {
            f fVar = this.f302771g;
            if (i16 >= fVar.f302787i.size()) {
                return;
            }
            if (this.f302769e.containsKey(Integer.valueOf(i16))) {
                g4Var.u(i16, (CharSequence) fVar.f302787i.get(i16), true, false);
            } else {
                g4Var.d(i16, this.f302770f, (CharSequence) fVar.f302787i.get(i16));
            }
            i16++;
        }
    }
}
