package pa0;

import com.tencent.pigeon.ting.TingLaterListenChannel;

/* loaded from: classes9.dex */
public final class l4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f326020d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4(String str) {
        super(0);
        this.f326020d = str;
    }

    @Override // di5.a
    public Object invoke() {
        TingLaterListenChannel tingLaterListenChannel = f74.v2.f227046r;
        if (tingLaterListenChannel != null) {
            tingLaterListenChannel.refreshListRepo(this.f326020d, k4.f326009d);
        }
        return oh5.f0.f319900a;
    }
}
