package com.tencent.mm.ui.chatting.viewitems;

import android.content.res.Resources;
import com.tencent.mm.R;
import wq4.a21;
import wq4.jp1;

/* loaded from: classes7.dex */
public class ai implements s00.u0 {

    /* renamed from: a */
    public final /* synthetic */ rn0.o0 f190600a;

    /* renamed from: b */
    public final /* synthetic */ ph f190601b;

    public ai(yh yhVar, rn0.o0 o0Var, ph phVar) {
        this.f190600a = o0Var;
        this.f190601b = phVar;
    }

    @Override // s00.u0
    public void onLiveStatusCallback(long j16, int i16, Object obj) throws Resources.NotFoundException {
        if (j16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemBizFrom", "query fail, liveId = 0", null);
        }
        rn0.o0 o0Var = this.f190600a;
        String str = o0Var.f347380g;
        ph phVar = this.f190601b;
        if (!str.equals(phVar.f192082l.f191989a.getTag(R.id.bph))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemBizFrom", "recycled", null);
            return;
        }
        boolean z16 = obj instanceof a21;
        if (z16) {
            a21 a21Var = (a21) obj;
            if (((jp1) a21Var.getCustom(1)) != null) {
                jp1 jp1Var = (jp1) a21Var.getCustom(1);
                ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).H(o0Var.f347380g, jp1Var);
                xi1.h hVar = xi1.h.f423997a;
                qh qhVar = phVar.f192082l;
                hVar.j(jp1Var, qhVar.f192173j, qhVar.f192174k);
            }
        }
        String string = "";
        if (z16) {
            a21 a21Var2 = (a21) obj;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(a21Var2.getString(4))) {
                string = a21Var2.getString(4);
            }
        }
        phVar.f192082l.f192172i.setText(string);
    }
}
