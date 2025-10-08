package nr2;

import java.util.Map;

/* loaded from: classes14.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f313431d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f313432e;

    public c0(q0 q0Var, Map map) {
        this.f313432e = q0Var;
        this.f313431d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f313432e.f313493i.success(this.f313431d);
    }
}
