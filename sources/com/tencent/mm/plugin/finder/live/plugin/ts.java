package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.jq1;

/* loaded from: classes3.dex */
public final class ts extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f108455d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bu f108456e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ts(bu buVar, Continuation continuation) {
        super(2, continuation);
        this.f108456e = buVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ts(this.f108456e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ts) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f108455d;
        bu buVar = this.f108456e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f108455d = 1;
            obj = bu.t1(buVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        List singerList = (List) obj;
        if (!(singerList == null || singerList.isEmpty())) {
            com.tencent.mm.plugin.finder.live.widget.hw hwVar = (com.tencent.mm.plugin.finder.live.widget.hw) ((oh5.n) buVar.X).getValue();
            hwVar.getClass();
            kotlin.jvm.internal.o.g(singerList, "singerList");
            if (!singerList.isEmpty()) {
                View view = hwVar.f112018g;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveSingerListWidget", "updateSingerList", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveSingerListWidget", "updateSingerList", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                hwVar.f112016e.setVisibility(0);
                com.tencent.mm.plugin.finder.live.widget.v50 v50Var = hwVar.f112014c;
                ArrayList arrayList2 = (ArrayList) v50Var.f113391e;
                arrayList2.clear();
                if (!singerList.isEmpty()) {
                    arrayList2.add(new com.tencent.mm.plugin.finder.live.widget.q50(0, null));
                    ArrayList arrayList3 = new ArrayList(ph5.d0.q(singerList, 10));
                    Iterator it = singerList.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(new com.tencent.mm.plugin.finder.live.widget.q50(v50Var.f113392f, (jq1) it.next()));
                    }
                    arrayList2.addAll(arrayList3);
                    v50Var.notifyDataSetChanged();
                }
            }
            ea.i iVarK = buVar.F.k(1);
            if (iVarK != null) {
                iVarK.b();
            }
        }
        return oh5.f0.f319900a;
    }
}
