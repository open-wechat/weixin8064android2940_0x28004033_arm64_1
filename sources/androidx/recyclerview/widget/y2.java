package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes14.dex */
public class y2 extends e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f7980a;

    public y2(RecyclerView recyclerView) {
        this.f7980a = recyclerView;
    }

    @Override // androidx.recyclerview.widget.e2
    public void b() {
        RecyclerView recyclerView = this.f7980a;
        recyclerView.Q(null);
        recyclerView.f7594y1.f7702f = true;
        recyclerView.O0(true);
        if (recyclerView.f7565g.g()) {
            return;
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.e2
    public void d(int i16, int i17, Object obj) {
        RecyclerView recyclerView = this.f7980a;
        recyclerView.Q(null);
        c cVar = recyclerView.f7565g;
        boolean z16 = false;
        if (i17 < 1) {
            cVar.getClass();
        } else {
            ArrayList arrayList = cVar.f7656b;
            arrayList.add(cVar.h(4, i16, i17, obj));
            cVar.f7660f |= 4;
            if (arrayList.size() == 1) {
                z16 = true;
            }
        }
        if (z16) {
            h();
        }
    }

    @Override // androidx.recyclerview.widget.e2
    public void e(int i16, int i17) {
        RecyclerView recyclerView = this.f7980a;
        recyclerView.Q(null);
        c cVar = recyclerView.f7565g;
        boolean z16 = false;
        if (i17 < 1) {
            cVar.getClass();
        } else {
            ArrayList arrayList = cVar.f7656b;
            arrayList.add(cVar.h(1, i16, i17, null));
            cVar.f7660f |= 1;
            if (arrayList.size() == 1) {
                z16 = true;
            }
        }
        if (z16) {
            h();
        }
    }

    @Override // androidx.recyclerview.widget.e2
    public void f(int i16, int i17, int i18) {
        RecyclerView recyclerView = this.f7980a;
        recyclerView.Q(null);
        c cVar = recyclerView.f7565g;
        cVar.getClass();
        boolean z16 = false;
        if (i16 != i17) {
            if (i18 != 1) {
                throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
            }
            ArrayList arrayList = cVar.f7656b;
            arrayList.add(cVar.h(8, i16, i17, null));
            cVar.f7660f |= 8;
            if (arrayList.size() == 1) {
                z16 = true;
            }
        }
        if (z16) {
            h();
        }
    }

    @Override // androidx.recyclerview.widget.e2
    public void g(int i16, int i17) {
        RecyclerView recyclerView = this.f7980a;
        recyclerView.Q(null);
        c cVar = recyclerView.f7565g;
        boolean z16 = false;
        if (i17 < 1) {
            cVar.getClass();
        } else {
            ArrayList arrayList = cVar.f7656b;
            arrayList.add(cVar.h(2, i16, i17, null));
            cVar.f7660f |= 2;
            if (arrayList.size() == 1) {
                z16 = true;
            }
        }
        if (z16) {
            h();
        }
    }

    public void h() {
        int[] iArr = RecyclerView.Q1;
        RecyclerView recyclerView = this.f7980a;
        if (!recyclerView.f7592y || !recyclerView.f7589x) {
            recyclerView.F = true;
            recyclerView.requestLayout();
        } else {
            Runnable runnable = recyclerView.f7570n;
            WeakHashMap weakHashMap = g4.o1.f235921a;
            g4.x0.m(recyclerView, runnable);
        }
    }
}
