package rm1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.v2.CardHomePageNewUI;
import tw4.g4;
import tw4.o4;

/* loaded from: classes4.dex */
public final class t implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardHomePageNewUI f347084d;

    public t(CardHomePageNewUI cardHomePageNewUI) {
        this.f347084d = cardHomePageNewUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.f(1, this.f347084d.getString(R.string.f46338t0));
    }
}
