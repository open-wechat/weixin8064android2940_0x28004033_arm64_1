package sg1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes9.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f355832d;

    public h0(String str) {
        this.f355832d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("Using account path=");
        sb6.append(i0.f355834a.b());
        sb6.append(", and delete guestCachePath=");
        String str = this.f355832d;
        sb6.append(str);
        sb6.append(", ");
        m2.j("MM.Mig.MigrationGlobalHolder", sb6.toString(), null);
        w6.g(str, true);
    }
}
