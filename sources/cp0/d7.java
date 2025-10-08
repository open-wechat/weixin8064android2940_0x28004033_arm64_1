package cp0;

import android.widget.SeekBar;

/* loaded from: classes6.dex */
public final class d7 implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: d */
    public final /* synthetic */ f7 f204772d;

    public d7(f7 f7Var) {
        this.f204772d = f7Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        di5.p onVolumeChanged = this.f204772d.getOnVolumeChanged();
        if (onVolumeChanged != null) {
            onVolumeChanged.invoke(Float.valueOf(i16 / 100.0f), Boolean.valueOf(z16));
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }
}
