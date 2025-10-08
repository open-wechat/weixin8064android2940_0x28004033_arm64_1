package ra5;

import com.tencent.mm.xeffect.effect.VLogEffectJNI;
import com.tencent.wcdb.core.Database;

/* loaded from: classes13.dex */
public abstract class y {

    /* renamed from: a, reason: collision with root package name */
    public long f343884a;

    /* renamed from: b, reason: collision with root package name */
    public j f343885b = new j(0, Database.DictDefaultMatchValue);

    /* renamed from: c, reason: collision with root package name */
    public final long f343886c;

    public y(long j16) {
        this.f343886c = j16;
    }

    public final long a() {
        return this.f343884a;
    }

    public final void b(long j16, long j17) {
        j jVar = new j(j16, j17);
        this.f343885b = jVar;
        VLogEffectJNI.INSTANCE.setEffectTime$renderlib_release(this.f343886c, jVar);
    }

    public abstract k c();

    public final void finalize() {
        VLogEffectJNI.INSTANCE.destroyEffect(this);
    }
}
