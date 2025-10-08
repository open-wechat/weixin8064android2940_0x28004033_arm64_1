package xu4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Set;

/* loaded from: classes10.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f427831d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f427832e;

    public m(f fVar, Runnable runnable) {
        this.f427831d = fVar;
        this.f427832e = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (f.class) {
            Set set = f.f427797f;
            if (!set.contains(this.f427831d.j())) {
                set.add(this.f427831d.j());
                m2.j("MicroMsg.MMDataBase", "executeTaskSilently", null);
                this.f427832e.run();
            }
        }
    }
}
