package po0;

import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.music.MusicPickerVolumePanel;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.MJTextSeekBar;

/* loaded from: classes7.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MusicPickerVolumePanel f329139d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(MusicPickerVolumePanel musicPickerVolumePanel) {
        super(0);
        this.f329139d = musicPickerVolumePanel;
    }

    @Override // di5.a
    public Object invoke() {
        return (MJTextSeekBar) this.f329139d.findViewById(R.id.k0t);
    }
}
