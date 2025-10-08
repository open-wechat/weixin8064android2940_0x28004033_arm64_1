package rv2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.game.media.GameTabGalleryUI;

/* loaded from: classes3.dex */
public class l2 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ GameTabGalleryUI f349888d;

    public l2(GameTabGalleryUI gameTabGalleryUI) {
        this.f349888d = gameTabGalleryUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f349888d.finish();
    }
}
