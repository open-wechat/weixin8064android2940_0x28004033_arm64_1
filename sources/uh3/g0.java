package uh3;

import android.util.Size;
import com.tencent.mm.plugin.recordvideo.activity.TestActivity;
import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.y0;

/* loaded from: classes10.dex */
public final class g0 implements ui3.u {

    /* renamed from: a */
    public final /* synthetic */ TestActivity f373013a;

    public g0(TestActivity testActivity) {
        this.f373013a = testActivity;
    }

    @Override // ui3.u
    public void a(byte[] data) {
        kotlin.jvm.internal.o.g(data, "data");
    }

    @Override // ui3.u
    public void b(Size previewSize) {
        kotlin.jvm.internal.o.g(previewSize, "previewSize");
        m2.j("MicroMsg.CameraTestActivity", "onFirstFrameReady " + previewSize + ',', null);
        kotlinx.coroutines.l.d(y0.b(), null, null, new f0(this.f373013a, null), 3, null);
    }
}
