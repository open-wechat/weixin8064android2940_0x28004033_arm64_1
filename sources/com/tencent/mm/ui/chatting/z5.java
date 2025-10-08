package com.tencent.mm.ui.chatting;

import android.view.View;
import com.tencent.mm.ui.chatting.viewitems.gt;
import wq4.fa0;

/* loaded from: classes7.dex */
public class z5 extends q5 {
    @Override // com.tencent.mm.ui.chatting.q5
    public void a(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        gt gtVar = (gt) view.getTag();
        String str = gtVar.f191158p;
        String str2 = gtVar.f191159q;
        String str3 = gtVar.f191160r;
        String str4 = gtVar.f191163u;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmotionSetClickListener", "setKey is null.", null);
            return;
        }
        fa0 fa0Var = new fa0();
        fa0Var.f398914d = str4;
        fa0Var.f398916f = str;
        fa0Var.f398917g = str2;
        fa0Var.f398915e = str3;
        vj.a0 a0Var = new vj.a0(fa0Var);
        com.tencent.mm.feature.emoji.api.p6 p6Var = (com.tencent.mm.feature.emoji.api.p6) bv4.n0.c(com.tencent.mm.feature.emoji.api.p6.class);
        if (p6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.EmotionSetClickListener", "unable to get emoticon liteapp feature service", null);
        } else {
            ((com.tencent.mm.feature.emoji.t3) p6Var).aa(cVar.g(), a0Var);
        }
    }
}
