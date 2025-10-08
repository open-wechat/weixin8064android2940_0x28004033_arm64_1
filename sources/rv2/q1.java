package rv2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.game.media.GamePublishGalleryUI;

/* loaded from: classes.dex */
public class q1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GamePublishGalleryUI f349930d;

    public q1(GamePublishGalleryUI gamePublishGalleryUI) {
        this.f349930d = gamePublishGalleryUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f349930d.finish();
    }
}
