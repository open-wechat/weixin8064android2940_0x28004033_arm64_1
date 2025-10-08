package nr2;

import java.util.Map;

/* loaded from: classes14.dex */
public class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f313426d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f313427e;

    public a0(q0 q0Var, Map map) {
        this.f313427e = q0Var;
        this.f313426d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f313427e.f313493i.success(this.f313426d);
    }
}
