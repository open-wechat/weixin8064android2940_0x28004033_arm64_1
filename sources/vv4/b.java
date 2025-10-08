package vv4;

import com.tencent.mm.transvoice.ui.SoundWaveView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f386974d;

    /* renamed from: e */
    public final /* synthetic */ SoundWaveView f386975e;

    public b(SoundWaveView soundWaveView, int i16) {
        this.f386975e = soundWaveView;
        this.f386974d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SoundWaveView soundWaveView = this.f386975e;
        ArrayList arrayList = soundWaveView.f184849f;
        soundWaveView.g(((Integer) arrayList.get(r2)).intValue(), (List) ((ArrayList) soundWaveView.f184853m).get(this.f386974d));
    }
}
