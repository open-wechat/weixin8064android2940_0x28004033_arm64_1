package d74;

import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerSurfaceView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y64.c f208603d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ThumbPlayerSurfaceView f208604e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(y64.c cVar, ThumbPlayerSurfaceView thumbPlayerSurfaceView) {
        super(0);
        this.f208603d = cVar;
        this.f208604e = thumbPlayerSurfaceView;
    }

    @Override // di5.a
    public Object invoke() {
        this.f208603d.release();
        m2.j(this.f208604e.f164580d, "Player instance has been released", null);
        return oh5.f0.f319900a;
    }
}
