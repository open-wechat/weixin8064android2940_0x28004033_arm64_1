package to2;

import com.tencent.mm.plugin.finder.storage.a20;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f366218a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f366219b;

    /* renamed from: e, reason: collision with root package name */
    public int f366222e;

    /* renamed from: f, reason: collision with root package name */
    public int f366223f;

    /* renamed from: g, reason: collision with root package name */
    public long f366224g;

    /* renamed from: h, reason: collision with root package name */
    public long f366225h;

    /* renamed from: i, reason: collision with root package name */
    public long f366226i;

    /* renamed from: k, reason: collision with root package name */
    public boolean f366228k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f366229l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f366230m;

    /* renamed from: c, reason: collision with root package name */
    public List f366220c = Collections.synchronizedList(new ArrayList());

    /* renamed from: d, reason: collision with root package name */
    public List f366221d = new LinkedList();

    /* renamed from: j, reason: collision with root package name */
    public i0 f366227j = i0.f366251d;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a6 A[LOOP:0: B:23:0x00a0->B:25:0x00a6, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public g0(int r7, boolean r8) throws java.lang.Throwable {
        /*
            r6 = this;
            r6.<init>()
            r6.f366218a = r7
            r6.f366219b = r8
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = java.util.Collections.synchronizedList(r0)
            r6.f366220c = r0
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            r6.f366221d = r0
            to2.i0 r0 = to2.i0.f366251d
            r6.f366227j = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r8 == 0) goto Lbf
            cl2.d0 r8 = cl2.e0.f24667a
            java.lang.Class<ap.i> r8 = ap.i.class
            bv4.m r8 = bv4.n0.c(r8)
            ap.i r8 = (ap.i) r8
            r1 = 1
            java.lang.String r8 = r8.ga(r1)
            com.tencent.mm.vfs.r6 r2 = new com.tencent.mm.vfs.r6
            r2.<init>(r8)
            boolean r8 = r2.w()
            if (r8 != 0) goto L41
            r2.l()
        L41:
            boolean r8 = r2.m()
            if (r8 != 0) goto L4a
            r2.H()
        L4a:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r2 = r2.o()
            r8.append(r2)
            r2 = 47
            r8.append(r2)
            r8.append(r7)
            java.lang.String r7 = "_subtabs.ext"
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            r8 = -1
            r2 = 0
            byte[] r7 = com.tencent.mm.vfs.w6.O(r7, r2, r8)
            wq4.cp2 r8 = new wq4.cp2
            r8.<init>()
            r3 = 0
            if (r7 != 0) goto L76
            goto L86
        L76:
            r8.parseFrom(r7)     // Catch: java.lang.Exception -> L7a
            goto L87
        L7a:
            r7 = move-exception
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r8 = "safeParser"
            java.lang.String r4 = ""
            com.tencent.mm.sdk.platformtools.m2.m(r8, r4, r7)
        L86:
            r8 = r3
        L87:
            if (r8 == 0) goto L8d
            java.util.LinkedList r3 = r8.getList(r1)
        L8d:
            if (r3 != 0) goto L91
            ph5.p0 r3 = ph5.p0.f327427d
        L91:
            java.util.ArrayList r7 = new java.util.ArrayList
            r8 = 10
            int r8 = ph5.d0.q(r3, r8)
            r7.<init>(r8)
            java.util.Iterator r8 = r3.iterator()
        La0:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto Lbc
            java.lang.Object r1 = r8.next()
            wq4.bp2 r1 = (wq4.bp2) r1
            to2.j0 r3 = new to2.j0
            to2.g0 r4 = new to2.g0
            int r5 = r6.f366218a
            r4.<init>(r5, r2)
            r3.<init>(r1, r4)
            r7.add(r3)
            goto La0
        Lbc:
            r0.addAll(r7)
        Lbf:
            r6.f366230m = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: to2.g0.<init>(int, boolean):void");
    }

    public final void a(i0 value) {
        boolean z16;
        kotlin.jvm.internal.o.g(value, "value");
        if (value != this.f366227j) {
            boolean z17 = false;
            if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
                z16 = true;
            } else {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                z16 = false;
            }
            if (z16 || vs4.c.a()) {
                z17 = true;
            } else {
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            }
            if (z17) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.TlTabStateVM", "tabType" + this.f366218a + ",refreshState from " + this.f366227j + " to " + value, null);
            }
        }
        this.f366227j = value;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return this.f366218a == g0Var.f366218a && this.f366219b == g0Var.f366219b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f366218a) * 31) + Boolean.hashCode(this.f366219b);
    }

    public String toString() {
        return "Cache(tabType=" + this.f366218a + ", isInitSubTabs=" + this.f366219b + ')';
    }
}
