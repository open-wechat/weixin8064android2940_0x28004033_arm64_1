package oi3;

import android.widget.SeekBar;
import android.widget.TextView;
import com.tencent.mm.plugin.recordvideo.plugin.filter.PhotoFilterPlugin;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class b implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: d */
    public final /* synthetic */ PhotoFilterPlugin f319979d;

    public b(PhotoFilterPlugin photoFilterPlugin) {
        this.f319979d = photoFilterPlugin;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        PhotoFilterPlugin photoFilterPlugin = this.f319979d;
        photoFilterPlugin.getTAG();
        TextView progressDescTv = photoFilterPlugin.getProgressDescTv();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i16);
        sb6.append('%');
        progressDescTv.setText(sb6.toString());
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        PhotoFilterPlugin photoFilterPlugin = this.f319979d;
        int lastSelectedIndex = photoFilterPlugin.getLastSelectedIndex();
        o.d(seekBar);
        PhotoFilterPlugin.a(photoFilterPlugin, lastSelectedIndex, seekBar.getProgress() / 100.0f);
    }
}
