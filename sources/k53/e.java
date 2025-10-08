package k53;

import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public g f286349a;

    /* renamed from: b, reason: collision with root package name */
    public final List f286350b;

    public e(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        this.f286350b = new ArrayList();
    }

    public final void a(h event) {
        kotlin.jvm.internal.o.g(event, "event");
        ((ArrayList) this.f286350b).add(event);
    }

    public abstract boolean b(MotionEvent motionEvent);

    public final void c(String content) {
        kotlin.jvm.internal.o.g(content, "content");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(k53.f r4) {
        /*
            r3 = this;
            java.lang.String r0 = "asyncEvent"
            kotlin.jvm.internal.o.g(r4, r0)
            k53.g r0 = r3.f286349a
            if (r0 == 0) goto L2f
            j53.m r0 = (j53.m) r0
            j53.e r1 = r0.f277346d
            if (r1 == 0) goto L17
            boolean r1 = r1.e()
            r2 = 1
            if (r1 != r2) goto L17
            goto L18
        L17:
            r2 = 0
        L18:
            if (r2 == 0) goto L1b
            goto L2f
        L1b:
            k53.t r1 = r4.a()
            java.util.Objects.toString(r1)
            j53.b r1 = r0.f277345c
            if (r1 != 0) goto L27
            goto L2f
        L27:
            j53.e r0 = r0.f277346d
            if (r0 != 0) goto L2c
            goto L2f
        L2c:
            r4.b(r1, r0)
        L2f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k53.e.d(k53.f):void");
    }

    public void e() {
    }
}
