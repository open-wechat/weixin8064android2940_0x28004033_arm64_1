package xm2;

import com.tencent.mm.plugin.finder.video.FinderLivePlayView;

/* loaded from: classes13.dex */
public final class q3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLivePlayView f425125d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(FinderLivePlayView finderLivePlayView) {
        super(0);
        this.f425125d = finderLivePlayView;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("FinderLivePlayView, live url=");
        ha haVar = this.f425125d.f122832n;
        sb6.append(haVar != null ? haVar.f424935a : null);
        return sb6.toString();
    }
}
