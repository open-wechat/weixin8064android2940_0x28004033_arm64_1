package bb3;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.mmdata.rpt.MvCreateActionStruct;
import com.tencent.mm.plugin.mv.ui.MusicMvPostUI;

/* loaded from: classes2.dex */
public final class w0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvPostUI f14065d;

    public w0(MusicMvPostUI musicMvPostUI) {
        this.f14065d = musicMvPostUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) throws ClassNotFoundException {
        kotlin.jvm.internal.o.g(it, "it");
        MusicMvPostUI musicMvPostUI = this.f14065d;
        AppCompatActivity context = musicMvPostUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String strE = np2.c.e(context);
        musicMvPostUI.f142073n = strE == null || strE.length() == 0;
        MvCreateActionStruct mvCreateActionStructC = xa3.g0.f421913a.c();
        mvCreateActionStructC.f56575k = 14L;
        mvCreateActionStructC.k();
        mvCreateActionStructC.o();
        musicMvPostUI.M6(true);
        return true;
    }
}
