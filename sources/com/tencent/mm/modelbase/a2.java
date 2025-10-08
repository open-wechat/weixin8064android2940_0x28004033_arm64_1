package com.tencent.mm.modelbase;

import java.util.Iterator;
import java.util.Vector;

/* loaded from: classes4.dex */
public class a2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Vector f66481d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s1 f66482e;

    public a2(s1 s1Var, Vector vector) {
        this.f66482e = s1Var;
        this.f66481d = vector;
    }

    @Override // java.lang.Runnable
    public void run() {
        StringBuilder sb6 = new StringBuilder();
        Iterator it = this.f66481d.iterator();
        while (it.hasNext()) {
            sb6.append(((n1) it.next()).getType());
            sb6.append(";");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneQueue", "doSceneImp runningQueue Type:" + sb6.toString(), null);
        this.f66482e.f66686x = true;
    }
}
