package bb3;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.mv.ui.MusicMvPostUI;
import com.tencent.mm.plugin.mv.ui.MusicMvRouterUI;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import tw4.t4;

/* loaded from: classes4.dex */
public final class t0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvPostUI f14057d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f14058e;

    public t0(MusicMvPostUI musicMvPostUI, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f14057d = musicMvPostUI;
        this.f14058e = i1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws ClassNotFoundException {
        int itemId = menuItem.getItemId();
        MusicMvPostUI musicMvPostUI = this.f14057d;
        if (itemId == 1) {
            Intent intent = new Intent(musicMvPostUI, (Class<?>) MusicMvRouterUI.class);
            intent.putExtra("KEY_MUSIC_ROUTER", 2);
            musicMvPostUI.f142072m = true;
            musicMvPostUI.startActivityForResult(intent, 1000);
            return;
        }
        if (itemId != 2) {
            this.f14058e.t();
            return;
        }
        musicMvPostUI.f142072m = true;
        j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
        MusicMvPostUI musicMvPostUI2 = this.f14057d;
        ((i70.e) oVar).getClass();
        g7.c(musicMvPostUI2, 1001, 1, 27, 1, false, null);
    }
}
