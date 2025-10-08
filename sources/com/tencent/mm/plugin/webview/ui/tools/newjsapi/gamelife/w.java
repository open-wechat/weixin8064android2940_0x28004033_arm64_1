package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import gl.d4;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import ph5.c1;

/* loaded from: classes7.dex */
public final class w implements dw2.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LinkedList f176074a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f176075b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LinkedList f176076c;

    public w(LinkedList linkedList, com.tencent.mm.ipcinvoker.r rVar, LinkedList linkedList2) {
        this.f176074a = linkedList;
        this.f176075b = rVar;
        this.f176076c = linkedList2;
    }

    @Override // dw2.x
    public final void a(Map map) {
        LinkedList linkedList;
        Iterator it = this.f176074a.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            linkedList = this.f176076c;
            if (!zHasNext) {
                break;
            }
            dw2.u uVar = (dw2.u) map.get((String) it.next());
            if (uVar != null) {
                hw2.m mVar = (hw2.m) uVar;
                linkedList.add(c1.j(new oh5.l(d4.COL_USERNAME, mVar.y0()), new oh5.l("nickname", mVar.field_nickname), new oh5.l("avatarUrl", mVar.field_avatarURL)));
            }
        }
        com.tencent.mm.ipcinvoker.r rVar = this.f176075b;
        if (rVar != null) {
            rVar.a(new GetGamelifeContactData(linkedList, "get contact ok", true));
        }
    }
}
