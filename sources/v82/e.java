package v82;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.n0;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a */
    public final ArrayList f380217a;

    public e(f fVar, String uId) {
        o.g(uId, "uId");
        this.f380217a = new ArrayList();
    }

    public final void a() {
        synchronized (this.f380217a) {
            if (this.f380217a.size() > 10) {
                List listP = n0.P(this.f380217a, this.f380217a.size() - 10);
                this.f380217a.clear();
                this.f380217a.addAll(listP);
            }
        }
    }
}
