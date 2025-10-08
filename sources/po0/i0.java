package po0;

import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.mj_publisher.finder.movie_composing.music.MusicPickerVolumePanel;

/* loaded from: classes7.dex */
public final class i0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MusicPickerVolumePanel f329135d;

    public i0(MusicPickerVolumePanel musicPickerVolumePanel) {
        this.f329135d = musicPickerVolumePanel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MusicPickerVolumePanel musicPickerVolumePanel = this.f329135d;
        ViewParent parent = musicPickerVolumePanel.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(musicPickerVolumePanel);
        }
    }
}
