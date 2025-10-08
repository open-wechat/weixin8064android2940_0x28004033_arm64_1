package d74;

import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerVideoView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y64.c f208583d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ThumbPlayerVideoView f208584e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(y64.c cVar, ThumbPlayerVideoView thumbPlayerVideoView) {
        super(0);
        this.f208583d = cVar;
        this.f208584e = thumbPlayerVideoView;
    }

    @Override // di5.a
    public Object invoke() {
        this.f208583d.release();
        m2.j(this.f208584e.f164601h, "Player instance has been released", null);
        return oh5.f0.f319900a;
    }
}
