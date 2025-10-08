package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class fu extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f97809d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tu f97810e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97811f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f97812g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu(View view, tu tuVar, c75.s0 s0Var, int i16) {
        super(1);
        this.f97809d = view;
        this.f97810e = tuVar;
        this.f97811f = s0Var;
        this.f97812g = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.plugin.finder.feed.kr it = (com.tencent.mm.plugin.finder.feed.kr) obj;
        kotlin.jvm.internal.o.g(it, "it");
        View view = this.f97809d;
        View viewFindViewById = view.findViewById(R.id.f42875lr0);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderStreamCardAlbumConvert$onCreateViewHolder$2$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/FinderStreamCardFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/convert/FinderStreamCardAlbumConvert$onCreateViewHolder$2$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/FinderStreamCardFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = view.findViewById(R.id.f42878lr3);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderStreamCardAlbumConvert$onCreateViewHolder$2$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/FinderStreamCardFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/convert/FinderStreamCardAlbumConvert$onCreateViewHolder$2$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/FinderStreamCardFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (!it.f101354f.isEmpty()) {
            tu tuVar = this.f97810e;
            c75.s0 s0Var = this.f97811f;
            tuVar.h(s0Var, it, s0Var.getAdapterPosition(), this.f97812g, true, null);
        }
        tu tuVar2 = this.f97810e;
        tuVar2.f98950w.f99036c = System.currentTimeMillis();
        tuVar2.f98941n = false;
        return oh5.f0.f319900a;
    }
}
