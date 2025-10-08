package com.tencent.mm.ui.chatting.component;

import android.util.Base64;
import java.util.HashSet;
import wq4.s06;

/* loaded from: classes4.dex */
public class x5 implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f188328d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d6 f188329e;

    public x5(d6 d6Var, com.tencent.mm.storage.i8 i8Var) {
        this.f188329e = d6Var;
        this.f188328d = i8Var;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "ChattingUI.appExposeReport";
    }

    @Override // java.lang.Runnable
    public void run() {
        int iT;
        d6 d6Var = this.f188329e;
        HashSet hashSet = d6Var.f187229h;
        com.tencent.mm.storage.i8 i8Var = this.f188328d;
        hashSet.add(Long.valueOf(i8Var.P0()));
        tv0.x xVar = new tv0.x();
        xVar.a("20MessageID", i8Var.P0() + ",");
        xVar.a("21MessageInnerType", i8Var.getType() + ",");
        xVar.a("22currChatName", i8Var.V0() + ",");
        xVar.a("23msgPostUserName", (i8Var.J0() == 1 ? nt0.w1.s() : d6Var.f186947d.A() ? (i8Var.j() == null || (iT = nt0.g9.t(i8Var.j())) == -1) ? "" : i8Var.j().substring(0, iT).trim() : i8Var.V0()) + ",");
        rn0.q qVarU = rn0.q.u(i8Var.j());
        if (qVarU == null) {
            return;
        }
        xVar.a("24AppId", qVarU.f347415d + ",");
        if (qVarU.V1 != null) {
            s06 s06Var = new s06();
            try {
                s06Var.parseFrom(Base64.decode(qVarU.V1, 0));
            } catch (Exception unused) {
            }
            if (s06Var.f409492f != null) {
                xVar.a("25SourceAppId", s06Var.f409492f.f407875d + ",");
            }
        }
        xVar.c();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13634, xVar);
    }
}
