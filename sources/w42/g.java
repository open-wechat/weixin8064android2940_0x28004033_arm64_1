package w42;

import android.graphics.Point;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes14.dex */
public class g {

    /* renamed from: a */
    public final RecyclerView.LayoutManager f388885a;

    /* renamed from: b */
    public final RecyclerView f388886b;

    public g(RecyclerView.LayoutManager layoutManager, RecyclerView recyclerView) {
        this.f388885a = layoutManager;
        this.f388886b = recyclerView;
    }

    public static boolean b(int i16, int i17, int i18, int i19, int i26, f fVar) {
        e eVar = fVar.f388883a;
        int i27 = eVar.f388882b;
        if ((i27 > 0) && fVar.f388884b == i27) {
            return true;
        }
        return eVar.f388881a.ordinal() != 1 ? (i16 + i17) + i26 > i19 : (i16 - i17) - i26 < i18;
    }

    public Point a(f fVar) {
        int iOrdinal = fVar.f388883a.f388881a.ordinal();
        RecyclerView.LayoutManager layoutManager = this.f388885a;
        return iOrdinal != 1 ? new Point(this.f388886b.getPaddingLeft(), layoutManager.getPaddingTop()) : new Point(layoutManager.getWidth() - layoutManager.getPaddingRight(), layoutManager.getPaddingTop());
    }

    public int c() {
        RecyclerView.LayoutManager layoutManager = this.f388885a;
        return (layoutManager.getWidth() - layoutManager.getPaddingRight()) - this.f388886b.getPaddingLeft();
    }
}
