package nr2;

import java.util.Map;

/* loaded from: classes14.dex */
public class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f313447d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f313448e;

    public f0(q0 q0Var, Map map) {
        this.f313448e = q0Var;
        this.f313447d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f313448e.f313493i.success(this.f313447d);
    }
}
