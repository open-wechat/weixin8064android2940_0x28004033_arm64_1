package l2;

import android.os.SystemClock;
import android.view.MotionEvent;
import java.util.List;
import q2.c1;

/* loaded from: classes12.dex */
public final class f0 extends y {

    /* renamed from: f */
    public b0 f295173f = b0.Unknown;

    /* renamed from: g */
    public final /* synthetic */ g0 f295174g;

    public f0(g0 g0Var) {
        this.f295174g = g0Var;
    }

    @Override // l2.y
    public void b() {
        if (this.f295173f == b0.Dispatching) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            g0 g0Var = this.f295174g;
            e0 e0Var = new e0(g0Var);
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            motionEventObtain.setSource(0);
            e0Var.invoke(motionEventObtain);
            motionEventObtain.recycle();
            this.f295173f = b0.Unknown;
            g0Var.f295180f = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x003e  */
    @Override // l2.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(l2.l r7, l2.n r8, long r9) {
        /*
            r6 = this;
            java.lang.String r9 = "pointerEvent"
            kotlin.jvm.internal.o.g(r7, r9)
            java.lang.String r9 = "pass"
            kotlin.jvm.internal.o.g(r8, r9)
            l2.g0 r9 = r6.f295174g
            boolean r10 = r9.f295180f
            r0 = 0
            r1 = 1
            java.util.List r2 = r7.f295200a
            if (r10 != 0) goto L3e
            int r10 = r2.size()
            r3 = r0
        L19:
            if (r3 >= r10) goto L38
            java.lang.Object r4 = r2.get(r3)
            l2.s r4 = (l2.s) r4
            boolean r5 = l2.m.a(r4)
            if (r5 != 0) goto L30
            boolean r4 = l2.m.b(r4)
            if (r4 == 0) goto L2e
            goto L30
        L2e:
            r4 = r0
            goto L31
        L30:
            r4 = r1
        L31:
            if (r4 == 0) goto L35
            r10 = r1
            goto L39
        L35:
            int r3 = r3 + 1
            goto L19
        L38:
            r10 = r0
        L39:
            if (r10 == 0) goto L3c
            goto L3e
        L3c:
            r10 = r0
            goto L3f
        L3e:
            r10 = r1
        L3f:
            l2.b0 r3 = r6.f295173f
            l2.b0 r4 = l2.b0.NotDispatching
            l2.n r5 = l2.n.Final
            if (r3 == r4) goto L57
            l2.n r3 = l2.n.Initial
            if (r8 != r3) goto L50
            if (r10 == 0) goto L50
            r6.v(r7)
        L50:
            if (r8 != r5) goto L57
            if (r10 != 0) goto L57
            r6.v(r7)
        L57:
            if (r8 != r5) goto L79
            int r7 = r2.size()
            r8 = r0
        L5e:
            if (r8 >= r7) goto L71
            java.lang.Object r10 = r2.get(r8)
            l2.s r10 = (l2.s) r10
            boolean r10 = l2.m.b(r10)
            if (r10 != 0) goto L6e
            r1 = r0
            goto L71
        L6e:
            int r8 = r8 + 1
            goto L5e
        L71:
            if (r1 == 0) goto L79
            l2.b0 r7 = l2.b0.Unknown
            r6.f295173f = r7
            r9.f295180f = r0
        L79:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l2.f0.c(l2.l, l2.n, long):void");
    }

    public final void v(l lVar) {
        boolean z16;
        List list = lVar.f295200a;
        int size = list.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size) {
                z16 = false;
                break;
            } else {
                if (((s) list.get(i16)).b()) {
                    z16 = true;
                    break;
                }
                i16++;
            }
        }
        b0 b0Var = b0.Dispatching;
        g0 g0Var = this.f295174g;
        if (z16) {
            if (this.f295173f == b0Var) {
                o2.z zVar = this.f295283d;
                if (zVar == null) {
                    throw new IllegalStateException("layoutCoordinates not set".toString());
                }
                int i17 = z1.e.f441010e;
                i0.a(lVar, ((c1) zVar).q0(z1.e.f441007b), new c0(g0Var), true);
            }
            this.f295173f = b0.NotDispatching;
            return;
        }
        o2.z zVar2 = this.f295283d;
        if (zVar2 == null) {
            throw new IllegalStateException("layoutCoordinates not set".toString());
        }
        int i18 = z1.e.f441010e;
        i0.a(lVar, ((c1) zVar2).q0(z1.e.f441007b), new d0(this, g0Var), false);
        if (this.f295173f == b0Var) {
            int size2 = list.size();
            for (int i19 = 0; i19 < size2; i19++) {
                ((s) list.get(i19)).a();
            }
            g gVar = lVar.f295201b;
            if (gVar == null) {
                return;
            }
            gVar.f295177c = !g0Var.f295180f;
        }
    }
}
