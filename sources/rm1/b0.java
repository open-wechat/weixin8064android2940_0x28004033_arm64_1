package rm1;

import com.tencent.mm.plugin.card.ui.v2.CardHomePageNewUI;
import java.util.Iterator;
import tw4.g4;
import tw4.o4;
import wq4.yr;

/* loaded from: classes4.dex */
public final class b0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardHomePageNewUI f346970d;

    public b0(CardHomePageNewUI cardHomePageNewUI) {
        this.f346970d = cardHomePageNewUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        Iterator it = this.f346970d.G.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            g4Var.add(0, i16, 1, ((yr) it.next()).f415439f);
            i16++;
        }
    }
}
