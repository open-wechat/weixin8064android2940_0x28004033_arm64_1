package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.wcdb.core.Database;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes14.dex */
public final class w2 {

    /* renamed from: a */
    public final ArrayList f7954a;

    /* renamed from: b */
    public ArrayList f7955b;

    /* renamed from: c */
    public final ArrayList f7956c;

    /* renamed from: d */
    public final List f7957d;

    /* renamed from: e */
    public int f7958e;

    /* renamed from: f */
    public int f7959f;

    /* renamed from: g */
    public v2 f7960g;

    /* renamed from: h */
    public f3 f7961h;

    /* renamed from: i */
    public final /* synthetic */ RecyclerView f7962i;

    public w2(RecyclerView recyclerView) {
        this.f7962i = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f7954a = arrayList;
        this.f7955b = null;
        this.f7956c = new ArrayList();
        this.f7957d = Collections.unmodifiableList(arrayList);
        this.f7958e = 2;
        this.f7959f = 2;
    }

    public void a(h3 h3Var, boolean z16) {
        RecyclerView.R(h3Var);
        if (h3Var.hasAnyOfTheFlags(16384)) {
            h3Var.setFlags(0, 16384);
            g4.o1.l(h3Var.itemView, null);
        }
        if (z16) {
            RecyclerView recyclerView = this.f7962i;
            x2 x2Var = recyclerView.f7581t;
            if (x2Var != null) {
                o35.r rVar = ((o35.c) x2Var).f316378a;
                h3 h3Var2 = (h3) rVar.f316423e.get(Integer.valueOf(h3Var.getAdapterPosition()));
                if (kotlin.jvm.internal.o.b(h3Var2, h3Var) || (h3Var2 instanceof o35.p)) {
                    rVar.f316423e.remove(Integer.valueOf(h3Var.getAdapterPosition()));
                }
                View itemView = h3Var.itemView;
                kotlin.jvm.internal.o.f(itemView, "itemView");
                o35.r.a(rVar, itemView);
                View itemView2 = h3Var.itemView;
                kotlin.jvm.internal.o.f(itemView2, "itemView");
                rVar.c(itemView2, true);
                View itemView3 = h3Var.itemView;
                kotlin.jvm.internal.o.f(itemView3, "itemView");
                rVar.d(itemView3, true);
            }
            c2 c2Var = recyclerView.f7577r;
            if (c2Var != null) {
                c2Var.onViewRecycled(h3Var);
            }
            if (recyclerView.f7594y1 != null) {
                recyclerView.f7567i.d(h3Var);
            }
        }
        h3Var.mOwnerRecyclerView = null;
        e().d(h3Var);
    }

