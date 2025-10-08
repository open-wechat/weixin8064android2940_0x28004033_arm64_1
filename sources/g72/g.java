package g72;

import android.widget.SeekBar;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;

/* loaded from: classes9.dex */
public final class g implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: d */
    public final /* synthetic */ w f236551d;

    public g(w wVar) {
        this.f236551d = wVar;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        w wVar = this.f236551d;
        i2 i2Var = ((ae2.e) wVar.H.a(ae2.e.class)).f2599g;
        wVar.getClass();
        ((g3) i2Var).i(Integer.valueOf(i16));
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }
}
