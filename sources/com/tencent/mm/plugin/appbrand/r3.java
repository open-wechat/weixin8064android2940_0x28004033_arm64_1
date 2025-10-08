package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class r3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s3 f82670d;

    public r3(s3 s3Var) {
        this.f82670d = s3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f82670d.f83355a.f73817b.R || this.f82670d.f83355a.f73817b.q0()) {
            return;
        }
        Class[] clsArr = {rd1.b.class, rd1.l.class, qe1.t.class};
        for (int i16 = 0; i16 < 3; i16++) {
            this.f82670d.f83355a.f73817b.V().d(clsArr[i16]);
        }
    }
}
