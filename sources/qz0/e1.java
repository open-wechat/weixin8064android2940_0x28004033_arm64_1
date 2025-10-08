package qz0;

import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class e1 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ g1 f340995d;

    public e1(g1 g1Var) {
        this.f340995d = g1Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.setHeaderTitle(R.string.agp);
        g1 g1Var = this.f340995d;
        if ((g1Var.f341018d & 2) != 0) {
            g4Var.a(0, R.string.ah9);
        }
        if ((g1Var.f341018d & 1) != 0) {
            g4Var.a(1, R.string.ag1);
        }
    }
}
