package nr2;

import java.util.Map;

/* loaded from: classes14.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f313433d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f313434e;

    public d0(q0 q0Var, Map map) {
        this.f313434e = q0Var;
        this.f313433d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f313434e.f313493i.success(this.f313433d);
    }
}
