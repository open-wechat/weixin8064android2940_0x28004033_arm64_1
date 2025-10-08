package rv2;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.game.media.GamePublishGalleryUI;

/* loaded from: classes.dex */
public class p1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GamePublishGalleryUI f349923d;

    public p1(GamePublishGalleryUI gamePublishGalleryUI) {
        this.f349923d = gamePublishGalleryUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        GamePublishGalleryUI gamePublishGalleryUI = this.f349923d;
        AppCompatActivity context = gamePublishGalleryUI.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
        gamePublishGalleryUI.finish();
    }
}
