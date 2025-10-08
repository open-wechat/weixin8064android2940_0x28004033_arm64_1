package j24;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class o1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f276370a;

    /* renamed from: b, reason: collision with root package name */
    public final int f276371b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f276372c;

    /* renamed from: d, reason: collision with root package name */
    public final int f276373d;

    /* renamed from: e, reason: collision with root package name */
    public int f276374e;

    /* renamed from: f, reason: collision with root package name */
    public int f276375f;

    /* renamed from: g, reason: collision with root package name */
    public int f276376g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f276377h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f276378i;

    /* renamed from: j, reason: collision with root package name */
    public final List f276379j;

    public o1(List groupItems, int i16, int i17, o1 o1Var, boolean z16) {
        kotlin.jvm.internal.o.g(groupItems, "groupItems");
        this.f276370a = i16;
        this.f276371b = i17;
        this.f276372c = z16;
        this.f276373d = 15;
        ArrayList arrayList = new ArrayList();
        this.f276377h = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f276378i = arrayList2;
        this.f276379j = ph5.c0.i(new l1(this), new m1(this), new n1(this));
        if ((o1Var != null && i16 != o1Var.f276370a) || ((o1Var != null && i17 != o1Var.f276371b) || b(groupItems))) {
            this.f276374e = i16;
            this.f276375f = i17;
            this.f276376g = 0;
        }
        arrayList.clear();
        arrayList2.clear();
        synchronized (groupItems) {
            Iterator it = groupItems.iterator();
            while (it.hasNext()) {
                List list = (List) it.next();
                if (!list.isEmpty()) {
                    this.f276378i.add(list.get(0));
                }
            }
        }
        if (this.f276370a < groupItems.size()) {
            Iterable iterable = (Iterable) groupItems.get(this.f276370a);
            synchronized (iterable) {
                Iterator it5 = iterable.iterator();
                while (it5.hasNext()) {
                    this.f276377h.add((z14.f) it5.next());
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
    
        return new oh5.l(r4, new j24.q1(r13.f276374e, 0, r4, 0, 0, 24, null));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final oh5.l a(j24.o1 r13) {
        /*
        L0:
            boolean r0 = r13.f276372c
            if (r0 == 0) goto La
            int r1 = r13.f276374e
            int r1 = r1 + 1
            r13.f276374e = r1
        La:
            int r1 = r13.f276374e
            java.util.ArrayList r2 = r13.f276378i
            int r3 = r2.size()
            r4 = 0
            if (r1 < r3) goto L16
            goto L4e
        L16:
            int r1 = r2.size()     // Catch: java.lang.Throwable -> L58
            if (r1 <= 0) goto L4f
            int r1 = r13.f276374e     // Catch: java.lang.Throwable -> L58
            java.lang.Object r1 = r2.get(r1)     // Catch: java.lang.Throwable -> L58
            z14.f r1 = (z14.f) r1     // Catch: java.lang.Throwable -> L58
            z14.h r1 = r1.f441069e     // Catch: java.lang.Throwable -> L58
            j24.u1 r2 = j24.u1.f276415a     // Catch: java.lang.Throwable -> L58
            boolean r2 = r2.j(r1)     // Catch: java.lang.Throwable -> L58
            if (r2 == 0) goto L2f
            r4 = r1
        L2f:
            if (r4 == 0) goto L4f
            oh5.l r1 = new oh5.l     // Catch: java.lang.Throwable -> L58
            j24.q1 r2 = new j24.q1     // Catch: java.lang.Throwable -> L58
            int r6 = r13.f276374e     // Catch: java.lang.Throwable -> L58
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 24
            r12 = 0
            r5 = r2
            r8 = r4
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L58
            r1.<init>(r4, r2)     // Catch: java.lang.Throwable -> L58
            if (r0 != 0) goto L4d
            int r0 = r13.f276374e
            int r0 = r0 + 1
            r13.f276374e = r0
        L4d:
            r4 = r1
        L4e:
            return r4
        L4f:
            if (r0 != 0) goto L0
            int r0 = r13.f276374e
            int r0 = r0 + 1
            r13.f276374e = r0
            goto L0
        L58:
            r1 = move-exception
            if (r0 != 0) goto L61
            int r0 = r13.f276374e
            int r0 = r0 + 1
            r13.f276374e = r0
        L61:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: j24.o1.a(j24.o1):oh5.l");
    }

    public final boolean b(List list) {
        int size = list.size();
        ArrayList arrayList = this.f276378i;
        if (size != arrayList.size()) {
            return true;
        }
        int size2 = list.size();
        for (int i16 = 0; i16 < size2; i16++) {
            if (((List) list.get(i16)).isEmpty() || ((z14.f) arrayList.get(i16)).f441069e.f441075a != ((z14.f) ((List) list.get(i16)).get(0)).f441069e.f441075a) {
                return true;
            }
        }
        return false;
    }

    public /* synthetic */ o1(List list, int i16, int i17, o1 o1Var, boolean z16, int i18, kotlin.jvm.internal.i iVar) {
        this(list, i16, i17, o1Var, (i18 & 16) != 0 ? true : z16);
    }
}
