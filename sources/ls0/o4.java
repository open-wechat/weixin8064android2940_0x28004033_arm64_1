package ls0;

import android.os.Handler;
import android.os.Looper;
import com.tencent.maas.MJMaasCore;

/* loaded from: classes4.dex */
public final class o4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final o4 f299884d = new o4();

    public o4() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "get maasCore " + Thread.currentThread().getName(), null);
        return new MJMaasCore(new Handler(Looper.getMainLooper()));
    }
}
