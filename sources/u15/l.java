package u15;

import ah0.v;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.matrix.MatrixOpenGLLeakResultUI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import wk5.n0;

/* loaded from: classes11.dex */
public final class l extends d {

    /* renamed from: f, reason: collision with root package name */
    public static volatile int f368979f;

    /* renamed from: g, reason: collision with root package name */
    public static final HashMap f368980g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public static boolean f368981h;

    /* renamed from: d, reason: collision with root package name */
    public List f368982d;

    /* renamed from: e, reason: collision with root package name */
    public final q[] f368983e;

    public l() {
        f368980g.put(Integer.valueOf(f368979f), this);
        this.f368983e = new q[]{new q("FTSMainUI", r.a("2022-12-28")), new q("MMWebViewUI", r.a("2022-12-28")), new q("TmplWebViewMMUI", r.a("2022-12-28"))};
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
    @Override // u15.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.content.Intent r15) throws java.lang.ClassNotFoundException {
        /*
            r14 = this;
            java.lang.String r0 = "intent"
            kotlin.jvm.internal.o.g(r15, r0)
            java.lang.String r0 = "KEY_COUNTER"
            r1 = -1
            int r0 = r15.getIntExtra(r0, r1)
            java.util.HashMap r1 = u15.l.f368980g
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r1.get(r2)
            u15.l r2 = (u15.l) r2
            r3 = 0
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L74
            java.util.List r6 = r2.d()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r6 = r6.iterator()
        L2a:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L75
            java.lang.Object r8 = r6.next()
            r9 = r8
            vh.e r9 = (vh.e) r9
            vh.h r10 = vh.h.f381634e
            java.util.List r11 = r10.f381636b
            monitor-enter(r11)
            java.util.List r12 = r10.f381636b     // Catch: java.lang.Throwable -> L71
            java.util.LinkedList r12 = (java.util.LinkedList) r12     // Catch: java.lang.Throwable -> L71
            boolean r12 = r12.contains(r9)     // Catch: java.lang.Throwable -> L71
            if (r12 != 0) goto L48
            r12 = r4
            goto L49
        L48:
            r12 = r3
        L49:
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L71
            if (r12 != 0) goto L6a
            java.util.List r11 = r10.f381638d
            monitor-enter(r11)
            java.util.List r10 = r10.f381638d     // Catch: java.lang.Throwable -> L67
            long r12 = r9.f381628g     // Catch: java.lang.Throwable -> L67
            java.lang.Long r9 = java.lang.Long.valueOf(r12)     // Catch: java.lang.Throwable -> L67
            java.util.ArrayList r10 = (java.util.ArrayList) r10     // Catch: java.lang.Throwable -> L67
            boolean r9 = r10.contains(r9)     // Catch: java.lang.Throwable -> L67
            if (r9 != 0) goto L61
            r9 = r4
            goto L62
        L61:
            r9 = r3
        L62:
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L67
            if (r9 != 0) goto L6a
            r9 = r4
            goto L6b
        L67:
            r15 = move-exception
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L67
            throw r15
        L6a:
            r9 = r3
        L6b:
            if (r9 == 0) goto L2a
            r7.add(r8)
            goto L2a
        L71:
            r15 = move-exception
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L71
            throw r15
        L74:
            r7 = r5
        L75:
            if (r7 == 0) goto L7c
            r2.getClass()
            r2.f368982d = r7
        L7c:
            if (r7 == 0) goto L86
            boolean r2 = r7.isEmpty()
            r2 = r2 ^ r4
            if (r4 != r2) goto L86
            r3 = r4
        L86:
            java.lang.String r2 = "MicroMsg.MatrixOpenGLLeakResultHelper"
            if (r3 == 0) goto La8
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "leak not empty["
            r0.<init>(r1)
            int r1 = r7.size()
            r0.append(r1)
            java.lang.String r1 = "]. continue start ui"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r5)
            super.a(r15)
            goto Lcb
        La8:
            java.lang.Integer r15 = java.lang.Integer.valueOf(r0)
            java.lang.Object r15 = r1.remove(r15)
            u15.l r15 = (u15.l) r15
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "skip start ui, already released: "
            r0.<init>(r1)
            if (r15 == 0) goto Lc0
            java.util.List r15 = r15.d()
            goto Lc1
        Lc0:
            r15 = r5
        Lc1:
            r0.append(r15)
            java.lang.String r15 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r15, r5)
        Lcb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u15.l.a(android.content.Intent):void");
    }

    @Override // u15.d
    public String c() {
        return MatrixOpenGLLeakResultUI.class.getName();
    }

    public final List d() {
        List list = this.f368982d;
        if (list != null) {
            return list;
        }
        kotlin.jvm.internal.o.o("openGLInfoList");
        throw null;
    }

    public final void e(List list) {
        kotlin.jvm.internal.o.g(list, "list");
        if (f368981h) {
            m2.j("MicroMsg.MatrixOpenGLLeakResultHelper", "muted", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean z16 = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            vh.e eVar = (vh.e) next;
            String name = eVar.f381632k.f391943b;
            kotlin.jvm.internal.o.f(name, "name");
            ArrayList arrayList2 = new ArrayList();
            q[] qVarArr = this.f368983e;
            int length = qVarArr.length;
            int i16 = 0;
            while (i16 < length) {
                q qVar = qVarArr[i16];
                vh.e eVar2 = eVar;
                if (System.currentTimeMillis() < qVar.f368994b) {
                    arrayList2.add(qVar);
                }
                i16++;
                eVar = eVar2;
            }
            vh.e eVar3 = eVar;
            if (!arrayList2.isEmpty()) {
                Iterator it5 = arrayList2.iterator();
                while (true) {
                    if (it5.hasNext()) {
                        if (n0.A(name, (CharSequence) ((q) it5.next()).f368993a, false, 2, null)) {
                            z16 = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            if (z16) {
                m2.j("MicroMsg.MatrixOpenGLLeakResultHelper", "leak white list: " + eVar3, null);
            }
            if (!z16) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            kotlin.jvm.internal.o.f(((vh.e) obj).a(), "getJavaStack(...)");
            if (!n0.y(r7, "com.tencent.matrix.openglleak.utils.EGLHelper", false)) {
                arrayList3.add(obj);
            }
        }
        this.f368982d = arrayList3;
        if (d().isEmpty()) {
            m2.j("MicroMsg.MatrixOpenGLLeakResultHelper", "no leak", null);
        } else {
            v.V(new k(this));
        }
    }
}
