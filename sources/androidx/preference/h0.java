package androidx.preference;

import android.widget.SeekBar;

/* loaded from: classes12.dex */
public class h0 implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: d */
    public final /* synthetic */ SeekBarPreference f7503d;

    public h0(SeekBarPreference seekBarPreference) {
        this.f7503d = seekBarPreference;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        if (z16) {
            SeekBarPreference seekBarPreference = this.f7503d;
            if (seekBarPreference.V) {
                return;
            }
            seekBarPreference.L(seekBar);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        this.f7503d.V = true;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        SeekBarPreference seekBarPreference = this.f7503d;
        seekBarPreference.V = false;
        if (seekBar.getProgress() + seekBarPreference.S != seekBarPreference.R) {
            seekBarPreference.L(seekBar);
        }
    }
}
