package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public final class t implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f176071a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f176072b;

    public t(List list, com.tencent.mm.ipcinvoker.r rVar) {
        this.f176071a = list;
        this.f176072b = rVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        LinkedList session_info_list = ((ew2.g) ((com.tencent.mm.modelbase.f) obj).f66523d).f224376d;
        kotlin.jvm.internal.o.f(session_info_list, "session_info_list");
        ArrayList arrayList = new ArrayList();
        Iterator it = session_info_list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((ew2.o) next).f224396m == 1) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            arrayList2.add(((ew2.o) it5.next()).f224390d);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : this.f176071a) {
            if (arrayList2.contains(((GamelifeConversationData) obj2).f176009d)) {
                arrayList3.add(obj2);
            }
        }
        GetGamelifeConversationData getGamelifeConversationData = new GetGamelifeConversationData(arrayList3, "get conversationList", true);
        com.tencent.mm.ipcinvoker.r rVar = this.f176072b;
        if (rVar == null) {
            return null;
        }
        rVar.a(getGamelifeConversationData);
        return oh5.f0.f319900a;
    }
}
