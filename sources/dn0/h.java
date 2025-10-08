package dn0;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes8.dex */
public final class h extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f215036d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f215037e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f215038f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, long j16, di5.l lVar) {
        super(1);
        this.f215036d = jVar;
        this.f215037e = j16;
        this.f215038f = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap it = (Bitmap) obj;
        kotlin.jvm.internal.o.g(it, "it");
        int iF = this.f215036d.f215043b.f();
        long j16 = this.f215037e;
        if (iF == 0) {
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
            m2.j("MicroMsg.Camera2ProcessIDKeyStat", "markCaptureUseImageCostTimesBack " + jElapsedRealtime, null);
            g0.INSTANCE.B(1099L, 25L, jElapsedRealtime);
        } else {
            boolean z17 = x8.f182599a;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - j16;
            m2.j("MicroMsg.Camera2ProcessIDKeyStat", "markCaptureUseImageCostTimesFront " + jElapsedRealtime2, null);
            g0.INSTANCE.B(1099L, 24L, jElapsedRealtime2);
        }
        m2.j("MicroMsg.CameraPreviewContainer", "take photo use image frame cost1 " + (SystemClock.elapsedRealtime() - j16), null);
        this.f215038f.invoke(it);
        return f0.f319900a;
    }
}
