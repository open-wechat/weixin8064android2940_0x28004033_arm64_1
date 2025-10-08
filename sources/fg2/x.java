package fg2;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import sf2.f1;
import wq4.dy3;
import wq4.jp1;
import wq4.u52;

/* loaded from: classes3.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dc5.f f229190d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xh0.w f229191e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i0 f229192f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ dy3 f229193g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f229194h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f1 f229195i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f229196m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ View f229197n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(dc5.f fVar, xh0.w wVar, i0 i0Var, dy3 dy3Var, kotlin.jvm.internal.h0 h0Var, f1 f1Var, int i16, View view) {
        super(0);
        this.f229190d = fVar;
        this.f229191e = wVar;
        this.f229192f = i0Var;
        this.f229193g = dy3Var;
        this.f229194h = h0Var;
        this.f229195i = f1Var;
        this.f229196m = i16;
        this.f229197n = view;
    }

    @Override // di5.a
    public Object invoke() {
        i0 i0Var = this.f229192f;
        f1 f1Var = this.f229195i;
        int i16 = this.f229196m;
        View view = this.f229197n;
        dc5.f fVar = this.f229190d;
        w wVar = new w(i0Var, f1Var, i16, view, fVar);
        fVar.setMute(true);
        dc5.f.K(this.f229190d, wVar, null, null, null, 14, null);
        i0 i0Var2 = this.f229192f;
        ((xh0.t) this.f229191e).G(i0Var2.f229081j, i0Var2.f229082k);
        m2.j(i0Var2.t(), "checkCustomAutoPlay view:" + this.f229190d + ",previewTimeLimit:" + this.f229193g.getInteger(2), null);
        l62.k kVar = (l62.k) this.f229194h.f292782d;
        if (kVar != null) {
            jp1 liveInfo = this.f229195i.getFeedObject().getFeedObject().getLiveInfo();
            kVar.c(liveInfo != null ? (u52) liveInfo.getCustom(27) : null);
        }
        m2.j(i0Var2.t(), "checkCustomAutoPlay pos:" + this.f229196m + " startCountDown!", null);
        return oh5.f0.f319900a;
    }
}
