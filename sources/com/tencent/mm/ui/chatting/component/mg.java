package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Looper;
import com.tencent.mm.R;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.mm.ui.chatting.ChattingUIFragment;
import com.tencent.mm.ui.chatting.RevokeMsgListener;
import java.lang.ref.WeakReference;
import java.util.Map;
import wq4.fg5;
import wq4.gg5;
import wq4.lg5;

@ym.c(exportInterface = hx4.j1.class)
/* loaded from: classes7.dex */
public class mg extends a implements hx4.j1, com.tencent.mm.modelbase.u0 {

    /* renamed from: e */
    public final IListener f187786e = new RevokeMsgListener(com.tencent.mm.ui.chatting.jb.CHATTING_ITEM_VIDEO, null);

    /* renamed from: f */
    public com.tencent.mm.ui.widget.dialog.g0 f187787f = null;

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        nt0.n8.e().a(594, this);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        this.f187786e.dead();
        nt0.n8.e().s(594, this);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        nt0.n8.e().s(594, this);
    }

    public void i0(com.tencent.mm.storage.i8 i8Var, String str) throws Resources.NotFoundException {
        com.tencent.mm.ui.widget.dialog.r3 r3Var;
        Map mapC;
        if (i8Var.getType() == 1107296305 && (mapC = com.tencent.mm.sdk.platformtools.da.c(i8Var.Q0(), "msg", null)) != null) {
            String str2 = (String) mapC.get(".msg.appmsg.announcement_id");
            String str3 = "" + nt0.v1.a(nt0.w1.s(), i8Var.getCreateTime()).hashCode();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.RevokeMsgComponent", "revoke announcement, msgID:%s, clientId:%s, announcementID:%s, chatroomName:%s", Long.valueOf(i8Var.P0()), str3, str2, i8Var.V0());
            fg5 fg5Var = new fg5();
            fg5Var.f399059d = i8Var.P0();
            fg5Var.f399062g = str3;
            fg5Var.f399060e = i8Var.V0();
            fg5Var.f399061f = str2;
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66577d = 8006;
            lVar.f66576c = "/cgi-bin/micromsg-bin/revokechatroomannouncement";
            lVar.f66574a = fg5Var;
            lVar.f66575b = new gg5();
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
            iVar.k(oVarA);
            iVar.j().s(new hg(this, i8Var, str2));
            nx4.c cVar = this.f186947d;
            cVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingContext", "[isShowDialog]", null);
            com.tencent.mm.ui.widget.dialog.r3 r3Var2 = ((ChattingUIFragment) cVar.f315265m).f186641u;
            if (r3Var2 != null && r3Var2.isShowing()) {
                return;
            }
            nx4.c cVar2 = this.f186947d;
            cVar2.S(cVar2.g(), null, this.f186947d.q().getString(R.string.b5q), true, true, new ig(this, i8Var, iVar));
            return;
        }
        o80.k kVar = o80.k.f317304a;
        nx4.c chattingContext = this.f186947d;
        kotlin.jvm.internal.o.g(chattingContext, "chattingContext");
        com.tencent.mm.storage.i8 i8VarN = sn0.g0.U0.n(i8Var.V0(), i8Var.getMsgId());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingContext", "[isShowDialog]", null);
        com.tencent.mm.ui.widget.dialog.r3 r3Var3 = ((ChattingUIFragment) chattingContext.f315265m).f186641u;
        if (r3Var3 != null && r3Var3.isShowing()) {
            return;
        }
        String string = chattingContext.q().getString(R.string.b5s);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        o80.k.f317305b = new WeakReference(tw4.e1.P(chattingContext.g(), null, chattingContext.q().getString(R.string.b5q), true, false, null));
        WeakReference weakReference = new WeakReference(chattingContext);
        StringBuilder sb6 = new StringBuilder("reqRevoke() called with: msgId:");
        sb6.append(i8VarN != null ? Long.valueOf(i8VarN.getMsgId()) : null);
        sb6.append(" msgSvrId:");
        sb6.append(i8VarN != null ? Long.valueOf(i8VarN.P0()) : null);
        sb6.append(" type:");
        sb6.append(i8VarN != null ? Integer.valueOf(i8VarN.getType()) : null);
        sb6.append(" status:");
        sb6.append(i8VarN != null ? Integer.valueOf(i8VarN.S0()) : null);
        sb6.append(", revokeTicket = ");
        sb6.append(str);
        sb6.append(", synchFlag:");
        sb6.append(i8VarN != null ? Integer.valueOf(i8VarN.k2()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MMRevoke.RevokeMsgHandler", sb6.toString(), null);
        if (!(i8VarN != null && i8VarN.S0() == 2)) {
            if (!(i8VarN != null && i8VarN.k2() == 1)) {
                if (!(i8VarN != null && i8VarN.S0() == 5)) {
                    ((com.tencent.mm.storage.k8) nt0.n8.b().v()).s0(new o80.j(i8VarN, string, str, weakReference), Looper.getMainLooper());
                    return;
                }
                WeakReference weakReference2 = o80.k.f317305b;
                if (weakReference2 != null && (r3Var = (com.tencent.mm.ui.widget.dialog.r3) weakReference2.get()) != null) {
                    r3Var.dismiss();
                }
                com.tencent.mm.sdk.platformtools.m2.j("MMRevoke.RevokeMsgHandler", "reqRevoke() realtime STATE_FAILED msgId=" + i8VarN.getMsgId(), null);
                tw4.u7.i(chattingContext.g(), chattingContext.q().getString(R.string.b5r), R.raw.icons_filled_error);
                o80.l.f317306a.a(i8VarN, 3);
                return;
            }
        }
        kVar.a(i8VarN, string, str);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.RevokeMsgComponent", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str + " sceneType:" + n1Var.getType(), null);
        this.f186947d.b();
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f187787f;
        if (g0Var != null) {
            g0Var.dismiss();
            this.f187787f = null;
        }
        nx4.c cVar = this.f186947d;
        if (!cVar.f315261i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.RevokeMsgComponent", "onSceneEnd fragment not foreground, return", null);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.U0(cVar.g())) {
            Activity activityG = this.f186947d.g();
            if (com.tencent.mm.ui.ic.a(activityG, i16, i17, str, 7) || com.tencent.mm.plugin.account.ui.d.a(activityG, i16, i17, new Intent().setClass(activityG, LauncherUI.class).putExtra("Intro_Switch", true).putExtra("animation_pop_in", true).addFlags(67108864), str)) {
                return;
            }
            if (i16 == 0 && i17 == 0) {
                if (n1Var.getType() == 594 && (n1Var instanceof com.tencent.mm.modelsimple.d1)) {
                    lg5 lg5Var = (lg5) ((com.tencent.mm.modelsimple.d1) n1Var).f67170h.f66621b.f66604a;
                    if (com.tencent.mm.sdk.platformtools.x8.K0(lg5Var.f404052d)) {
                        return;
                    }
                    tw4.e1.x(this.f186947d.g(), lg5Var.f404052d, "", this.f186947d.q().getString(R.string.b5m), new jg(this));
                    return;
                }
                return;
            }
            if (n1Var.getType() == 594 && (n1Var instanceof com.tencent.mm.modelsimple.d1)) {
                lg5 lg5Var2 = (lg5) ((com.tencent.mm.modelsimple.d1) n1Var).f67170h.f66621b.f66604a;
                if (i17 == 0 || com.tencent.mm.sdk.platformtools.x8.K0(lg5Var2.f404053e)) {
                    this.f187787f = tw4.e1.x(this.f186947d.g(), this.f186947d.q().getString(R.string.b5n), "", this.f186947d.q().getString(R.string.b5m), new lg(this));
                } else {
                    this.f187787f = tw4.e1.x(this.f186947d.g(), lg5Var2.f404053e, "", this.f186947d.q().getString(R.string.b5m), new kg(this));
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        com.tencent.mm.sdk.event.d dVar = com.tencent.mm.sdk.event.d.f181880d;
        IListener iListener = this.f187786e;
        if (dVar.b(iListener)) {
            return;
        }
        iListener.alive();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        this.f187786e.dead();
    }
}
