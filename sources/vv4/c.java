package vv4;

import com.tencent.mm.transvoice.ui.SoundWaveView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f386976d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SoundWaveView f386977e;

    public c(SoundWaveView soundWaveView, int i16) {
        this.f386977e = soundWaveView;
        this.f386976d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SoundWaveView soundWaveView = this.f386977e;
        ArrayList arrayList = soundWaveView.f184849f;
        soundWaveView.g(((Integer) arrayList.get(r2)).intValue(), (List) ((ArrayList) soundWaveView.f184853m).get(this.f386976d));
    }
}
