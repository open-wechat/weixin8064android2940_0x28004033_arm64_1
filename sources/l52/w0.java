package l52;

import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;

/* loaded from: classes9.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderThumbPlayerProxy f296009d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(FinderThumbPlayerProxy finderThumbPlayerProxy) {
        super(0);
        this.f296009d = finderThumbPlayerProxy;
    }

    @Override // di5.a
    public Object invoke() {
        this.f296009d.pause();
        return oh5.f0.f319900a;
    }
}
