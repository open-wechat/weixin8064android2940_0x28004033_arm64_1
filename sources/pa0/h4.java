package pa0;

import com.tencent.pigeon.ting.TingLaterListenChannel;
import gf5.kb0;

/* loaded from: classes9.dex */
public final class h4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ kb0 f325976d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(kb0 kb0Var) {
        super(0);
        this.f325976d = kb0Var;
    }

    @Override // di5.a
    public Object invoke() {
        TingLaterListenChannel tingLaterListenChannel = f74.v2.f227046r;
        if (tingLaterListenChannel != null) {
            byte[] byteArray = this.f325976d.toByteArray();
            kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
            tingLaterListenChannel.addLaterListen(byteArray, g4.f325968d);
        }
        return oh5.f0.f319900a;
    }
}
