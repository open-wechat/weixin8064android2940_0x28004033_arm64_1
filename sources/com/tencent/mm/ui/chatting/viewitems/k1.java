package com.tencent.mm.ui.chatting.viewitems;

import android.os.Looper;
import android.util.Pair;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.NotifyGroupTodoEvent;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.gh5;

/* loaded from: classes7.dex */
public class k1 implements km.i0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f191614a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g0 f191615b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ nx4.c f191616c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191617d;

    public k1(boolean z16, g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        this.f191614a = z16;
        this.f191615b = g0Var;
        this.f191616c = cVar;
        this.f191617d = i8Var;
    }

    @Override // km.i0
    public void a() {
        Pair pair;
        Pair pair2;
        boolean z16 = !this.f191614a;
        g0 g0Var = this.f191615b;
        boolean z17 = g0Var instanceof a2;
        nx4.c cVar = this.f191616c;
        if (z17) {
            i1.t(z16, (a2) g0Var, cVar);
        } else if (g0Var instanceof cq) {
            dq.h(z16, (cq) g0Var, cVar);
        }
        com.tencent.mm.storage.i8 i8Var = this.f191617d;
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.roomTodo.RoomTodoHelp", "msginfo is null", null);
            pair2 = new Pair(Boolean.FALSE, "");
        } else {
            if (i8Var.B2()) {
                gh5 gh5Var = new gh5();
                gh5Var.f399917d = "related_msgid_" + i8Var.P0();
                gh5Var.f399918e = "roomannouncement@app.origin";
                gh5Var.f399919f = "";
                gh5Var.f399920g = nt0.kc.e();
                gh5Var.f399922i = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ayn);
                gh5Var.f399923m = v55.s0.c(i8Var);
                gh5Var.f399924n = i8Var.P0();
                gh5Var.f399925o = nt0.w1.s();
                ((nm.j) bv4.n0.c(nm.j.class)).sa().a(i8Var.V0(), 0, gh5Var);
                pair = new Pair(Boolean.TRUE, gh5Var.f399917d);
            } else {
                rn0.q qVarU = rn0.q.u(i8Var.j());
                if (qVarU == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.roomTodo.RoomTodoHelp", "content is null", null);
                    pair2 = new Pair(Boolean.FALSE, "");
                } else {
                    gh5 gh5Var2 = new gh5();
                    rn0.a aVar = (rn0.a) qVarU.x(rn0.a.class);
                    if (aVar == null || com.tencent.mm.sdk.platformtools.x8.K0(aVar.f347180t)) {
                        gh5Var2.f399917d = "related_msgid_" + i8Var.P0();
                    } else {
                        gh5Var2.f399917d = aVar.f347180t;
                    }
                    gh5Var2.f399918e = qVarU.f347430g2;
                    gh5Var2.f399919f = qVarU.f347426f2;
                    gh5Var2.f399920g = nt0.kc.e();
                    String str = qVarU.f347423f;
                    if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                        h21.b5 b5VarDa = ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).da(qVarU.f347430g2);
                        if (b5VarDa != null && !com.tencent.mm.sdk.platformtools.x8.K0(b5VarDa.field_nickname)) {
                            str = b5VarDa.field_nickname;
                        }
                    }
                    gh5Var2.f399922i = str;
                    gh5Var2.f399923m = v55.s0.c(i8Var);
                    gh5Var2.f399924n = i8Var.P0();
                    gh5Var2.f399925o = nt0.w1.s();
                    gh5Var2.f399926p = qVarU.f347450l2;
                    gh5Var2.f399927q = i8Var.V0();
                    ((nm.j) bv4.n0.c(nm.j.class)).sa().a(i8Var.V0(), 0, gh5Var2);
                    pair = new Pair(Boolean.TRUE, gh5Var2.f399917d);
                }
            }
            pair2 = pair;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsg", "handleTodoClickImp addtodo msgId(%s) result:%s", Long.valueOf(i8Var.P0()), pair2);
    }

    @Override // km.i0
    public void b() {
        gh5 gh5Var;
        boolean z16 = !this.f191614a;
        g0 g0Var = this.f191615b;
        boolean z17 = g0Var instanceof a2;
        nx4.c cVar = this.f191616c;
        if (z17) {
            i1.t(z16, (a2) g0Var, cVar);
        } else if (g0Var instanceof cq) {
            dq.h(z16, (cq) g0Var, cVar);
        }
        rm.e eVarFa = ((nm.j) bv4.n0.c(nm.j.class)).fa();
        com.tencent.mm.storage.i8 i8Var = this.f191617d;
        rm.c cVarG0 = eVarFa.G0(i8Var.V0(), i8Var.a2());
        if (cVarG0 != null) {
            Iterator it = ((ArrayList) cVarG0.S).iterator();
            while (it.hasNext()) {
                com.tencent.mm.storage.i8 i8VarH2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().H2(i8Var.V0(), ((Long) it.next()).longValue());
                i8VarH2.q3("");
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().vb(i8VarH2.getMsgId(), i8VarH2, true);
            }
            NotifyGroupTodoEvent notifyGroupTodoEvent = new NotifyGroupTodoEvent();
            dl.ql qlVar = notifyGroupTodoEvent.f51891g;
            qlVar.f213924a = 1;
            qlVar.f213926c = i8Var.a2();
            qlVar.f213925b = i8Var.V0();
            notifyGroupTodoEvent.b(Looper.getMainLooper());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomTodo.RoomTodoHelp", "recallTodoByClickMsg todoId:%s result:%s", i8Var.a2(), Boolean.valueOf(km.j0.i(cVarG0)));
            gh5Var = km.j0.b(cVarG0);
        } else {
            com.tencent.mm.storage.i8 i8VarH22 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().H2(i8Var.V0(), i8Var.P0());
            i8VarH22.q3("");
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().vb(i8VarH22.getMsgId(), i8VarH22, true);
            gh5Var = new gh5();
            gh5Var.f399917d = i8Var.a2();
            rn0.q qVarU = rn0.q.u(i8Var.j());
            if (qVarU == null) {
                gh5Var.f399918e = "";
                gh5Var.f399919f = "";
                gh5Var.f399922i = "";
            } else {
                gh5Var.f399918e = qVarU.f347430g2;
                gh5Var.f399919f = qVarU.f347426f2;
                gh5Var.f399922i = qVarU.f347423f;
            }
            gh5Var.f399920g = (int) (i8Var.getCreateTime() / 10000);
            gh5Var.f399923m = v55.s0.c(i8Var);
            gh5Var.f399924n = i8Var.P0();
            gh5Var.f399925o = "";
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomTodo.RoomTodoHelp", "recallTodoByClickMsg todoId:%s", i8Var.a2());
        }
        ((nm.j) bv4.n0.c(nm.j.class)).sa().a(i8Var.V0(), 1, gh5Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsg", "handleTodoClickImp recall msgId(%s) result:%s", Long.valueOf(i8Var.P0()), new Pair(Boolean.TRUE, i8Var.a2()));
    }
}
