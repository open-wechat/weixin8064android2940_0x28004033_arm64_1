package nr2;

import java.util.Map;

/* loaded from: classes14.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f313437d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f313438e;

    public e0(q0 q0Var, Map map) {
        this.f313438e = q0Var;
        this.f313437d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f313438e.f313493i.success(this.f313437d);
    }
}
