package i42;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class f implements c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderRecyclerView f266704a;

    public f(FinderRecyclerView finderRecyclerView) {
        this.f266704a = finderRecyclerView;
    }

    @Override // i42.c
    public void a(RecyclerView recyclerView, int i16) {
        o.g(recyclerView, "recyclerView");
        FinderRecyclerView finderRecyclerView = this.f266704a;
        int i17 = finderRecyclerView.f99542f2;
        finderRecyclerView.getClass();
        boolean z16 = (i17 == -1 && i16 == 0) ? false : true;
        m2.j("FinderRecyclerView", "onPageSelected position:" + i16 + ", currentItem:" + finderRecyclerView.f99542f2 + ", needNotify:" + z16, null);
        if (finderRecyclerView.f99542f2 != i16) {
            finderRecyclerView.f99542f2 = i16;
            c cVar = finderRecyclerView.f99540d2;
            if (cVar == null || !z16 || cVar == null) {
                return;
            }
            cVar.a(recyclerView, i16);
        }
    }

    @Override // i42.c
    public void b(RecyclerView recyclerView, int i16) {
        o.g(recyclerView, "recyclerView");
        m2.j("FinderRecyclerView", "onPageScrollStateChanged state = " + i16, null);
        c cVar = this.f266704a.f99540d2;
        if (cVar != null) {
            cVar.b(recyclerView, i16);
        }
    }

    @Override // i42.c
    public void c(RecyclerView recyclerView, int i16, float f16, int i17) {
        o.g(recyclerView, "recyclerView");
        c cVar = this.f266704a.f99540d2;
        if (cVar != null) {
            cVar.c(recyclerView, i16, f16, i17);
        }
    }
}
