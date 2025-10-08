package ek2;

import android.os.Vibrator;
import android.widget.SeekBar;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.replay.widget.FinderLiveReplaySeekbar;
import java.util.ArrayList;
import java.util.Iterator;
import xj2.k1;

/* loaded from: classes3.dex */
public final class u implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveReplaySeekbar f221935d;

    public u(FinderLiveReplaySeekbar finderLiveReplaySeekbar) {
        this.f221935d = finderLiveReplaySeekbar;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        Vibrator vibrator;
        kotlin.jvm.internal.o.g(seekBar, "seekBar");
        FinderLiveReplaySeekbar finderLiveReplaySeekbar = this.f221935d;
        String str = finderLiveReplaySeekbar.f118024d;
        if (finderLiveReplaySeekbar.isDragging) {
            tb2.e eVar = k1.f424159r.a().f424164c;
            float fF3 = eVar != null ? ((dk2.j) eVar.a(dk2.j.class)).F3() : -1;
            int max = (int) ((finderLiveReplaySeekbar.f118036s / finderLiveReplaySeekbar.getMax()) * fF3);
            int progress = (int) ((finderLiveReplaySeekbar.getProgress() / finderLiveReplaySeekbar.getMax()) * fF3);
            Iterator it = ((ArrayList) finderLiveReplaySeekbar.fragmentItems).iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                vibrator = finderLiveReplaySeekbar.f118035r;
                if (!zHasNext) {
                    break;
                }
                int integer = ((v) it.next()).f221937b.getInteger(0);
                if (progress == integer || ((max < integer && progress > integer) || (max > integer && progress < integer))) {
                    vibrator.vibrate(50L);
                }
            }
            finderLiveReplaySeekbar.f118036s = finderLiveReplaySeekbar.getProgress();
            if (finderLiveReplaySeekbar.getProgress() == 0 || finderLiveReplaySeekbar.getProgress() == finderLiveReplaySeekbar.getMax()) {
                vibrator.vibrate(50L);
            }
        }
        Iterator it5 = finderLiveReplaySeekbar.f118033p.iterator();
        while (it5.hasNext()) {
            ((SeekBar.OnSeekBarChangeListener) it5.next()).onProgressChanged(seekBar, i16, z16);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        kotlin.jvm.internal.o.g(seekBar, "seekBar");
        FinderLiveReplaySeekbar finderLiveReplaySeekbar = this.f221935d;
        finderLiveReplaySeekbar.setThumb(finderLiveReplaySeekbar.getContext().getDrawable(R.drawable.axf));
        Iterator it = finderLiveReplaySeekbar.f118033p.iterator();
        while (it.hasNext()) {
            ((SeekBar.OnSeekBarChangeListener) it.next()).onStartTrackingTouch(seekBar);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        kotlin.jvm.internal.o.g(seekBar, "seekBar");
        FinderLiveReplaySeekbar finderLiveReplaySeekbar = this.f221935d;
        finderLiveReplaySeekbar.setThumb(finderLiveReplaySeekbar.getContext().getDrawable(R.drawable.f38940b92));
        Iterator it = finderLiveReplaySeekbar.f118033p.iterator();
        while (it.hasNext()) {
            ((SeekBar.OnSeekBarChangeListener) it.next()).onStopTrackingTouch(seekBar);
        }
    }
}
