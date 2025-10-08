package h74;

import com.tencent.unit_rc.BaseObject;
import ho4.j0;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import ph5.n0;
import urgen.ur_0025.UR_AFAF;

/* loaded from: classes12.dex */
public final class b extends BaseObject implements b94.k {

    /* renamed from: d, reason: collision with root package name */
    public j0 f259680d;

    /* renamed from: e, reason: collision with root package name */
    public final Set f259681e = new LinkedHashSet();

    /* renamed from: f, reason: collision with root package name */
    public final ReentrantLock f259682f = new ReentrantLock();

    public static final void g0(b bVar, int i16, byte[] extraData) {
        ReentrantLock reentrantLock = bVar.f259682f;
        reentrantLock.lock();
        try {
            List<b94.l> listQ0 = n0.Q0(bVar.f259681e);
            reentrantLock.unlock();
            for (b94.l lVar : listQ0) {
                if (lVar != null) {
                    kotlin.jvm.internal.o.g(extraData, "extraData");
                    UR_AFAF.UR_A8E0(((b94.m) lVar).getCppPointer(), i16, extraData);
                }
            }
        } catch (Throwable th6) {
            reentrantLock.unlock();
            throw th6;
        }
    }
}
