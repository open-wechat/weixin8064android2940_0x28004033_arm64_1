package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import com.tencent.mm.plugin.finder.view.FinderCollapsibleTextView;
import com.tencent.mm.plugin.finder.view.FinderInterceptFrameLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class a7 extends l1 {

    /* renamed from: e, reason: collision with root package name */
    public final CommentDrawerContract.NPresenter f97350e;

    /* renamed from: f, reason: collision with root package name */
    public final BaseFinderFeed f97351f;

    public a7(CommentDrawerContract.NPresenter presenter, BaseFinderFeed feedObj) {
        kotlin.jvm.internal.o.g(presenter, "presenter");
        kotlin.jvm.internal.o.g(feedObj, "feedObj");
        this.f97350e = presenter;
        this.f97351f = feedObj;
    }

    public final void G(c75.s0 s0Var, sf2.y0 y0Var) {
        C(s0Var, this.f97351f.getFeedObject(), y0Var);
        s0Var.n(R.id.tew).setOnClickListener(new f6(s0Var, y0Var, this));
    }

    public final void H(View view, String str, sf2.y0 y0Var, boolean z16) {
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedCommentLevel2Convert", "initTipsLayout", "(Landroid/view/View;Ljava/lang/String;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentLevel2Convert", "initTipsLayout", "(Landroid/view/View;Ljava/lang/String;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((TextView) view.findViewById(R.id.mvi)).setText(str);
        View viewFindViewById = view.findViewById(R.id.mvf);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedCommentLevel2Convert", "initTipsLayout", "(Landroid/view/View;Ljava/lang/String;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentLevel2Convert", "initTipsLayout", "(Landroid/view/View;Ljava/lang/String;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = view.findViewById(R.id.mvh);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedCommentLevel2Convert", "initTipsLayout", "(Landroid/view/View;Ljava/lang/String;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentLevel2Convert", "initTipsLayout", "(Landroid/view/View;Ljava/lang/String;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setOnClickListener(new g6(viewFindViewById, viewFindViewById2, this, y0Var, z16));
    }

    public final boolean I() {
        return this.f97350e.I() == 2;
    }

    public final void J(sf2.y0 y0Var, c75.s0 s0Var, boolean z16) {
        oh5.f0 f0Var;
        wq4.mj bizInfo = y0Var.f355659d.getBizInfo();
        if (bizInfo != null) {
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            String string = bizInfo.getString(0);
            String str = string == null ? "" : string;
            CommentDrawerContract.NPresenter nPresenter = this.f97350e;
            sf2.g0.b(y0Var, context, str, nPresenter.getCommentScene(), nPresenter.i0(), "");
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            String strE1 = y0Var.f355659d.e1();
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            sf2.g0.d(y0Var, strE1, context2, "");
        }
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        Context context3 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        f3Var.gf(context3, y0Var.f355659d.field_feedId, true, true, 1, z16);
    }

    public final void K(boolean z16, c75.s0 s0Var) {
        WeImageView weImageView = (WeImageView) s0Var.n(R.id.a_z);
        View viewN = s0Var.n(R.id.iht);
        boolean[] zArr = {false};
        viewN.setOnTouchListener(new y6(zArr));
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        int iS = s(context, z16, this.f97350e);
        weImageView.setImageResource(z16 ? R.raw.icons_filled_good : R.raw.icons_outlined_star_new);
        weImageView.setIconColor(iS);
        ViewGroup.LayoutParams layoutParams = weImageView.getLayoutParams();
        if (layoutParams != null) {
            int iH = is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36506cn);
            layoutParams.width = iH;
            layoutParams.height = iH;
        }
        viewN.setOnClickListener(new z6(s0Var, this, zArr));
    }

    @Override // c75.r
    public int e() {
        return R.layout.f43934d;
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x06c4  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0708  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0732  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0737  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0750  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x075d  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x076b  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0780  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x07bc  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x07c0  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x07d7  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0817  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0821  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0833  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x08a9  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x08e0  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0924  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0974  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0b0f  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0b6d  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0c58  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x040c  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r50, c75.c r51, int r52, int r53, boolean r54, java.util.List r55) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 3825
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.a7.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) throws Exception {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        FinderCollapsibleTextView finderCollapsibleTextView = (FinderCollapsibleTextView) holder.n(R.id.c6d);
        finderCollapsibleTextView.setLimitLine(4);
        finderCollapsibleTextView.setCollapse(true);
        finderCollapsibleTextView.e(false, true);
        finderCollapsibleTextView.setOnCollapse(new w6(holder, this));
        FinderInterceptFrameLayout finderInterceptFrameLayout = (FinderInterceptFrameLayout) holder.n(R.id.rrw);
        if (finderInterceptFrameLayout != null) {
            finderInterceptFrameLayout.setInterceptListener(new x6(this));
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(holder.n(R.id.a_z), "finder_feed_second_comment_awesome_iv");
        WeImageView weImageView = (WeImageView) holder.n(R.id.f43060tu0);
        if (weImageView != null) {
            Object tag = weImageView.getTag();
            Boolean bool = Boolean.TRUE;
            if (kotlin.jvm.internal.o.b(tag, bool)) {
                return;
            }
            weImageView.setTag(bool);
            weImageView.post(new h12.a(weImageView));
        }
    }
}
