package af;

import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b0 f2834d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(b0 b0Var) {
        super(0);
        this.f2834d = b0Var;
    }

    @Override // di5.a
    public Object invoke() {
        b0 b0Var = this.f2834d;
        String str = b0Var.f2770a;
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a(str, 5);
        StringBuilder sb6 = new StringBuilder("Thread ");
        String str2 = b0Var.f2770a;
        sb6.append(str2);
        sb6.append(" created");
        m2.j("MicroMsg.SameLayerPluginHandlerThreadProvider", sb6.toString(), null);
        handlerThreadA.start();
        m2.j("MicroMsg.SameLayerPluginHandlerThreadProvider", "Thread " + str2 + " started", null);
        b0Var.f2772c = handlerThreadA;
        return new Handler(handlerThreadA.getLooper());
    }
}