    public void b(View view, int i16) {
        RecyclerView.LayoutParams layoutParams;
        h3 h3VarW0 = RecyclerView.w0(view);
        RecyclerView recyclerView = this.f7962i;
        if (h3VarW0 == null) {
            throw new IllegalArgumentException("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter" + recyclerView.h0());
        }
        int iF = recyclerView.f7565g.f(i16, 0);
        if (iF < 0 || iF >= recyclerView.f7577r.getItemCount()) {
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i16 + "(offset:" + iF + ").state:" + recyclerView.f7594y1.b() + recyclerView.h0());
        }
        l(h3VarW0, iF, i16, Database.DictDefaultMatchValue);
        ViewGroup.LayoutParams layoutParams2 = h3VarW0.itemView.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams = (RecyclerView.LayoutParams) recyclerView.generateDefaultLayoutParams();
            h3VarW0.itemView.setLayoutParams(layoutParams);
        } else if (recyclerView.checkLayoutParams(layoutParams2)) {
            layoutParams = (RecyclerView.LayoutParams) layoutParams2;
        } else {
            layoutParams = (RecyclerView.LayoutParams) recyclerView.generateLayoutParams(layoutParams2);
            h3VarW0.itemView.setLayoutParams(layoutParams);
        }
        layoutParams.f7599f = true;
        layoutParams.f7597d = h3VarW0;
        layoutParams.f7600g = h3VarW0.itemView.getParent() == null;
    }

    public void c() {
        this.f7954a.clear();
        g();
    }

    public int d(int i16) {
        RecyclerView recyclerView = this.f7962i;
        if (i16 >= 0 && i16 < recyclerView.f7594y1.b()) {
            return !recyclerView.f7594y1.f7703g ? i16 : recyclerView.f7565g.f(i16, 0);
        }
        throw new IndexOutOfBoundsException("invalid position " + i16 + ". State item count is " + recyclerView.f7594y1.b() + recyclerView.h0());
    }

    public v2 e() {
        if (this.f7960g == null) {
            this.f7960g = new v2();
        }
        return this.f7960g;
    }

    public View f(int i16) {
        return m(i16, false, Database.DictDefaultMatchValue).itemView;
    }

    public void g() {
        ArrayList arrayList = this.f7956c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            h(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.Q1;
        p0 p0Var = this.f7962i.f7591x1;
        int[] iArr2 = p0Var.f7870c;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        p0Var.f7871d = 0;
    }

    public void h(int i16) {
        ArrayList arrayList = this.f7956c;
        a((h3) arrayList.get(i16), true);
        arrayList.remove(i16);
    }

    public void i(View view) {
        h3 h3VarW0 = RecyclerView.w0(view);
        if (h3VarW0.isTmpDetached()) {
            this.f7962i.removeDetachedView(view, false);
        }
        if (h3VarW0.isScrap()) {
            h3VarW0.unScrap();
        } else if (h3VarW0.wasReturnedFromScrap()) {
            h3VarW0.clearReturnedFromScrapFlag();
        }
        j(h3VarW0);
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x007d A[LOOP:1: B:131:0x007d->B:170:?, LOOP_START, PHI: r5
  0x007d: PHI (r5v6 int) = (r5v4 int), (r5v7 int) binds: [B:130:0x007b, B:170:?] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(androidx.recyclerview.widget.h3 r12) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.w2.j(androidx.recyclerview.widget.h3):void");
    }

    public void k(View view) {
        h3 h3VarW0 = RecyclerView.w0(view);
        boolean zHasAnyOfTheFlags = h3VarW0.hasAnyOfTheFlags(12);
        RecyclerView recyclerView = this.f7962i;
        if (!zHasAnyOfTheFlags && h3VarW0.isUpdated()) {
            k2 k2Var = recyclerView.S;
            if (!(k2Var == null || k2Var.g(h3VarW0, h3VarW0.getUnmodifiedPayloads()))) {
                if (this.f7955b == null) {
                    this.f7955b = new ArrayList();
                }
                h3VarW0.setScrapContainer(this, true);
                this.f7955b.add(h3VarW0);
                return;
            }
        }
        if (!h3VarW0.isInvalid() || h3VarW0.isRemoved() || recyclerView.f7577r.hasStableIds()) {
            h3VarW0.setScrapContainer(this, false);
            this.f7954a.add(h3VarW0);
        } else {
            throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + recyclerView.h0());
        }
    }

    public final boolean l(h3 h3Var, int i16, int i17, long j16) {
        RecyclerView recyclerView = this.f7962i;
        h3Var.mOwnerRecyclerView = recyclerView;
        int itemViewType = h3Var.getItemViewType();
        long nanoTime = recyclerView.getNanoTime();
        if (j16 != Database.DictDefaultMatchValue) {
            long j17 = this.f7960g.c(itemViewType).f7925d;
            if (!(j17 == 0 || j17 + nanoTime < j16)) {
                return false;
            }
        }
        recyclerView.f7577r.bindViewHolder(h3Var, i16);
        long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
        u2 u2VarC = this.f7960g.c(h3Var.getItemViewType());
        long j18 = u2VarC.f7925d;
        if (j18 != 0) {
            nanoTime2 = (nanoTime2 / 4) + ((j18 / 4) * 3);
        }
        u2VarC.f7925d = nanoTime2;
        AccessibilityManager accessibilityManager = recyclerView.G;
        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
            View view = h3Var.itemView;
            WeakHashMap weakHashMap = g4.o1.f235921a;
            if (g4.x0.c(view) == 0) {
                g4.x0.s(view, 1);
            }
            if (!(g4.o1.f(view) != null)) {
                h3Var.addFlags(16384);
                g4.o1.l(view, recyclerView.F1.b());
            }
        }
        if (recyclerView.f7594y1.f7703g) {
            h3Var.mPreLayoutPosition = i17;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:343:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:539:0x0465 A[PHI: r1 r10
  0x0465: PHI (r1v6 boolean) = (r1v5 boolean), (r1v23 boolean) binds: [B:431:0x0221, B:516:0x03d5] A[DONT_GENERATE, DONT_INLINE]
  0x0465: PHI (r10v4 androidx.recyclerview.widget.h3) = (r10v3 androidx.recyclerview.widget.h3), (r10v8 androidx.recyclerview.widget.h3) binds: [B:431:0x0221, B:516:0x03d5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:547:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:565:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:571:0x04ed A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.recyclerview.widget.h3 m(int r20, boolean r21, long r22) {
        /*
            Method dump skipped, instructions count: 1316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.w2.m(int, boolean, long):androidx.recyclerview.widget.h3");
    }

    public void n(h3 h3Var) {
        if (h3Var.mInChangeScrap) {
            this.f7955b.remove(h3Var);
        } else {
            this.f7954a.remove(h3Var);
        }
        h3Var.mScrapContainer = null;
        h3Var.mInChangeScrap = false;
        h3Var.clearReturnedFromScrapFlag();
    }

    public void o() {
        RecyclerView.LayoutManager layoutManager = this.f7962i.f7579s;
        this.f7959f = this.f7958e + (layoutManager != null ? layoutManager.mPrefetchMaxCountObserved : 0);
        ArrayList arrayList = this.f7956c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f7959f; size--) {
            h(size);
        }
    }
}
