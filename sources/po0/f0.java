package po0;

import android.widget.SeekBar;
import com.tencent.mm.mj_publisher.finder.movie_composing.music.MusicPickerVolumePanel;

/* loaded from: classes7.dex */
public final class f0 implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: d */
    public final /* synthetic */ MusicPickerVolumePanel f329129d;

    public f0(MusicPickerVolumePanel musicPickerVolumePanel) {
        this.f329129d = musicPickerVolumePanel;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        di5.l onOSTVolumeChangedListener = this.f329129d.getOnOSTVolumeChangedListener();
        if (onOSTVolumeChangedListener != null) {
            onOSTVolumeChangedListener.invoke(Float.valueOf(i16 / 100.0f));
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }
}
