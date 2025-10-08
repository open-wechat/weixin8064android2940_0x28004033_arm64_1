package xm2;

import com.tencent.mm.plugin.finder.video.FinderLivePlayView;

/* loaded from: classes13.dex */
public final class k3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLivePlayView f425017d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f425018e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(FinderLivePlayView finderLivePlayView, boolean z16) {
        super(0);
        this.f425017d = finderLivePlayView;
        this.f425018e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLivePlayView finderLivePlayView = this.f425017d;
        boolean z16 = finderLivePlayView.H;
        boolean z17 = !this.f425018e;
        if (z16 != z17) {
            finderLivePlayView.H = z17;
            finderLivePlayView.V("decorateInVisible:" + finderLivePlayView.H);
            if (finderLivePlayView.f122831m) {
                finderLivePlayView.g(finderLivePlayView.f122839t, finderLivePlayView.f122840u);
            }
        }
        return oh5.f0.f319900a;
    }
}
