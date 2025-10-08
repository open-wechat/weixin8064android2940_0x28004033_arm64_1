package rv2;

import com.tencent.mm.plugin.game.api.GameShareOption;

/* loaded from: classes10.dex */
public class b4 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ d4 f349768d;

    public b4(d4 d4Var) {
        this.f349768d = d4Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.clear();
        int i16 = 0;
        while (true) {
            d4 d4Var = this.f349768d;
            if (i16 >= d4Var.f349802d.f131660n.size()) {
                return;
            }
            GameShareOption gameShareOption = (GameShareOption) d4Var.f349802d.f131660n.valueAt(i16);
            g4Var.f(gameShareOption.f130289d, gameShareOption.f130290e);
            i16++;
        }
    }
}
