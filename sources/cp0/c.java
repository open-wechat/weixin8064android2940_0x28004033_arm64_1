package cp0;

import android.widget.SeekBar;

/* loaded from: classes6.dex */
public final class c implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: d */
    public final /* synthetic */ d f204745d;

    public c(d dVar) {
        this.f204745d = dVar;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        di5.l onVolumeChanged = this.f204745d.getOnVolumeChanged();
        if (onVolumeChanged != null) {
            onVolumeChanged.invoke(Float.valueOf(i16 / 100.0f));
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }
}
