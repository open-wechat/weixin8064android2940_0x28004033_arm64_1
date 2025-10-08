package com.tencent.mm.ui.chatting.component;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class bc implements nt0.y7 {

    /* renamed from: a */
    public final /* synthetic */ String f187044a;

    /* renamed from: b */
    public final /* synthetic */ cc f187045b;

    public bc(cc ccVar, String str) {
        this.f187045b = ccVar;
        this.f187044a = str;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) {
        String str2;
        cc ccVar = this.f187045b;
        xp4.a aVar = new xp4.a(ccVar.f187173e.f186947d.g(), new ac(this));
        LinkedList linkedList = new LinkedList();
        linkedList.add(3);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(ccVar.f187173e.f188109h, true);
        String str3 = "";
        if (d3VarN != null && (str2 = d3VarN.f248426y1) != null) {
            str3 = str2;
        }
        aVar.m(str3);
        aVar.f425881z = true;
        aVar.a(ccVar.f187173e.f188109h, this.f187044a, linkedList);
    }
}
