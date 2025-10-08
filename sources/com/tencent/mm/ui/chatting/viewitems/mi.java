package com.tencent.mm.ui.chatting.viewitems;

import android.content.res.Resources;
import com.tencent.mm.R;
import wq4.a21;
import wq4.jp1;

/* loaded from: classes7.dex */
public class mi implements s00.u0 {

    /* renamed from: a */
    public final /* synthetic */ rn0.o0 f191795a;

    /* renamed from: b */
    public final /* synthetic */ ph f191796b;

    /* renamed from: c */
    public final /* synthetic */ int f191797c;

    public mi(yh yhVar, rn0.o0 o0Var, ph phVar, int i16) {
        this.f191795a = o0Var;
        this.f191796b = phVar;
        this.f191797c = i16;
    }

    @Override // s00.u0
    public void onLiveStatusCallback(long j16, int i16, Object obj) throws Resources.NotFoundException {
        if (j16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemBizFrom", "query fail, liveId = 0", null);
        }
        rn0.o0 o0Var = this.f191795a;
        String str = o0Var.f347380g;
        ph phVar = this.f191796b;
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
                hVar.j(jp1Var, qhVar.f192184u, qhVar.f192185v);
            }
        }
        String string = "";
        if (z16) {
            a21 a21Var2 = (a21) obj;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(a21Var2.getString(4))) {
                string = a21Var2.getString(4);
            }
        }
        if (this.f191797c == 1) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                phVar.f192082l.f192183t.setVisibility(8);
                return;
            } else {
                phVar.f192082l.f192183t.setVisibility(0);
                phVar.f192082l.f192183t.setText(string);
                return;
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            phVar.f192082l.f192180q.setVisibility(8);
        } else {
            phVar.f192082l.f192180q.setVisibility(0);
            phVar.f192082l.f192180q.setText(string);
        }
    }
}
