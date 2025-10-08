package ol2;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.y0;

/* loaded from: classes4.dex */
public final class r implements ac5.d {

    /* renamed from: a */
    public final ac5.a f320513a;

    /* renamed from: b */
    public q2 f320514b;

    /* renamed from: c */
    public final List f320515c;

    /* renamed from: d */
    public boolean f320516d;

    /* renamed from: e */
    public boolean f320517e;

    /* renamed from: f */
    public boolean f320518f;

    public r(ac5.a collectWhat) {
        kotlin.jvm.internal.o.g(collectWhat, "collectWhat");
        this.f320513a = collectWhat;
        this.f320515c = new ArrayList();
    }

    @Override // ac5.d
    public void a(Map map) {
        q2 q2Var = this.f320514b;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f320514b = null;
        if (this.f320517e && !this.f320518f) {
            this.f320517e = false;
            this.f320518f = true;
            kotlinx.coroutines.l.d(y0.b(), sd5.a.f354954f, null, new q(this, map, null), 2, null);
        }
    }

    @Override // ac5.d
    public void cancel() {
        this.f320518f = true;
        this.f320517e = false;
        q2 q2Var = this.f320514b;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f320514b = null;
    }

    @Override // ac5.d
    public void start() {
        if (this.f320517e) {
            return;
        }
        this.f320517e = true;
        this.f320518f = false;
        this.f320514b = kotlinx.coroutines.l.d(y0.b(), sd5.a.f354954f, null, new p(this, null), 2, null);
    }
}
