package np0;

import android.widget.SeekBar;

/* loaded from: classes6.dex */
public final class s2 implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: d */
    public final /* synthetic */ u2 f313211d;

    public s2(u2 u2Var) {
        this.f313211d = u2Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        u2 u2Var = this.f313211d;
        u2.K(u2Var, z16);
        di5.l onMusicVolumeChangedListener = u2Var.getOnMusicVolumeChangedListener();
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
