package xj2;

import android.os.Bundle;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class c1 implements m2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k1 f424112a;

    public c1(k1 k1Var) {
        this.f424112a = k1Var;
    }

    @Override // xj2.m2
    public void a(boolean z16) {
        k1 k1Var = this.f424112a;
        dk2.j jVar = (dk2.j) k1Var.e(dk2.j.class);
        if (jVar != null) {
            if (jVar.f212127p == z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveReplaySlice", "set isDocCast:" + jVar.f212127p + '!', null);
            }
            jVar.f212127p = z16;
        }
        Iterator it = k1Var.f424173l.iterator();
        while (it.hasNext()) {
            ((m2) it.next()).a(z16);
        }
    }

    @Override // xj2.m2
    public void b(boolean z16) {
        Iterator it = this.f424112a.f424173l.iterator();
        while (it.hasNext()) {
            ((m2) it.next()).b(z16);
        }
    }

    @Override // xj2.m2
    public void c(String userId, boolean z16) {
        kotlin.jvm.internal.o.g(userId, "userId");
        Iterator it = this.f424112a.f424173l.iterator();
        while (it.hasNext()) {
            ((m2) it.next()).c(userId, z16);
        }
    }

    @Override // xj2.m2
    public void d() {
        k1 k1Var = this.f424112a;
        dk2.j jVar = (dk2.j) k1Var.e(dk2.j.class);
        if (jVar != null) {
            jVar.T3(vh0.k.f381713e);
        }
        Iterator it = k1Var.f424173l.iterator();
        while (it.hasNext()) {
            ((m2) it.next()).d();
        }
    }

    @Override // xj2.m2
    public void e() {
        Iterator it = this.f424112a.f424173l.iterator();
        while (it.hasNext()) {
            ((m2) it.next()).e();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0035  */
    @Override // xj2.m2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(boolean r5, boolean r6) {
        /*
            r4 = this;
            r0 = 1
            r1 = 0
            xj2.k1 r2 = r4.f424112a
            if (r6 == 0) goto L23
            ek2.a0 r3 = r2.f424176o
            if (r3 == 0) goto L18
            com.tencent.mm.plugin.finder.replay.FinderLiveThumbPlayerProxy r3 = r3.f221889a
            int r3 = r3.getScaleType()
            if (r3 != r0) goto L14
            r3 = r0
            goto L15
        L14:
            r3 = r1
        L15:
            if (r3 != r0) goto L18
            goto L19
        L18:
            r0 = r1
        L19:
            if (r0 != 0) goto L3f
            ek2.a0 r0 = r2.f424176o
            if (r0 == 0) goto L3f
            r0.h()
            goto L3f
        L23:
            ek2.a0 r3 = r2.f424176o
            if (r3 == 0) goto L35
            com.tencent.mm.plugin.finder.replay.FinderLiveThumbPlayerProxy r3 = r3.f221889a
            int r3 = r3.getScaleType()
            if (r3 != 0) goto L31
            r3 = r0
            goto L32
        L31:
            r3 = r1
        L32:
            if (r3 != r0) goto L35
            goto L36
        L35:
            r0 = r1
        L36:
            if (r0 != 0) goto L3f
            ek2.a0 r0 = r2.f424176o
            if (r0 == 0) goto L3f
            r0.g()
        L3f:
            r2.f424174m = r5
            r2.f424175n = r6
            java.util.HashSet r0 = r2.f424173l
            java.util.Iterator r0 = r0.iterator()
        L49:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L59
            java.lang.Object r1 = r0.next()
            xj2.m2 r1 = (xj2.m2) r1
            r1.f(r5, r6)
            goto L49
        L59:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: xj2.c1.f(boolean, boolean):void");
    }

    @Override // xj2.m2
    public void g(String str) {
        Iterator it = this.f424112a.f424173l.iterator();
        while (it.hasNext()) {
            ((m2) it.next()).g(str);
        }
    }

    @Override // xj2.m2
    public void h(JSONArray jSONArray) {
        Iterator it = this.f424112a.f424173l.iterator();
        while (it.hasNext()) {
            ((m2) it.next()).h(jSONArray);
        }
    }

    @Override // xj2.m2
    public void i(JSONObject jSONObject, JSONObject jSONObject2) {
        Iterator it = this.f424112a.f424173l.iterator();
        while (it.hasNext()) {
            ((m2) it.next()).i(jSONObject, jSONObject2);
        }
    }

    @Override // xj2.m2
    public boolean j(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, boolean z16, oh5.l lVar) {
        Iterator it = this.f424112a.f424173l.iterator();
        while (it.hasNext()) {
            ((m2) it.next()).j(jSONObject, jSONObject2, jSONObject3, z16, lVar);
        }
        return true;
    }

    @Override // xj2.m2
    public void k() {
        Iterator it = this.f424112a.f424173l.iterator();
        while (it.hasNext()) {
            ((m2) it.next()).k();
        }
    }

    @Override // xj2.m2
    public void l() {
        k1 k1Var = this.f424112a;
        dk2.j jVar = (dk2.j) k1Var.e(dk2.j.class);
        if (jVar != null) {
            jVar.T3(vh0.k.f381712d);
        }
        Iterator it = k1Var.f424173l.iterator();
        while (it.hasNext()) {
            ((m2) it.next()).l();
        }
    }

    @Override // xj2.m2
    public void statusChange(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        Iterator it = this.f424112a.f424173l.iterator();
        while (it.hasNext()) {
            ((m2) it.next()).statusChange(status, bundle);
        }
    }
}
