package np0;

import android.widget.SeekBar;

/* loaded from: classes6.dex */
public final class q2 implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: d */
    public final /* synthetic */ u2 f313194d;

    public q2(u2 u2Var) {
        this.f313194d = u2Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        u2 u2Var = this.f313194d;
        u2.K(u2Var, z16);
        di5.l onNarrationVolumeChangeListener = u2Var.getOnNarrationVolumeChangeListener();
        if (onNarrationVolumeChangeListener != null) {
            onNarrationVolumeChangeListener.invoke(Float.valueOf(i16 / 100.0f));
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }
}
