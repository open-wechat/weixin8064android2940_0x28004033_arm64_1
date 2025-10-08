package d74;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.tencent.mm.plugin.thumbplayer.view.MMTPVideoLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ MMTPVideoLayout f208630d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(MMTPVideoLayout mMTPVideoLayout) {
        super(1);
        this.f208630d = mMTPVideoLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        r64.a aVar;
        r64.a aVar2;
        SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
        MMTPVideoLayout mMTPVideoLayout = this.f208630d;
        String str = mMTPVideoLayout.f164548d;
        StringBuilder sb6 = new StringBuilder("recreatePlayerSurface createVideoTexture finished surface:");
        sb6.append(surfaceTexture != null ? surfaceTexture.hashCode() : 0);
        m2.j(str, sb6.toString(), null);
        mMTPVideoLayout.f164554m = surfaceTexture;
        mMTPVideoLayout.f164555n = new Surface(mMTPVideoLayout.f164554m);
        StringBuilder sb7 = new StringBuilder("recreatePlayerSurface create playerSurface finished surface:");
        Surface surface = mMTPVideoLayout.f164555n;
        sb7.append(surface != null ? surface.hashCode() : 0);
        String string = sb7.toString();
        String str2 = mMTPVideoLayout.f164548d;
        m2.j(str2, string, null);
        y64.b player = mMTPVideoLayout.getPlayer();
        int i16 = (player == null || (aVar2 = ((y64.v) player).f432461d) == null) ? 0 : aVar2.f342886v;
        y64.b player2 = mMTPVideoLayout.getPlayer();
        int i17 = (player2 == null || (aVar = ((y64.v) player2).f432461d) == null) ? 0 : aVar.f342887w;
        SurfaceTexture surfaceTexture2 = mMTPVideoLayout.f164554m;
        if (surfaceTexture2 != null) {
            surfaceTexture2.setDefaultBufferSize(i16, i17);
        }
        m2.j(str2, "recreatePlayerSurface defaultBufferSize:[" + i16 + ',' + i17 + ']', null);
        y64.b player3 = mMTPVideoLayout.getPlayer();
        if (player3 != null) {
            y64.b.f(player3, mMTPVideoLayout.f164555n, false, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
