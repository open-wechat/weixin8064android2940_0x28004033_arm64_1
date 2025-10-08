package nj3;

import android.content.Context;
import androidx.lifecycle.m1;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.NewLifeMusicPickerComponentLayout;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.x;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerRecommendDataFragment;
import com.tencent.mm.sdk.platformtools.m2;
import ei3.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class i extends h {
    /* JADX WARN: Illegal instructions before constructor call */
    public i(Context context, int i16, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 2) != 0 ? 0 : i16;
        o.g(context, "context");
        super(context, i16);
    }

    @Override // nj3.c
    public void b() {
        MusicPickerComponentLayout musicPickerComponentLayoutD = d();
        NewLifeMusicPickerComponentLayout newLifeMusicPickerComponentLayout = musicPickerComponentLayoutD instanceof NewLifeMusicPickerComponentLayout ? (NewLifeMusicPickerComponentLayout) musicPickerComponentLayoutD : null;
        if (newLifeMusicPickerComponentLayout != null) {
            x xVar = (x) newLifeMusicPickerComponentLayout.c(x.class);
            m1 m1VarC = xVar != null ? xVar.c(newLifeMusicPickerComponentLayout.getDefaultSelectPageTabType()) : null;
            MusicPickerRecommendDataFragment musicPickerRecommendDataFragment = m1VarC instanceof MusicPickerRecommendDataFragment ? (MusicPickerRecommendDataFragment) m1VarC : null;
            if (musicPickerRecommendDataFragment != null) {
                musicPickerRecommendDataFragment.k0();
            }
        }
    }

    @Override // nj3.h
    public MusicPickerComponentLayout c() {
        return new NewLifeMusicPickerComponentLayout(this.f311867d, null);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void setLocalAudioList(List audioList) {
        o.g(audioList, "audioList");
        MusicPickerComponentLayout musicPickerComponentLayoutD = d();
        NewLifeMusicPickerComponentLayout newLifeMusicPickerComponentLayout = musicPickerComponentLayoutD instanceof NewLifeMusicPickerComponentLayout ? (NewLifeMusicPickerComponentLayout) musicPickerComponentLayoutD : null;
        if (newLifeMusicPickerComponentLayout != null) {
            newLifeMusicPickerComponentLayout.setLocalAudioList(audioList);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void setup(String videoPath, ArrayList imageList, long j16, long j17, boolean z16, k config, boolean z17) {
        o.g(videoPath, "videoPath");
        o.g(imageList, "imageList");
        o.g(config, "config");
        m2.j("MicroMsg.NewLifeMusicPickerDrawer", "setup: ", null);
        jj3.b bVar = new jj3.b(new jj3.a(config.f221642f.ordinal(), false, videoPath, imageList, j16, j17, config.f221637a, 2, null), z16, config, z17);
        MusicPickerComponentLayout musicPickerComponentLayoutD = d();
        NewLifeMusicPickerComponentLayout newLifeMusicPickerComponentLayout = musicPickerComponentLayoutD instanceof NewLifeMusicPickerComponentLayout ? (NewLifeMusicPickerComponentLayout) musicPickerComponentLayoutD : null;
        if (newLifeMusicPickerComponentLayout != null) {
            newLifeMusicPickerComponentLayout.setupConfig(bVar);
        }
    }
}
