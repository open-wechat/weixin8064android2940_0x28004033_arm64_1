package j82;

import kotlin.jvm.internal.o;
import oh5.h;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class c implements f {

    /* renamed from: a */
    public final xa1 f278521a;

    /* renamed from: b */
    public final oh5.g f278522b;

    /* renamed from: c */
    public long f278523c;

    public c(xa1 msg) {
        o.g(msg, "msg");
        this.f278521a = msg;
        this.f278522b = h.a(new b(this));
    }

    @Override // j82.f
    public void a(long j16) {
        this.f278523c = j16;
    }

    @Override // j82.f
    public e b() {
        return e.f278528e;
    }

    @Override // j82.f
    public long c() {
        return this.f278523c;
    }

    @Override // j82.f
    public d priority() {
        return d.f278525e;
    }
}
