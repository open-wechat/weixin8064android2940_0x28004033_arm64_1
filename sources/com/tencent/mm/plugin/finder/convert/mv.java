package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.c31;
import wq4.p82;
import wq4.w82;

/* loaded from: classes2.dex */
public final class mv extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f98360d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f98361e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f98362f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f98363g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f98364h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.v1 f98365i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ArrayList f98366m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mv(com.tencent.mm.modelbase.f fVar, kotlin.jvm.internal.h0 h0Var, RefreshLoadMoreLayout refreshLoadMoreLayout, View view, Context context, com.tencent.mm.ui.widget.dialog.v1 v1Var, ArrayList arrayList) {
        super(0);
        this.f98360d = fVar;
        this.f98361e = h0Var;
        this.f98362f = refreshLoadMoreLayout;
        this.f98363g = view;
        this.f98364h = context;
        this.f98365i = v1Var;
        this.f98366m = arrayList;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList list;
        LinkedList list2;
        LinkedList<p82> list3;
        com.tencent.mm.modelbase.f fVar = this.f98360d;
        int i16 = fVar.f66520a;
        Context context = this.f98364h;
        if (i16 == 0 && fVar.f66521b == 0) {
            c31 c31Var = (c31) fVar.f66523d;
            this.f98361e.f292782d = c31Var.getByteString(2);
            w82 w82Var = (w82) ((c31) fVar.f66523d).getCustom(1);
            int size = 0;
            if (w82Var != null && (list3 = w82Var.getList(0)) != null) {
                ArrayList arrayList = new ArrayList();
                for (p82 p82Var : list3) {
                    dl2.x xVar = dl2.y.f214881a;
                    kotlin.jvm.internal.o.d(p82Var);
                    arrayList.add(xVar.k(1, p82Var, np2.c.e(context)));
                }
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new sf2.x((gl.dd) it.next()));
                }
                this.f98366m.addAll(arrayList2);
            }
            StringBuilder sb6 = new StringBuilder("refresh mentionList: ");
            w82 w82Var2 = (w82) ((c31) fVar.f66523d).getCustom(1);
            sb6.append((w82Var2 == null || (list2 = w82Var2.getList(0)) == null) ? null : Integer.valueOf(list2.size()));
            com.tencent.mm.sdk.platformtools.m2.j("FinderSupportAggregatedMsgConvert", sb6.toString(), null);
            RefreshLoadMoreLayout refreshLoadMoreLayout = this.f98362f;
            androidx.recyclerview.widget.c2 adapter = refreshLoadMoreLayout.getRecyclerView().getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
            View view = this.f98363g;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderSupportAggregatedMsgConvert$showAggregatedMentionList$1$5$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/convert/FinderSupportAggregatedMsgConvert$showAggregatedMentionList$1$5$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (c31Var.getInteger(6) == 1) {
                w82 w82Var3 = (w82) c31Var.getCustom(1);
                if (w82Var3 != null && (list = w82Var3.getList(0)) != null) {
                    size = list.size();
                }
                refreshLoadMoreLayout.P(size);
            } else {
                RefreshLoadMoreLayout.I(refreshLoadMoreLayout, null, 1, null);
            }
        } else {
            tw4.u7.m(context, fVar.f66522c);
            this.f98365i.o();
        }
        return oh5.f0.f319900a;
    }
}
