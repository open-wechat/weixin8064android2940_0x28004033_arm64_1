package com.tencent.mm.plugin.fts;

import com.tencent.mm.sdk.platformtools.q3;
import java.lang.ref.WeakReference;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class g extends fs2.c implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final fs2.t f129209n;

    /* renamed from: o, reason: collision with root package name */
    public final WeakReference f129210o;

    public g(int i16, fs2.t tVar) {
        this.f129209n = tVar;
        this.f129210o = new WeakReference(tVar.f233121m);
        tVar.f233121m = null;
    }

    @Override // fs2.c
    public int getPriority() {
        return 0;
    }

    @Override // fs2.c
    public boolean i() {
        fs2.t tVar = this.f129209n;
        fs2.u uVar = new fs2.u(tVar);
        uVar.f233127b = this;
        uVar.f233128c = -2;
        uVar.f233130e = new LinkedList();
        uVar.f233129d = fs2.q.b(tVar.f233111c, false);
        q3 q3Var = tVar.f233122n;
        if (q3Var != null) {
            q3Var.post(new f(this, uVar));
            return true;
        }
        es2.x xVar = (es2.x) this.f129210o.get();
        if (xVar == null) {
            return true;
        }
        xVar.H0(uVar);
        return true;
    }

    @Override // fs2.c
    public int k() {
        return -1;
    }

    @Override // fs2.c
    public boolean m() {
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            i();
        } catch (Exception unused) {
        }
    }
}
