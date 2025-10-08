package c81;

import java.util.Map;

/* loaded from: classes6.dex */
public class u1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f20793d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h2 f20794e;

    public u1(h2 h2Var, Map map) {
        this.f20794e = h2Var;
        this.f20793d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f20794e.f20709e;
        if (mVar != null) {
            mVar.p0(this.f20793d);
        }
    }
}
