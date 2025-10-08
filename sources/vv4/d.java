package vv4;

import com.tencent.mm.transvoice.ui.SoundWaveView;
import java.util.List;

/* loaded from: classes7.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ List f386978d;

    /* renamed from: e */
    public final /* synthetic */ int f386979e;

    /* renamed from: f */
    public final /* synthetic */ float f386980f;

    public d(SoundWaveView soundWaveView, List list, int i16, float f16) {
        this.f386978d = list;
        this.f386979e = i16;
        this.f386980f = f16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f386978d.set(this.f386979e, Float.valueOf(this.f386980f));
    }
}
