package xr2;

import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes4.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final h0 f427245d = new h0();

    public h0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("ForceNotifyService", 5);
        handlerThreadA.start();
        return new q3(handlerThreadA.getLooper());
    }
}
