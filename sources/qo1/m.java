package qo1;

import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;

/* loaded from: classes10.dex */
public final class m extends q implements di5.a {

    /* renamed from: d */
    public static final m f338377d = new m();

    public m() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("MTRHandlerThreadDispatcher-");
        int i16 = n.f338378g;
        n.f338378g = i16 + 1;
        sb6.append(i16);
        String string = sb6.toString();
        int i17 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a(string, -16);
        handlerThreadA.start();
        m2.j("MicroMsg.MTR.MTRHandlerThreadDispatcher", "worker thread start", null);
        return handlerThreadA;
    }
}
