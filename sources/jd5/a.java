package jd5;

import android.content.Context;
import ld5.d;
import qd5.h;
import qd5.m;
import qd5.m0;

/* loaded from: classes10.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f279547d;

    /* renamed from: e */
    public final /* synthetic */ h f279548e;

    /* renamed from: f */
    public final /* synthetic */ ld5.b f279549f;

    public a(Context context, h hVar, ld5.b bVar) {
        this.f279547d = context;
        this.f279548e = hVar;
        this.f279549f = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m0 m0Var = new m0(this.f279547d, this.f279548e);
        m0Var.f335722a = this.f279549f;
        if (m.c().a(m0Var, new d())) {
            return;
        }
        gd5.h.b("Soter.SoterWrapperApi", "soter: add init task failed.", new Object[0]);
    }
}
