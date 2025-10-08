package nr2;

import java.util.Map;

/* loaded from: classes14.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f313428d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f313429e;

    public b0(q0 q0Var, Map map) {
        this.f313429e = q0Var;
        this.f313428d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f313429e.f313493i.success(this.f313428d);
    }
}
