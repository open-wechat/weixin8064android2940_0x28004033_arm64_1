package t5;

import com.tencent.wcdb.core.Database;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public abstract class s0 {

    /* renamed from: a, reason: collision with root package name */
    public UUID f361518a;

    /* renamed from: b, reason: collision with root package name */
    public c6.w f361519b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f361520c;

    public s0(Class cls) {
        HashSet hashSet = new HashSet();
        this.f361520c = hashSet;
        this.f361518a = UUID.randomUUID();
        this.f361519b = new c6.w(this.f361518a.toString(), cls.getName());
        hashSet.add(cls.getName());
        c();
    }

    public final t0 a() {
        t0 t0VarB = b();
        f fVar = this.f361519b.f19751j;
        boolean z16 = true;
        if (!(((HashSet) fVar.f361482h.f361486a).size() > 0) && !fVar.f361478d && !fVar.f361476b && !fVar.f361477c) {
            z16 = false;
        }
        c6.w wVar = this.f361519b;
        if (wVar.f19758q) {
            if (z16) {
                throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
            }
            if (wVar.f19748g > 0) {
                throw new IllegalArgumentException("Expedited jobs cannot be delayed");
            }
        }
        this.f361518a = UUID.randomUUID();
        c6.w wVar2 = new c6.w(this.f361519b);
        this.f361519b = wVar2;
        wVar2.f19742a = this.f361518a.toString();
        return t0VarB;
    }

    public abstract t0 b();

    public abstract s0 c();

    public s0 d(long j16, TimeUnit timeUnit) {
        this.f361519b.f19748g = timeUnit.toMillis(j16);
        if (Database.DictDefaultMatchValue - System.currentTimeMillis() > this.f361519b.f19748g) {
            return c();
        }
        throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
    }
}
