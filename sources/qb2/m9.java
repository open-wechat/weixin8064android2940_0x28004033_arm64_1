package qb2;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public final class m9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f334643d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p9 f334644e;

    public m9(int i16, p9 p9Var) {
        this.f334643d = i16;
        this.f334644e = p9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("stopPolling ");
        int i16 = this.f334643d;
        sb6.append(i16);
        sb6.append(' ');
        p9 p9Var = this.f334644e;
        sb6.append(p9Var.c());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLivePollingService", sb6.toString(), null);
        p9Var.f334789d.remove(i16);
        ((LinkedList) p9Var.f334791f).remove(Integer.valueOf(i16));
        ph5.h0.z(p9Var.f334786a, new l9(i16));
        p9Var.f334787b.remove(Integer.valueOf(i16));
        p9.b(p9Var);
    }
}
