package ga2;

import kotlin.jvm.internal.o;
import wq4.j35;

/* loaded from: classes.dex */
public final class n implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final j35 f236973d;

    public n(j35 micAudience) {
        o.g(micAudience, "micAudience");
        this.f236973d = micAudience;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f236973d.hashCode();
    }

    @Override // c75.c
    public int h() {
        return 1;
    }
}
