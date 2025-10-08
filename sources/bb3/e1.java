package bb3;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mv.ui.MusicMvRouterUI;

/* loaded from: classes3.dex */
public final class e1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvRouterUI f14019d;

    public e1(MusicMvRouterUI musicMvRouterUI) {
        this.f14019d = musicMvRouterUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        MusicMvRouterUI musicMvRouterUI = this.f14019d;
        musicMvRouterUI.finish();
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = musicMvRouterUI.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
