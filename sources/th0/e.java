package th0;

import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;
import oh5.f0;
import ri0.m0;

/* loaded from: classes3.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f364379d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(q qVar, long j16) {
        super(1);
        this.f364379d = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        m0.a(this.f364379d.f221499r, surfaceTexture, false, 2, null);
        boolean z16 = x8.f182599a;
        SystemClock.elapsedRealtime();
        return f0.f319900a;
    }
}
