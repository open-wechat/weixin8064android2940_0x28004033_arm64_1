package un4;

import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class o implements a {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f374435a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public boolean f374436b;

    @Override // un4.a
    public boolean a() {
        boolean z16;
        while (true) {
            for (a aVar : this.f374435a) {
                z16 = z16 || aVar.a();
            }
            return z16;
        }
    }

    @Override // un4.a
    public b b(b msgSrc) {
        kotlin.jvm.internal.o.g(msgSrc, "msgSrc");
        if (this.f374436b) {
            throw new IllegalStateException("process was already called");
        }
        this.f374436b = true;
        for (a aVar : this.f374435a) {
            if (aVar.a()) {
                msgSrc = aVar.b(msgSrc);
            }
        }
        return msgSrc;
    }
}
