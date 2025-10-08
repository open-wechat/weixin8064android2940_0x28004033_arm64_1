package fg2;

import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f229049d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(i0 i0Var) {
        super(1);
        this.f229049d = i0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        int iIntValue = ((Number) obj).intValue();
        i0 i0Var = this.f229049d;
        m2.j(i0Var.t(), "invokeAutoPlayCallback pos:" + iIntValue, null);
        RecyclerView recyclerView = i0Var.f229073b;
        if (recyclerView != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager");
            FinderStaggeredGridLayoutManager finderStaggeredGridLayoutManager = (FinderStaggeredGridLayoutManager) layoutManager;
            View viewFindViewByPosition = finderStaggeredGridLayoutManager.findViewByPosition(iIntValue);
            int iS = 0;
            if (viewFindViewByPosition != null) {
                if (i0Var.f229075d && !i0Var.A) {
                    if (i0Var.x(iIntValue)) {
                        m2.j(i0Var.t(), "disableLiveMuteByPos pos:" + iIntValue, null);
                        Iterator it = i0Var.f229096y.iterator();
                        while (it.hasNext()) {
                            f fVar = (f) it.next();
                            int i16 = fVar.f229054a;
                            dc5.f fVar2 = fVar.f229055b;
                            if (i16 == iIntValue) {
                                if (fVar2 != null) {
                                    fVar2.setMute(false);
                                }
                            } else if (fVar2 != null) {
                                fVar2.setMute(true);
                            }
                        }
                    } else {
                        m2.s(i0Var.t(), "disableLiveMuteByPos return for pos:" + iIntValue, null);
                    }
                    HashSet hashSet = i0Var.f229097z;
                    hashSet.clear();
                    FrameLayout frameLayout = (FrameLayout) viewFindViewByPosition.findViewById(R.id.icp);
                    hashSet.add(new g(iIntValue, frameLayout != null ? frameLayout.hashCode() : 0, false));
                }
                i0Var.f229094w = true;
                i0Var.h(iIntValue, viewFindViewByPosition);
                i0Var.p(iIntValue);
            }
            if (!i0Var.D(iIntValue)) {
                int i17 = i0Var.A(iIntValue) ? iIntValue + 1 : iIntValue - 1;
                m2.j(i0Var.t(), "findSameLineOtherPos otherPos:" + i17 + ", headerCount = " + i0Var.s(), null);
                if (i17 < 0) {
                    m2.j(i0Var.t(), "findSameLineOtherPos fix otherPos:0 pos:" + iIntValue + " otherPos:0", null);
                } else {
                    if (i0Var.s() + iIntValue >= i0Var.f229074c.size()) {
                        iS = i0Var.s() + (r6.size() - 1);
                        m2.j(i0Var.t(), "findSameLineOtherPos fix otherPos:" + iS + " pos:" + iIntValue + " otherPos:" + iS, null);
                    } else {
                        iS = i17;
                    }
                }
                View viewFindViewByPosition2 = finderStaggeredGridLayoutManager.findViewByPosition(iS);
                if (viewFindViewByPosition2 != null) {
                    i0Var.f229094w = true;
                    i0Var.h(iS, viewFindViewByPosition2);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
