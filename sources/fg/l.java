package fg;

import com.tencent.magicbrush.MBRuntime;
import com.tencent.magicbrush.handler.JsTouchEventHandler;

/* loaded from: classes8.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jg.b f228849d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f228850e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f228851f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f228852g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MBRuntime f228853h;

    public l(MBRuntime mBRuntime, jg.b bVar, long j16, int i16, int i17) {
        this.f228853h = mBRuntime;
        this.f228849d = bVar;
        this.f228850e = j16;
        this.f228851f = i16;
        this.f228852g = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f228853h.f30017a != 0) {
            MBRuntime mBRuntime = this.f228853h;
            mBRuntime.nativeNotifyTouchEvent(mBRuntime.f30017a, this.f228851f, this.f228852g, this.f228850e);
            return;
        }
        jg.b bVar = this.f228849d;
        long j16 = this.f228850e;
        JsTouchEventHandler jsTouchEventHandler = (JsTouchEventHandler) ((jg.d) bVar).f279776a.get();
        if (jsTouchEventHandler != null) {
            jsTouchEventHandler.nativeFreeTouchEvent(j16);
        }
    }
}
