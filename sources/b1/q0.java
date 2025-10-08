package b1;

import java.util.List;

/* loaded from: classes12.dex */
public final class q0 implements k {

    /* renamed from: a */
    public final long f10772a;

    /* renamed from: b */
    public final long f10773b;

    /* renamed from: c */
    public final int f10774c;

    /* renamed from: d */
    public final Object f10775d;

    /* renamed from: e */
    public final int f10776e;

    /* renamed from: f */
    public final int f10777f;

    /* renamed from: g */
    public final long f10778g;

    /* renamed from: h */
    public final int f10779h;

    /* renamed from: i */
    public final int f10780i;

    /* renamed from: j */
    public final int f10781j;

    /* renamed from: k */
    public final int f10782k;

    /* renamed from: l */
    public final boolean f10783l;

    /* renamed from: m */
    public final List f10784m;

    /* renamed from: n */
    public final o f10785n;

    /* renamed from: o */
    public final long f10786o;

    /* renamed from: p */
    public final boolean f10787p;

    public q0(long j16, long j17, int i16, Object obj, int i17, int i18, long j18, int i19, int i26, int i27, int i28, boolean z16, List list, o oVar, long j19, kotlin.jvm.internal.i iVar) {
        this.f10772a = j16;
        this.f10773b = j17;
        this.f10774c = i16;
        this.f10775d = obj;
        this.f10776e = i17;
        this.f10777f = i18;
        this.f10778g = j18;
        this.f10779h = i19;
        this.f10780i = i26;
        this.f10781j = i27;
        this.f10782k = i28;
        this.f10783l = z16;
        this.f10784m = list;
        this.f10785n = oVar;
        this.f10786o = j19;
        int size = list.size();
        boolean z17 = false;
        int i29 = 0;
        while (true) {
            if (i29 >= size) {
                break;
            }
            if (a(i29) != null) {
                z17 = true;
                break;
            }
            i29++;
        }
        this.f10787p = z17;
    }

    public final v0.j0 a(int i16) {
        Object obj = ((p0) this.f10784m.get(i16)).f10768b;
        if (obj instanceof v0.j0) {
            return (v0.j0) obj;
        }
        return null;
    }

    public final int b() {
        boolean z16 = this.f10783l;
        long j16 = this.f10778g;
        return this.f10780i + (z16 ? i3.q.b(j16) : (int) (j16 >> 32));
    }
}
