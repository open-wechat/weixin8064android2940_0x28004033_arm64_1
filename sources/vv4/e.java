package vv4;

import com.tencent.mm.transvoice.ui.SoundWaveView;
import java.util.List;

/* loaded from: classes7.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ List f386981d;

    /* renamed from: e */
    public final /* synthetic */ int f386982e;

    /* renamed from: f */
    public final /* synthetic */ float f386983f;

    public e(SoundWaveView soundWaveView, List list, int i16, float f16) {
        this.f386981d = list;
        this.f386982e = i16;
        this.f386983f = f16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f386981d.set(this.f386982e, Float.valueOf(this.f386983f));
    }
}
