package oa3;

import android.widget.SeekBar;
import com.tencent.mm.plugin.music.ui.view.MusicPlayerSeekBar;

/* loaded from: classes9.dex */
public final class s implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: d */
    public final /* synthetic */ MusicPlayerSeekBar f317541d;

    public s(MusicPlayerSeekBar musicPlayerSeekBar) {
        this.f317541d = musicPlayerSeekBar;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        this.f317541d.setSeeking(true);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        MusicPlayerSeekBar musicPlayerSeekBar = this.f317541d;
        musicPlayerSeekBar.setSeeking(false);
        musicPlayerSeekBar.getClass();
    }
}
