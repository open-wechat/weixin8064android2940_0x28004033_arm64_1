package s72;

/* loaded from: classes2.dex */
public final class e5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f352911d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5(int i16) {
        super(0);
        this.f352911d = i16;
    }

    @Override // di5.a
    public Object invoke() {
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.FINDER_LIVE_FEED_LONG_PRESS_LAST_SHOW_CNT_INT_SYNC, Integer.valueOf(this.f352911d + 1));
        return oh5.f0.f319900a;
    }
}
