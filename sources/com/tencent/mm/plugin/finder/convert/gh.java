package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.hx;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.yx;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class gh implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ji f97873d;

    /* renamed from: e */
    public final /* synthetic */ int f97874e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f97875f;

    /* renamed from: g */
    public final /* synthetic */ sf2.l1 f97876g;

    public gh(ji jiVar, int i16, c75.s0 s0Var, sf2.l1 l1Var) {
        this.f97873d = jiVar;
        this.f97874e = i16;
        this.f97875f = s0Var;
        this.f97876g = l1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        BaseFeedLoader baseFeedLoader;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedPlaceHolderConvert$bindEnableRecommend$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ji jiVar = this.f97873d;
        com.tencent.mm.plugin.finder.feed.j8 j8Var = jiVar.f98099f;
        yx yxVar = j8Var instanceof yx ? (yx) j8Var : null;
        if (yxVar != null) {
            k32.q.f286040e.s(yxVar.f105314g, yxVar.C.getDataListJustForAdapter(), new hx(yxVar));
            yxVar.f105327r1 = Integer.valueOf(this.f97874e);
        }
        com.tencent.mm.plugin.finder.feed.j8 j8Var2 = jiVar.f98099f;
        com.tencent.mm.plugin.finder.ui.zk zkVar = j8Var2 instanceof com.tencent.mm.plugin.finder.ui.zk ? (com.tencent.mm.plugin.finder.ui.zk) j8Var2 : null;
        if (zkVar != null && (baseFeedLoader = zkVar.f101244s) != null) {
            k32.q.f286040e.s(zkVar.f101370d, baseFeedLoader.getDataListJustForAdapter(), new com.tencent.mm.plugin.finder.ui.wk(zkVar));
        }
        Context context = this.f97875f.f20431e;
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.f198353c = context.getString(R.string.ikb);
        b4Var.b(R.raw.toast_ok);
        b4Var.c();
        this.f97876g.f355446d = true;
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedPlaceHolderConvert$bindEnableRecommend$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
