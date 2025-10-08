package s72;

/* loaded from: classes13.dex */
public final class u6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f353381d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x6 f353382e;

    public u6(int i16, x6 x6Var) {
        this.f353381d = i16;
        this.f353382e = x6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("stopPolling ");
        int i16 = this.f353381d;
        sb6.append(i16);
        sb6.append(' ');
        x6 x6Var = this.f353382e;
        sb6.append(x6Var.c());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePollingService", sb6.toString(), null);
        x6Var.f353483d.remove(i16);
        ph5.h0.z(x6Var.f353480a, new t6(i16));
        x6Var.f353481b.remove(Integer.valueOf(i16));
        x6.b(x6Var);
    }
}
