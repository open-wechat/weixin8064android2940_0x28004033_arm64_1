package nr2;

import java.util.Map;

/* loaded from: classes14.dex */
public class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f313479d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f313480e;

    public o0(q0 q0Var, Map map) {
        this.f313480e = q0Var;
        this.f313479d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f313480e.f313493i.success(this.f313479d);
    }
}
