package c81;

import java.util.Map;

/* loaded from: classes6.dex */
public class v1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f20804d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h2 f20805e;

    public v1(h2 h2Var, Map map) {
        this.f20805e = h2Var;
        this.f20804d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f20805e.f20709e;
        if (mVar != null) {
            mVar.q0(this.f20804d);
        }
    }
}
