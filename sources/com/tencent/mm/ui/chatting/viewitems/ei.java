package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.R;
import wq4.a21;
import wq4.jp1;

/* loaded from: classes7.dex */
public class ei implements s00.u0 {

    /* renamed from: a */
    public final /* synthetic */ rn0.o0 f190935a;

    /* renamed from: b */
    public final /* synthetic */ nh f190936b;

    /* renamed from: c */
    public final /* synthetic */ String f190937c;

    public ei(yh yhVar, rn0.o0 o0Var, nh nhVar, String str) {
        this.f190935a = o0Var;
        this.f190936b = nhVar;
        this.f190937c = str;
    }

    @Override // s00.u0
    public void onLiveStatusCallback(long j16, int i16, Object obj) throws Exception {
        if (j16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemBizFrom", "query fail, liveId = 0", null);
        }
        rn0.o0 o0Var = this.f190935a;
        String str = o0Var.f347380g;
        nh nhVar = this.f190936b;
        if (!str.equals(nhVar.f191887d.getTag(R.id.bph))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemBizFrom", "recycled", null);
            return;
        }
        if (obj instanceof a21) {
            a21 a21Var = (a21) obj;
            if (((jp1) a21Var.getCustom(1)) != null) {
                ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).H(o0Var.f347380g, (jp1) a21Var.getCustom(1));
                xi1.h.f423997a.k((jp1) a21Var.getCustom(1), nhVar.f191887d, this.f190937c);
            }
        }
    }
}
