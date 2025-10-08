package rv2;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.game.media.GameTabGalleryUI;

/* loaded from: classes3.dex */
public class k2 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ GameTabGalleryUI f349874d;

    public k2(GameTabGalleryUI gameTabGalleryUI) {
        this.f349874d = gameTabGalleryUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        GameTabGalleryUI gameTabGalleryUI = this.f349874d;
        AppCompatActivity context = gameTabGalleryUI.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
        gameTabGalleryUI.finish();
    }
}
