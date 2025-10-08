package w63;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f389320d;

    public t(u uVar) {
        this.f389320d = uVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        u uVar = this.f389320d;
        try {
            uVar.h();
            uVar.m();
        } catch (Exception e16) {
            m2.e("MicroMsg.MMSightAACMediaCodecRecorder", "delay to stop encoder error: %s", e16.getMessage());
        }
    }
}
