package uh3;

import android.util.Range;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes5.dex */
public final class c0 implements ui3.t {
    @Override // ui3.t
    public void a(int i16, Range zoomRange) {
        kotlin.jvm.internal.o.g(zoomRange, "zoomRange");
        m2.j("MicroMsg.CameraTestActivity", "onOpenFinish >> " + i16 + ' ' + zoomRange, null);
    }
}
