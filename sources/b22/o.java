package b22;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderBaseContentUIC f11288d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(FinderBaseContentUIC finderBaseContentUIC) {
        super(0);
        this.f11288d = finderBaseContentUIC;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f11288d.findViewById(R.id.oh9);
        int i16 = R.id.dft;
        TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.dft);
        if (textView != null) {
            i16 = R.id.dg3;
            FrameLayout frameLayout = (FrameLayout) q5.b.a(viewFindViewById, R.id.dg3);
            if (frameLayout != null) {
                i16 = R.id.l9m;
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) q5.b.a(viewFindViewById, R.id.l9m);
                if (coordinatorLayout != null) {
                    i16 = R.id.lbi;
                    ProgressBar progressBar = (ProgressBar) q5.b.a(viewFindViewById, R.id.lbi);
                    if (progressBar != null) {
                        i16 = R.id.m2g;
                        TextView textView2 = (TextView) q5.b.a(viewFindViewById, R.id.m2g);
                        if (textView2 != null) {
                            i16 = R.id.m6e;
                            RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) q5.b.a(viewFindViewById, R.id.m6e);
                            if (refreshLoadMoreLayout != null) {
                                i16 = R.id.oah;
                                FrameLayout frameLayout2 = (FrameLayout) q5.b.a(viewFindViewById, R.id.oah);
                                if (frameLayout2 != null) {
                                    i16 = R.id.oh8;
                                    RecyclerView recyclerView = (RecyclerView) q5.b.a(viewFindViewById, R.id.oh8);
                                    if (recyclerView != null) {
                                        FrameLayout frameLayout3 = (FrameLayout) viewFindViewById;
                                        return new y32.c(frameLayout3, textView, frameLayout, coordinatorLayout, progressBar, textView2, refreshLoadMoreLayout, frameLayout2, recyclerView, frameLayout3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i16)));
    }
}
