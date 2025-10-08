package v52;

import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;

/* loaded from: classes3.dex */
public final class o4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f378601d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveViewCallback f378602e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(boolean z16, FinderLiveViewCallback finderLiveViewCallback) {
        super(0);
        this.f378601d = z16;
        this.f378602e = finderLiveViewCallback;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveViewCallback finderLiveViewCallback = this.f378602e;
        boolean z16 = this.f378601d;
        if (z16) {
            int i16 = finderLiveViewCallback.f105655t.f378680f;
            if (i16 != 0) {
                FinderLiveViewCallback.a(finderLiveViewCallback, i16 - 1, z16);
            }
        } else {
            FinderLiveViewCallback.a(finderLiveViewCallback, finderLiveViewCallback.f105655t.f378680f + 1, z16);
        }
        return oh5.f0.f319900a;
    }
}
