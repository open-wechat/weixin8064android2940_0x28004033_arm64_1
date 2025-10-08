package a12;

import com.tencent.mm.plugin.fav.ui.k7;
import com.tencent.mm.plugin.fav.ui.widget.FavTopTagPanel;

/* loaded from: classes3.dex */
public final class o0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FavTopTagPanel f487d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.c0 f488e;

    public o0(FavTopTagPanel favTopTagPanel, kotlin.jvm.internal.c0 c0Var) {
        this.f487d = favTopTagPanel;
        this.f488e = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FavTopTagPanel favTopTagPanel = this.f487d;
        c0 c0Var = favTopTagPanel.Q;
        if (c0Var != null) {
            ((k7) c0Var).a(favTopTagPanel.getHeight(), this.f488e.f292771d);
        }
    }
}
