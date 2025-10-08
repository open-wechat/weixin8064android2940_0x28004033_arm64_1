package dq2;

import bv4.n0;

/* loaded from: classes10.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f215499d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f215500e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x f215501f;

    public w(x xVar, String str, int i16) {
        this.f215501f = xVar;
        this.f215499d = str;
        this.f215500e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        x xVar = this.f215501f;
        xVar.P0(new Object[0]);
        z00.q qVarB = xVar.b();
        v vVar = new v(this);
        ((z00.i) ((z00.k) n0.c(z00.k.class))).getClass();
        ((e14.m) qVarB).b(vVar, true, 1, new eq2.c(this.f215499d, this.f215500e), 0);
    }
}
