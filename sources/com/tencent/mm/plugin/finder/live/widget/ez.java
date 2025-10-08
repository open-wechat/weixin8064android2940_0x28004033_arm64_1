package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.iz0;
import wq4.th1;
import wq4.up0;

/* loaded from: classes14.dex */
public final class ez extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f111729d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveVisitorActiveDetailWidget f111730e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ th1 f111731f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez(m82.h hVar, Continuation continuation, FinderLiveVisitorActiveDetailWidget finderLiveVisitorActiveDetailWidget, th1 th1Var) {
        super(2, continuation);
        this.f111729d = hVar;
        this.f111730e = finderLiveVisitorActiveDetailWidget;
        this.f111731f = th1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ez(this.f111729d, continuation, this.f111730e, this.f111731f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ez ezVar = (ez) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        ezVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        LinkedList list;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        iz0 iz0Var = (iz0) ((m82.i) this.f111729d).f303345b;
        FinderLiveVisitorActiveDetailWidget finderLiveVisitorActiveDetailWidget = this.f111730e;
        String str = finderLiveVisitorActiveDetailWidget.f111184d;
        StringBuilder sb6 = new StringBuilder("showDetailWidget success nick: ");
        FinderContact finderContact = (FinderContact) this.f111731f.getCustom(0);
        sb6.append(finderContact != null ? finderContact.getNickname() : null);
        sb6.append(" audience_live_info: ");
        up0 up0Var = (up0) iz0Var.getCustom(1);
        sb6.append(up0Var != null ? up0Var.toJSON() : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        up0 up0Var2 = (up0) iz0Var.getCustom(1);
        if (up0Var2 != null && (list = up0Var2.getList(0)) != null) {
            if (list.size() > 0) {
                finderLiveVisitorActiveDetailWidget.getClass();
                if (list.size() > 0) {
                    View view = finderLiveVisitorActiveDetailWidget.f111186f;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorActiveDetailWidget", "showItemWidget", "(Ljava/util/LinkedList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorActiveDetailWidget", "showItemWidget", "(Ljava/util/LinkedList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    finderLiveVisitorActiveDetailWidget.f111187g.setVisibility(0);
                    androidx.recyclerview.widget.k kVar = finderLiveVisitorActiveDetailWidget.f111188h.f7856d;
                    int i16 = kVar.f7805f + 1;
                    kVar.f7805f = i16;
                    List list2 = kVar.f7803d;
                    if (list != list2) {
                        if (list2 == null) {
                            kVar.f7803d = list;
                            kVar.f7804e = Collections.unmodifiableList(list);
                            kVar.f7800a.b(0, list.size());
                        } else {
                            kVar.f7801b.f7711a.execute(new androidx.recyclerview.widget.i(kVar, list2, list, i16));
                        }
                    }
                } else {
                    finderLiveVisitorActiveDetailWidget.setVisibility(8);
                }
            } else {
                finderLiveVisitorActiveDetailWidget.setVisibility(8);
            }
        }
        return oh5.f0.f319900a;
    }
}
