package w63;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f389256d;

    public i0(j0 j0Var, String str) {
        this.f389256d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            w6.h(this.f389256d);
        } catch (Exception e16) {
            m2.e("MicroMsg.MMSightFFMpegRecorder", "stop, delete old file error: %s", e16.getMessage());
        }
    }
}
