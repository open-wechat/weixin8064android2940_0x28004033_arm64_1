package oa3;

import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.widget.SeekBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.music.ui.view.MusicMainSeekBar;
import com.tencent.mm.plugin.mv.ui.uic.MusicMvSongInfoUIC;
import com.tencent.mm.plugin.thumbplayer.view.MultiMediaEffectVideoLayout;
import com.tencent.mm.sdk.platformtools.m2;
import db3.b0;
import db3.z;
import kotlin.jvm.internal.h0;
import wq4.vh4;

/* loaded from: classes9.dex */
public final class j implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: d */
    public final /* synthetic */ MusicMainSeekBar f317529d;

    /* renamed from: e */
    public final /* synthetic */ h0 f317530e;

    /* renamed from: f */
    public final /* synthetic */ Drawable f317531f;

    public j(MusicMainSeekBar musicMainSeekBar, h0 h0Var, Drawable drawable) {
        this.f317529d = musicMainSeekBar;
        this.f317530e = h0Var;
        this.f317531f = drawable;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        if (z16) {
            g gVar = MusicMainSeekBar.f141999h;
            MusicMainSeekBar musicMainSeekBar = this.f317529d;
            musicMainSeekBar.a(i16);
            if (seekBar == null || musicMainSeekBar.f142001e == null) {
                return;
            }
            m2.j("MicroMsg.Mv.MvItemConvert", "onSeekBarChange " + seekBar.getProgress() + ' ' + seekBar.getMax(), null);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        MusicMainSeekBar musicMainSeekBar = this.f317529d;
        musicMainSeekBar.setSeeking(true);
        musicMainSeekBar.a(seekBar != null ? seekBar.getProgress() : 0);
        h hVar = musicMainSeekBar.f142001e;
        if (hVar != null) {
            z zVar = (z) hVar;
            b0 b0Var = zVar.f209823a;
            AppCompatActivity activity = b0Var.f209769e;
            kotlin.jvm.internal.o.g(activity, "activity");
            ((MusicMvSongInfoUIC) d05.z.f207384a.a(activity).a(MusicMvSongInfoUIC.class)).D3();
            vh4 vh4Var = (vh4) ((y80.e) ((z80.e) n0.c(z80.e.class))).ya(b0Var.f209769e, 7, vh4.class);
            if (vh4Var != null) {
                vh4Var.f412531n = 1;
            }
            zVar.f209824b.itemView.removeCallbacks(b0Var.f209771g);
        }
        if (seekBar == null) {
            return;
        }
        seekBar.setThumb((Drawable) this.f317530e.f292782d);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        MusicMainSeekBar musicMainSeekBar = this.f317529d;
        musicMainSeekBar.setSeeking(false);
        if (seekBar != null) {
            h hVar = musicMainSeekBar.f142001e;
            if (hVar != null) {
                int progress = seekBar.getProgress();
                int max = seekBar.getMax();
                z zVar = (z) hVar;
                m2.j("MicroMsg.Mv.MvItemConvert", "onSeekEnd, seekPosition:" + progress + ", max:" + max, null);
                iv0.m.h(progress);
                float duration = ((float) ca3.t.g().a().getDuration()) * (((float) progress) / ((float) max));
                h3 h3Var = zVar.f209824b;
                KeyEvent.Callback callbackFindViewById = h3Var.itemView.findViewById(R.id.k0o);
                d74.c cVar = callbackFindViewById instanceof d74.c ? (d74.c) callbackFindViewById : null;
                if (cVar != null) {
                    ((MultiMediaEffectVideoLayout) cVar).d(fi5.d.c(duration));
                }
                iv0.m.g();
                h3Var.itemView.postDelayed(zVar.f209823a.f209771g, 3000L);
            }
            seekBar.setThumb(this.f317531f);
        }
    }
}
