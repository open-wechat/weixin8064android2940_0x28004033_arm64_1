package hi2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class j1 implements androidx.recyclerview.widget.o1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p1 f261825a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f261826b;

    public j1(p1 p1Var, int i16) {
        this.f261825a = p1Var;
        this.f261826b = i16;
    }

    @Override // androidx.recyclerview.widget.o1
    public void a(int i16, int i17, Object obj) {
        m2.j("Finder.DataMerger", "handleState: onItemRangeChanged position:" + i16 + " count:" + i17 + " payload:" + obj, null);
        s65.m1 m1Var = this.f261825a.f261870a.f261762n;
        if (m1Var != null) {
            m1Var.onItemRangeChanged(i16, i17, obj);
        }
    }

    @Override // androidx.recyclerview.widget.o1
    public void b(int i16, int i17) {
        m2.j("Finder.DataMerger", "handleState: onItemRangeInserted position:" + i16 + " count:" + i17, null);
        s65.m1 m1Var = this.f261825a.f261870a.f261762n;
        if (m1Var != null) {
            m1Var.onItemRangeInserted(i16, i17);
        }
    }

    @Override // androidx.recyclerview.widget.o1
    public void c(int i16, int i17) {
        m2.j("Finder.DataMerger", "handleState: onItemRangeRemoved position:" + i16 + " count:" + i17, null);
        s65.m1 m1Var = this.f261825a.f261870a.f261762n;
        if (m1Var != null) {
            m1Var.onItemRangeRemoved(i16, i17);
        }
    }

    @Override // androidx.recyclerview.widget.o1
    public void d(int i16, int i17) {
        StringBuilder sb6 = new StringBuilder("handleState: onItemRangeMoved fromPosition:");
        sb6.append(i16);
        sb6.append(" toPosition:");
        sb6.append(i17);
        sb6.append(" count\uff1a");
        int i18 = this.f261826b;
        sb6.append(i18);
        m2.j("Finder.DataMerger", sb6.toString(), null);
        s65.m1 m1Var = this.f261825a.f261870a.f261762n;
        if (m1Var != null) {
            m1Var.onItemRangeMoved(i16, i17, i18);
        }
    }
}
