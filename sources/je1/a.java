package je1;

import android.widget.SeekBar;
import com.tencent.mm.plugin.appbrand.widget.music.MusicSeekBar;
import com.tencent.mm.plugin.music.ui.MusicMainUI;
import com.tencent.mm.plugin.music.ui.a0;
import iv0.m;

/* loaded from: classes9.dex */
public class a implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: d */
    public final /* synthetic */ MusicSeekBar f279566d;

    public a(MusicSeekBar musicSeekBar) {
        this.f279566d = musicSeekBar;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        this.f279566d.f86503i = true;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        MusicSeekBar musicSeekBar = this.f279566d;
        musicSeekBar.f86503i = false;
        c cVar = musicSeekBar.f86507p;
        if (cVar != null) {
            int progress = seekBar.getProgress();
            a0 a0Var = (a0) cVar;
            a0Var.getClass();
            m.h(progress);
            MusicMainUI musicMainUI = a0Var.f141907a;
            musicMainUI.f141888h.setProgress(progress);
            musicMainUI.f141888h.a(true);
        }
    }
}
