package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;

/* loaded from: classes14.dex */
public class p0 implements p2 {

    /* renamed from: a, reason: collision with root package name */
    public int f7868a;

    /* renamed from: b, reason: collision with root package name */
    public int f7869b;

    /* renamed from: c, reason: collision with root package name */
    public int[] f7870c;

    /* renamed from: d, reason: collision with root package name */
    public int f7871d;

    public void a(int i16, int i17) {
        if (i16 < 0) {
            throw new IllegalArgumentException("Layout positions must be non-negative");
        }
        if (i17 < 0) {
            throw new IllegalArgumentException("Pixel distance must be non-negative");
        }
        int i18 = this.f7871d * 2;
        int[] iArr = this.f7870c;
        if (iArr == null) {
            int[] iArr2 = new int[4];
            this.f7870c = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i18 >= iArr.length) {
            int[] iArr3 = new int[i18 * 2];
            this.f7870c = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        }
        int[] iArr4 = this.f7870c;
        iArr4[i18] = i16;
        iArr4[i18 + 1] = i17;
        this.f7871d++;
    }

    public void b(RecyclerView recyclerView, boolean z16) {
        this.f7871d = 0;
        int[] iArr = this.f7870c;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.f7579s;
        if (recyclerView.f7577r == null || layoutManager == null || !layoutManager.isItemPrefetchEnabled()) {
            return;
        }
        if (!z16) {
            if (!(!recyclerView.f7595z || recyclerView.I || recyclerView.f7565g.g())) {
                layoutManager.collectAdjacentPrefetchPositions(this.f7868a, this.f7869b, recyclerView.f7594y1, this);
            }
        } else if (!recyclerView.f7565g.g()) {
            layoutManager.collectInitialPrefetchPositions(recyclerView.f7577r.getItemCount(), this);
        }
        int i16 = this.f7871d;
        if (i16 > layoutManager.mPrefetchMaxCountObserved) {
            layoutManager.mPrefetchMaxCountObserved = i16;
            layoutManager.mPrefetchMaxObservedInInitialPrefetch = z16;
            recyclerView.f7563e.o();
        }
    }
}
