package com.tencent.mm.ui.chatting.component;

import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class hg implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f187507a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f187508b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ mg f187509c;

    public hg(mg mgVar, com.tencent.mm.storage.i8 i8Var, String str) {
        this.f187509c = mgVar;
        this.f187507a = i8Var;
        this.f187508b = str;
    }

    @Override // a65.a
    public Object call(Object obj) throws Resources.NotFoundException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.RevokeMsgComponent", "errCode:%d, retType:%d, errMsg:%s", Integer.valueOf(fVar.f66521b), Integer.valueOf(fVar.f66520a), fVar.f66522c);
        this.f187509c.f186947d.b();
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            com.tencent.mm.storage.i8 i8Var = this.f187507a;
            i8Var.t1(i8Var.F | 4);
            String string = this.f187509c.f186947d.q().getString(R.string.b5l);
            String str = "  " + com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.g3_);
            com.tencent.mm.storage.i8 i8Var2 = this.f187507a;
            com.tencent.mm.modelsimple.d1.L(string, str, i8Var2, i8Var2.Q0());
            this.f187507a.y1("");
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().sb(this.f187507a.getMsgId(), this.f187507a);
            nt0.s1.F(this.f187509c.f186947d.v(), this.f187508b);
            rd5.u0 u0Var = rd5.t0.f344539d;
            gg ggVar = new gg(this);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.w(ggVar, 300000L, null);
        } else {
            tw4.e1.x(this.f187509c.f186947d.g(), fVar.f66522c, "", this.f187509c.f186947d.q().getString(R.string.b5m), new fg(this));
        }
        return null;
    }
}
