package vv4;

import android.animation.AnimatorSet;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.transvoice.ui.SoundWaveView;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SoundWaveView f386973d;

    public a(SoundWaveView soundWaveView) {
        this.f386973d = soundWaveView;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.NewTrans2Txt.SoundWaveView", "active waiting!!!", null);
        i iVar = i.WAITING;
        SoundWaveView soundWaveView = this.f386973d;
        soundWaveView.f184848e = iVar;
        soundWaveView.C = -1;
        soundWaveView.f();
        Iterator it = soundWaveView.f184851h.iterator();
        while (it.hasNext()) {
            ((AnimatorSet) it.next()).end();
        }
        Iterator it5 = soundWaveView.f184851h.iterator();
        while (it5.hasNext()) {
            ((AnimatorSet) it5.next()).start();
        }
    }
}
