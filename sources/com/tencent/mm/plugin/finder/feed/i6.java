package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;
import wq4.al2;

/* loaded from: classes2.dex */
public final class i6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f101115d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f101116e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f101117f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TextView f101118g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.kk f101119h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ al2 f101120i;

    public i6(b7 b7Var, TextView textView, Context context, TextView textView2, com.tencent.mm.plugin.finder.view.kk kkVar, al2 al2Var) {
        this.f101115d = b7Var;
        this.f101116e = textView;
        this.f101117f = context;
        this.f101118g = textView2;
        this.f101119h = kkVar;
        this.f101120i = al2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        String string2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$showCommentSelectPopupWindow$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b7 b7Var = this.f101115d;
        g7 g7Var = b7Var.Y;
        if (!(g7Var != null && g7Var.a())) {
            b7.t0(this.f101115d, false, 0, 1, 3, null);
            Context context = this.f101117f;
            this.f101116e.setTextColor(context.getResources().getColor(R.color.f35342m));
            this.f101118g.setTextColor(context.getResources().getColor(R.color.abw));
            this.f101119h.dismiss();
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            oh5.l[] lVarArr = new oh5.l[5];
            FinderItem finderItem = b7Var.f100478i;
            if (finderItem == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            lVarArr[0] = new oh5.l("feed_id", ah0.v.t(finderItem.getId()));
            String str = "";
            al2 al2Var = this.f101120i;
            if (al2Var == null || (string = al2Var.getString(1)) == null) {
                string = "";
            }
            lVarArr[1] = new oh5.l("finder_context_id", string);
            if (al2Var != null && (string2 = al2Var.getString(2)) != null) {
                str = string2;
            }
            lVarArr[2] = new oh5.l("finder_tab_context_id", str);
            lVarArr[3] = new oh5.l("comment_scene", al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : null);
            lVarArr[4] = new oh5.l("comment_area_filter_type", 1);
            ((kq1.a) vVar).gc("finder_comment_area_filter", "view_clk", ph5.c1.j(lVarArr), 1, false);
        }
        g7 g7Var2 = b7Var.Y;
        if (g7Var2 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.CommentSelectCache", "setPublic ori type=" + g7Var2.f100931a, null);
            g7Var2.f100931a = f7.f100845d;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$showCommentSelectPopupWindow$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
