package nr2;

import java.util.Map;

/* loaded from: classes14.dex */
public class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f313471d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f313472e;

    public m0(q0 q0Var, Map map) {
        this.f313472e = q0Var;
        this.f313471d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f313472e.f313493i.success(this.f313471d);
    }
}
