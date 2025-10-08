package com.tencent.mm.ui.chatting.component.biz;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import nt0.n8;

/* loaded from: classes7.dex */
public class b0 implements bu0.v {

    /* renamed from: d */
    public final /* synthetic */ a f187089d;

    public b0(a aVar) {
        this.f187089d = aVar;
    }

    @Override // bu0.v
    public void a(bu0.u uVar) {
        String str;
        if (uVar == null || uVar.f17949a != bu0.t.UPDATE || (str = uVar.f17950b) == null || !str.equals(this.f187089d.f186947d.v())) {
            return;
        }
        d3 d3VarN = ((o3) n8.b().r()).n(uVar.f17950b, true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) == 0) {
            m2.j("MicroMsg.ChattingUI.BizComponent", "Get contact from db return null.(username : %s)", uVar.f17950b);
        } else {
            x3.h(new a0(this, uVar, d3VarN));
        }
    }
}
