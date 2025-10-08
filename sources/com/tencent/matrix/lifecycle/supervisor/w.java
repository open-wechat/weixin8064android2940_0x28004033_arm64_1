package com.tencent.matrix.lifecycle.supervisor;

/* loaded from: classes11.dex */
public final class w implements com.tencent.matrix.lifecycle.owners.y {
    public void a(String newScene, String origin) {
        kotlin.jvm.internal.o.g(newScene, "newScene");
        kotlin.jvm.internal.o.g(origin, "origin");
        d0 d0Var = d0.f34247k;
        vi.j.a(d0Var.b(), "onSceneChanged: " + origin + " -> " + newScene, new Object[0]);
        d0Var.getClass();
        j jVar = d0.f34242f;
        if (jVar != null) {
            String strB = d0Var.b();
            try {
                jVar.G2(newScene);
            } catch (Throwable th6) {
                vi.j.d(strB, th6, "", new Object[0]);
            }
        }
    }
}
