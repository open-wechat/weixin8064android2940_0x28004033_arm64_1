package com.tencent.mm.legacy.app;

import java.io.File;

/* loaded from: classes11.dex */
public class s0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t0 f64521d;

    public s0(t0 t0Var) {
        this.f64521d = t0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        File file = new File(vj0.b.e0(), "/MicroMsg/WeiXin/");
        File file2 = new File(vj0.b.e0(), "/MicroMsg/WeChat/");
        File file3 = new File(vj0.b.a0());
        boolean zExists = file.exists();
        t0 t0Var = this.f64521d;
        if (zExists) {
            t0.a(t0Var, file, file3);
            if (!file3.exists()) {
                t0.c(t0Var, z41.u.CTRL_INDEX, 170, 174, 1);
            } else if (file.exists()) {
                t0.c(t0Var, z41.u.CTRL_INDEX, 170, e41.t.CTRL_INDEX, 1);
            } else {
                t0.c(t0Var, z41.u.CTRL_INDEX, 170, 172, 1);
            }
        }
        if (file2.exists()) {
            t0.a(t0Var, file2, file3);
            if (!file3.exists()) {
                t0.c(t0Var, z41.u.CTRL_INDEX, 171, 177, 1);
            } else if (file2.exists()) {
                t0.c(t0Var, z41.u.CTRL_INDEX, 171, 176, 1);
            } else {
                t0.c(t0Var, z41.u.CTRL_INDEX, 171, 175, 1);
            }
        }
    }
}
