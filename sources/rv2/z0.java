package rv2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.game.media.GameLocalGalleryView;

/* loaded from: classes6.dex */
public class z0 implements b1 {

    /* renamed from: a */
    public final /* synthetic */ GameLocalGalleryView f350037a;

    public z0(GameLocalGalleryView gameLocalGalleryView) {
        this.f350037a = gameLocalGalleryView;
    }

    public void a(int i16) {
        GameLocalGalleryView gameLocalGalleryView = this.f350037a;
        if (i16 > 0) {
            gameLocalGalleryView.f131619g.setText(gameLocalGalleryView.getResources().getString(R.string.fnf, Integer.valueOf(i16), Integer.valueOf(gameLocalGalleryView.f131620h)));
            gameLocalGalleryView.f131619g.setEnabled(true);
            gameLocalGalleryView.f131618f.setVisibility(0);
            gameLocalGalleryView.f131618f.setText(gameLocalGalleryView.getResources().getString(R.string.fnh));
            return;
        }
        gameLocalGalleryView.f131619g.setText(gameLocalGalleryView.getResources().getString(R.string.fne));
        gameLocalGalleryView.f131619g.setEnabled(false);
        if (gameLocalGalleryView.f131622m) {
            gameLocalGalleryView.f131618f.setVisibility(8);
        } else {
            gameLocalGalleryView.f131618f.setVisibility(0);
            gameLocalGalleryView.f131618f.setText(gameLocalGalleryView.getResources().getString(R.string.fng));
        }
    }
}
