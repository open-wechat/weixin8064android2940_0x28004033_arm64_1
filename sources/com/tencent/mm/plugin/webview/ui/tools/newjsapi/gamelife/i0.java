package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import gj4.x2;
import gj4.y2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import ph5.b1;

/* loaded from: classes6.dex */
public final class i0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176059d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f176060e;

    public i0(gj4.j jVar, y2 y2Var) {
        this.f176059d = jVar;
        this.f176060e = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        GetGamelifeContactData getGamelifeContactData = (GetGamelifeContactData) obj;
        boolean z16 = getGamelifeContactData.f176021f;
        y2 y2Var = this.f176060e;
        gj4.j jVar = this.f176059d;
        String str = getGamelifeContactData.f176020e;
        if (!z16) {
            jVar.f247399d.c(y2Var.f247558c, "gamelifeManager fail" + str, null);
            return;
        }
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = getGamelifeContactData.f176019d;
        if (linkedList2 != null) {
            Iterator it = linkedList2.iterator();
            while (it.hasNext()) {
                linkedList.add(x2.b((Map) it.next()));
            }
        }
        Map mapD = b1.d(new oh5.l("contacts", linkedList));
        jVar.f247399d.c(y2Var.f247558c, "gamelifeManager success" + str, mapD);
    }
}
