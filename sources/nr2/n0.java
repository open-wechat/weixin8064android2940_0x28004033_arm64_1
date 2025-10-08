package nr2;

import java.util.Map;

/* loaded from: classes14.dex */
public class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f313474d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f313475e;

    public n0(q0 q0Var, Map map) {
        this.f313475e = q0Var;
        this.f313474d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f313475e.f313493i.success(this.f313474d);
    }
}
