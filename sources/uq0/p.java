package uq0;

import android.widget.SeekBar;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.MJTextSeekBar;
import di5.l;

/* loaded from: classes7.dex */
public final class p implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MJTextSeekBar f374774d;

    public p(MJTextSeekBar mJTextSeekBar) {
        this.f374774d = mJTextSeekBar;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        String strValueOf;
        float f16 = i16;
        int i17 = MJTextSeekBar.D;
        MJTextSeekBar mJTextSeekBar = this.f374774d;
        l lVar = mJTextSeekBar.customText;
        if (lVar == null || (strValueOf = (String) lVar.invoke(Float.valueOf(f16))) == null) {
            strValueOf = String.valueOf((int) f16);
        }
        mJTextSeekBar.f65318w.setText(strValueOf);
        if (z16) {
            mJTextSeekBar.A(f16);
        }
        SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = mJTextSeekBar.getOnSeekBarChangeListener();
        if (onSeekBarChangeListener != null) {
            onSeekBarChangeListener.onProgressChanged(seekBar, i16, z16);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.f374774d.getOnSeekBarChangeListener();
        if (onSeekBarChangeListener != null) {
            onSeekBarChangeListener.onStartTrackingTouch(seekBar);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.f374774d.getOnSeekBarChangeListener();
        if (onSeekBarChangeListener != null) {
            onSeekBarChangeListener.onStopTrackingTouch(seekBar);
        }
    }
}
