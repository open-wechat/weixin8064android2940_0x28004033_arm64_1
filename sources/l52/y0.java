package l52;

import com.tencent.mm.plugin.finder.megavideo.ui.FinderMegaVideoMiniView;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import wq4.q04;

/* loaded from: classes13.dex */
public final class y0 extends ef2.d {

    /* renamed from: d, reason: collision with root package name */
    public boolean f296016d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p1 f296017e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f296018f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f296019g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f296020h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ FinderThumbPlayerProxy f296021i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(p1 p1Var, long j16, float f16, boolean z16, FinderThumbPlayerProxy finderThumbPlayerProxy, FinderMegaVideoMiniView finderMegaVideoMiniView) {
        super(finderMegaVideoMiniView);
        this.f296017e = p1Var;
        this.f296018f = j16;
        this.f296019g = f16;
        this.f296020h = z16;
        this.f296021i = finderThumbPlayerProxy;
        this.f296016d = true;
    }

    @Override // ef2.f, xm2.pa
    public void x(q04 q04Var) {
        if (this.f296016d) {
            ah0.v.V(new x0(this.f296017e, this.f296018f, this.f296019g, this.f296020h, this.f296021i));
            this.f296016d = false;
        }
    }
}
