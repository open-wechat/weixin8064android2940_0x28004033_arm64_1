package com.tencent.mm.plugin.finder.presenter.contract;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.plugin.finder.view.FinderCommentAdVideoView;
import com.tencent.mm.plugin.finder.view.FinderCommentDrawer;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import fn2.c;
import gj2.a;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import pp2.xa;
import sf2.y0;
import tn2.n;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/CommentDrawerContract;", "", "()V", "CloseDrawerCallback", "NPresenter", "plugin-finder_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class CommentDrawerContract {

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001\u00a8\u0006\u0002\u00c0\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/CommentDrawerContract$CloseDrawerCallback;", "", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    public interface CloseDrawerCallback {

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class DefaultImpls {
        }

        void a(int i16, List list, boolean z16);
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003\u00c0\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/CommentDrawerContract$NPresenter;", "Lgj2/a;", "Ltn2/n;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    public interface NPresenter extends a {

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class DefaultImpls {
        }

        static /* synthetic */ void a0(NPresenter nPresenter, Context context, y0 y0Var, int i16, xa xaVar, int i17, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: modComment");
            }
            if ((i17 & 8) != 0) {
                xaVar = null;
            }
            nPresenter.D(context, y0Var, i16, xaVar);
        }

        void A(y0 y0Var);

        void B(y0 y0Var, boolean z16);

        boolean C(int i16);

        void D(Context context, y0 y0Var, int i16, xa xaVar);

        void E(ImageView imageView, int i16);

        int F();

        void G();

        void H(y0 y0Var, int i16, xa xaVar);

        int I();

        void K(y0 y0Var, boolean z16);

        String N();

        void O(View view, y0 y0Var);

        boolean P();

        void Q(FinderCommentDrawer finderCommentDrawer, n nVar, FinderItem finderItem, CloseDrawerCallback closeDrawerCallback, int i16, boolean z16, long j16, ld0 ld0Var, boolean z17, boolean z18, long j17, boolean z19, boolean z26, boolean z27, int i17);

        BaseFinderFeed S();

        void T(long j16);

        boolean U();

        int W();

        boolean X();

        void Z(View view, y0 y0Var);

        WxRecyclerAdapter a(Context context);

        m2 b(Context context);

        boolean c0();

        void d(int i16);

        FinderCommentAdVideoView e0();

        c g();

        void g0(View view, y0 y0Var);

        int getCommentScene();

        int h();

        FinderItem i0();

        boolean j();

        void j0(boolean z16);

        boolean l(y0 y0Var, boolean z16);

        void m(int i16);

        HashSet p();

        boolean q();

        void u(View view, int i16);

        void w(View view, y0 y0Var);

        void y(int i16);

        y0 z(long j16);
    }
}
