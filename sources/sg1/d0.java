package sg1;

import com.tencent.mm.autogen.events.AccountExpiredEvent;

/* loaded from: classes9.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AccountExpiredEvent f355819d;

    public d0(AccountExpiredEvent accountExpiredEvent) {
        this.f355819d = accountExpiredEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i0.f355834a.j(Integer.MAX_VALUE);
        this.f355819d.c("MM.Mig.MigrationGlobalHolder");
    }
}
