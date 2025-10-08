package w63;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f389321d;

    public t0(w0 w0Var, String str) {
        this.f389321d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            w6.h(this.f389321d);
        } catch (Exception e16) {
            m2.e("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "stop, delete old file error: %s", e16.getMessage());
        }
    }
}
