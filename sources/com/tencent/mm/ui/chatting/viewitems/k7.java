package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import wq4.al2;

/* loaded from: classes4.dex */
public class k7 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ nx4.c f191630a;

    /* renamed from: b */
    public final /* synthetic */ pp2.i f191631b;

    /* renamed from: c */
    public final /* synthetic */ String f191632c;

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191633d;

    public k7(l7 l7Var, nx4.c cVar, pp2.i iVar, String str, com.tencent.mm.storage.i8 i8Var) {
        this.f191630a = cVar;
        this.f191631b = iVar;
        this.f191632c = str;
        this.f191633d = i8Var;
    }

    @Override // s65.n0
    public long getExposedId(View view) {
        return this.f191633d.getMsgId() + view.hashCode();
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        if (z16) {
            pp2.y9 y9Var = (pp2.y9) bv4.n0.c(pp2.y9.class);
            al2 al2VarAa = ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).aa(this.f191630a.g());
            pp2.i iVar = this.f191631b;
            ((wi2.o) y9Var).fa(ah0.v.Y(iVar.f329481b.getString(0)), iVar.f329481b.getString(8), 4, al2VarAa, null, false, null);
            com.tencent.mm.storage.i8 i8Var = this.f191633d;
            boolean zE4 = com.tencent.mm.storage.d3.E4(i8Var.V0());
            String str = this.f191632c;
            if (zE4) {
                str = str + "-" + i8Var.V0();
            }
            String str2 = str;
            int i16 = zE4 ? 2 : 1;
            ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).getClass();
            fk2.j0.f230371d.f(i16, 1, str2, null, iVar.f329481b.getString(0), iVar.f329481b.getInteger(29), this.f191632c, null, i8Var.getCreateTime(), ah0.v.t(i8Var.P0()));
        }
    }
}
