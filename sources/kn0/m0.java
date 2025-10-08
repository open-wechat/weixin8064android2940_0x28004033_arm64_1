package kn0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public class m0 implements de5.h {

    /* renamed from: d */
    public final /* synthetic */ String f291645d;

    public m0(n0 n0Var, String str) {
        this.f291645d = str;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "BigSightFFMpegRecorder_tagRotate_after_process";
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            w6.h(this.f291645d);
        } catch (Exception e16) {
            m2.e("MicroMsg.X264YUVMP4MuxRecorder", "stop, delete old file error: %s", e16.getMessage());
        }
    }
}
