package d74;

import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.Surface;
import com.tencent.mm.plugin.thumbplayer.view.MMMvVideoLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMMvVideoLayout f208611d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y64.v f208612e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f208613f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(MMMvVideoLayout mMMvVideoLayout, y64.v vVar, long j16) {
        super(1);
        this.f208611d = mMMvVideoLayout;
        this.f208612e = vVar;
        this.f208613f = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        r64.a aVar;
        r64.a aVar2;
        SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
        MMMvVideoLayout mMMvVideoLayout = this.f208611d;
        String str = mMMvVideoLayout.f164517d;
        StringBuilder sb6 = new StringBuilder("recreatePlayerSurface create surface finished:");
        sb6.append(surfaceTexture != null ? surfaceTexture.hashCode() : 0);
        m2.j(str, sb6.toString(), null);
        mMMvVideoLayout.f164529s = surfaceTexture;
        y64.v vVar = this.f208612e;
        int i16 = (vVar == null || (aVar2 = vVar.f432461d) == null) ? 0 : aVar2.f342886v;
        int i17 = (vVar == null || (aVar = vVar.f432461d) == null) ? 0 : aVar.f342887w;
        String str2 = mMMvVideoLayout.f164517d;
        m2.j(str2, "recreatePlayerSurface defaultBufferSize:[" + i16 + ',' + i17 + ']', null);
        SurfaceTexture surfaceTexture2 = mMMvVideoLayout.f164529s;
        if (surfaceTexture2 != null) {
            surfaceTexture2.setDefaultBufferSize(i16, i17);
        }
        mMMvVideoLayout.f164530t = new Surface(mMMvVideoLayout.f164529s);
        StringBuilder sb7 = new StringBuilder("recreatePlayerSurface create playerSurface:");
        Surface surface = mMMvVideoLayout.f164530t;
        sb7.append(surface != null ? surface.hashCode() : 0);
        sb7.append(", cost:");
        boolean z16 = x8.f182599a;
        sb7.append(SystemClock.elapsedRealtime() - this.f208613f);
        m2.j(str2, sb7.toString(), null);
        if (vVar != null) {
            y64.b.f(vVar, mMMvVideoLayout.f164530t, false, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
