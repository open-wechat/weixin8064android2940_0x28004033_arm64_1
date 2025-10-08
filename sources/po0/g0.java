package po0;

import android.widget.SeekBar;
import com.tencent.mm.mj_publisher.finder.movie_composing.music.MusicPickerVolumePanel;

/* loaded from: classes7.dex */
public final class g0 implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: d */
    public final /* synthetic */ MusicPickerVolumePanel f329131d;

    public g0(MusicPickerVolumePanel musicPickerVolumePanel) {
        this.f329131d = musicPickerVolumePanel;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        di5.l onMusicVolumeChangedListener = this.f329131d.getOnMusicVolumeChangedListener();
        if (onMusicVolumeChangedListener != null) {
            onMusicVolumeChangedListener.invoke(Float.valueOf(i16 / 100.0f));
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }
}
