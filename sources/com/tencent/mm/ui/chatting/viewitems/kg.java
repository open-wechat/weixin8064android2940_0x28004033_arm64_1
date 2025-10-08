package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.view.View;
import gf5.n20;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class kg implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f191648d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n20 f191649e;

    public kg(nx4.c cVar, n20 n20Var) {
        this.f191648d = cVar;
        this.f191649e = n20Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgTingMusic$TingMusicItemHolder$Companion$updateMusicSource$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        mg mgVar = ng.f191876h;
        Activity activityG = this.f191648d.g();
        kotlin.jvm.internal.o.f(activityG, "getContext(...)");
        String finderUsername = this.f191649e.getFinderUsername();
        kotlin.jvm.internal.o.f(finderUsername, "getFinderUsername(...)");
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new ig(activityG, finderUsername, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgTingMusic$TingMusicItemHolder$Companion$updateMusicSource$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
