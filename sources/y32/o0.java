package y32;

import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView;
import com.tencent.mm.plugin.finder.ui.slideprofile.FinderPagerView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.TouchableLayout;

/* loaded from: classes2.dex */
public final class o0 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final FinderPagerView f429276a;

    /* renamed from: b, reason: collision with root package name */
    public final ImageView f429277b;

    public o0(FinderPagerView finderPagerView, m0 m0Var, ImageView imageView, FinderPagerView finderPagerView2, ViewStub viewStub, FrameLayout frameLayout, FinderRecyclerView finderRecyclerView, WeImageView weImageView, ConstraintLayout constraintLayout, TextView textView, RefreshLoadMoreLayout refreshLoadMoreLayout, TouchableLayout touchableLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, ProgressBar progressBar, CoordinatorLayout coordinatorLayout, FrameLayout frameLayout4) {
        this.f429276a = finderPagerView;
        this.f429277b = imageView;
    }

    @Override // q5.a
    public View h() {
        return this.f429276a;
    }
}
