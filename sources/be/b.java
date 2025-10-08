package be;

import fk.j1;
import fk.k1;
import java.util.ArrayList;
import kotlin.jvm.internal.f0;

/* loaded from: classes8.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f14675d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f14676e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j1 f14677f;

    public b(f0 f0Var, ArrayList arrayList, j1 j1Var) {
        this.f14675d = f0Var;
        this.f14676e = arrayList;
        this.f14677f = j1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j1 j1Var;
        f0 f0Var = this.f14675d;
        int i16 = f0Var.f292775d + 1;
        f0Var.f292775d = i16;
        if (i16 != this.f14676e.size() || (j1Var = this.f14677f) == null) {
            return;
        }
        j1Var.a("", new k1());
    }
}
