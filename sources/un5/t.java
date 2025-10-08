package un5;

import com.tencent.wcdb.core.Database;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes14.dex */
public class t implements rn5.n {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f374495d;

    public t(u uVar) {
        this.f374495d = uVar;
    }

    @Override // rn5.n
    public void d(long j16) {
        long j17;
        long j18;
        if (j16 > 0) {
            u uVar = this.f374495d;
            AtomicLong atomicLong = uVar.f374503r;
            do {
                j17 = atomicLong.get();
                j18 = j17 + j16;
                if (j18 < 0) {
                    j18 = Database.DictDefaultMatchValue;
                }
            } while (!atomicLong.compareAndSet(j17, j18));
            uVar.j();
        }
    }
}
