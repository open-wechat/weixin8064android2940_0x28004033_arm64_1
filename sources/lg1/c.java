package lg1;

import com.tencent.mm.sdk.platformtools.x8;
import pg1.k;

/* loaded from: classes7.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public long f298076a = -1;

    /* renamed from: b, reason: collision with root package name */
    public long f298077b = 0;

    /* renamed from: c, reason: collision with root package name */
    public boolean f298078c = false;

    public void a() {
        if (k.g().h().f327021n != null) {
            this.f298076a = k.g().h().f327021n.b(Thread.currentThread().getId());
            this.f298078c = true;
        }
        boolean z16 = x8.f182599a;
        this.f298077b = System.currentTimeMillis();
    }

    public void b() {
        if (!this.f298078c || k.g().h().f327021n == null) {
            return;
        }
        k.g().h().f327021n.h(this.f298076a);
        this.f298078c = false;
    }
}
