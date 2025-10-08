package bb3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.MusicMvPostUI;
import tw4.g4;
import tw4.o4;

/* loaded from: classes4.dex */
public final class s0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvPostUI f14055d;

    public s0(MusicMvPostUI musicMvPostUI) {
        this.f14055d = musicMvPostUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        MusicMvPostUI musicMvPostUI = this.f14055d;
        g4Var.f(1, musicMvPostUI.getContext().getResources().getString(R.string.f46378u4));
        g4Var.f(2, musicMvPostUI.getContext().getResources().getString(R.string.h4m));
    }
}
