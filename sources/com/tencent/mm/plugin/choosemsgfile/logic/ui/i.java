package com.tencent.mm.plugin.choosemsgfile.logic.ui;

import com.tencent.mm.plugin.choosemsgfile.ui.f0;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f90156d;

    public i(j jVar) {
        this.f90156d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = this.f90156d;
        l lVar = jVar.f90159f;
        f0 f0Var = lVar.f90147b;
        if (f0Var != null) {
            f0Var.A(jVar.f90158e, ((ArrayList) lVar.f90164e).size());
        }
    }
}
