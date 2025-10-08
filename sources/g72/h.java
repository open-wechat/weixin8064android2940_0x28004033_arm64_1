package g72;

import android.widget.SeekBar;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;

/* loaded from: classes9.dex */
public final class h implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: d */
    public final /* synthetic */ w f236552d;

    public h(w wVar) {
        this.f236552d = wVar;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        w wVar = this.f236552d;
        i2 i2Var = ((ae2.e) wVar.H.a(ae2.e.class)).f2600h;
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
