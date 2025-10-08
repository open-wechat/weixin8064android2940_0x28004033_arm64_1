package po0;

import android.widget.SeekBar;
import com.tencent.mm.mj_publisher.finder.movie_composing.music.SoundTrackPanel;

/* loaded from: classes6.dex */
public final class o0 implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SoundTrackPanel f329163d;

    public o0(SoundTrackPanel soundTrackPanel) {
        this.f329163d = soundTrackPanel;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        di5.l onBgmVolumeChangedListener = this.f329163d.getOnBgmVolumeChangedListener();
        if (onBgmVolumeChangedListener != null) {
            onBgmVolumeChangedListener.invoke(Float.valueOf(i16 / 100.0f));
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }
}
