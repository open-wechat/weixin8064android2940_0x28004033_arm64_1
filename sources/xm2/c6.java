package xm2;

import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;

/* loaded from: classes9.dex */
public final class c6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderThumbPlayerProxy f424851d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(FinderThumbPlayerProxy finderThumbPlayerProxy) {
        super(0);
        this.f424851d = finderThumbPlayerProxy;
    }

    @Override // di5.a
    public Object invoke() {
        this.f424851d.stop();
        return oh5.f0.f319900a;
    }
}
