package uz0;

import android.net.ConnectivityManager;
import android.net.Network;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.h0;

/* loaded from: classes11.dex */
public final class i extends ConnectivityManager.NetworkCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h0 f376969a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ReentrantLock f376970b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Condition f376971c;

    public i(h0 h0Var, ReentrantLock reentrantLock, Condition condition) {
        this.f376969a = h0Var;
        this.f376970b = reentrantLock;
        this.f376971c = condition;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        kotlin.jvm.internal.o.g(network, "network");
        m2.e("MicroMsg.GateWayRegHelper", "onAvailable", null);
        this.f376969a.f292782d = network;
        n nVar = n.f376999a;
        ReentrantLock reentrantLock = this.f376970b;
        reentrantLock.lock();
        this.f376971c.signal();
        reentrantLock.unlock();
    }
}
