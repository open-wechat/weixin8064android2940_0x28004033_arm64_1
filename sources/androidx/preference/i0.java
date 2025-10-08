package androidx.preference;

import android.view.KeyEvent;
import android.view.View;
import android.widget.SeekBar;

/* loaded from: classes12.dex */
public class i0 implements View.OnKeyListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SeekBarPreference f7505d;

    public i0(SeekBarPreference seekBarPreference) {
        this.f7505d = seekBarPreference;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i16, KeyEvent keyEvent) {
        SeekBar seekBar;
        if (keyEvent.getAction() != 0) {
            return false;
        }
        SeekBarPreference seekBarPreference = this.f7505d;
        if ((!seekBarPreference.Y && (i16 == 21 || i16 == 22)) || i16 == 23 || i16 == 66 || (seekBar = seekBarPreference.W) == null) {
            return false;
        }
        return seekBar.onKeyDown(i16, keyEvent);
    }
}
