package kn0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes3.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f291687d;

    public q(s sVar, String str) {
        this.f291687d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            w6.h(this.f291687d);
        } catch (Exception e16) {
            m2.e("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] stop, delete old file error: %s", e16.getMessage());
        }
    }
}
