package com.tencent.mm.ui.chatting.component;

import android.widget.ImageButton;
import com.tencent.mm.autogen.events.LbsSayHiEvent;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.widget.imageview.WeImageButton;

@ym.c(exportInterface = hx4.t0.class)
/* loaded from: classes7.dex */
public class jd extends a implements hx4.t0 {

    /* renamed from: e */
    public boolean f187607e = false;

    /* renamed from: f */
    public String f187608f = null;

    /* renamed from: g */
    public boolean f187609g = false;

    /* renamed from: h */
    public String f187610h = null;

    /* renamed from: i */
    public final Runnable f187611i = new hd(this);

    /* renamed from: m */
    public final Runnable f187612m = new id(this);

    /* renamed from: n */
    public final IListener f187613n;

    public jd() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f187613n = new IListener<LbsSayHiEvent>(b0Var) { // from class: com.tencent.mm.ui.chatting.component.LbsComponent$3
            {
                this.__eventId = -772738789;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                String str;
                LbsSayHiEvent lbsSayHiEvent = (LbsSayHiEvent) iEvent;
                if (lbsSayHiEvent instanceof LbsSayHiEvent) {
                    jd jdVar = this.f186922d;
                    if (jdVar.f187607e && ((str = lbsSayHiEvent.f51811g.f213767a) == null || str.equals(jdVar.f187610h))) {
                        int i16 = lbsSayHiEvent.f51811g.f213768b;
                        if (i16 == 1) {
                            com.tencent.mm.sdk.platformtools.x3.h(jdVar.f187611i);
                        } else if (i16 == 2) {
                            jdVar.f187607e = false;
                            com.tencent.mm.sdk.platformtools.x3.h(jdVar.f187612m);
                        }
                    }
                }
                return false;
            }
        };
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        this.f187613n.alive();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        this.f187613n.dead();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        this.f187613n.dead();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        this.f187607e = this.f186947d.f315264l.getBooleanExtra("lbs_mode", false).booleanValue();
        this.f187610h = com.tencent.mm.sdk.platformtools.x8.K0(this.f186947d.s().Q0()) ? this.f186947d.v() : this.f186947d.s().Q0();
        this.f187608f = this.f186947d.f315264l.getStringExtra("lbs_ticket");
    }

    public String i0(String str) {
        if (!this.f187607e) {
            return str;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.LbsComponent", "[oneliang]encrypt:" + this.f187610h + ",raw:" + this.f186947d.v(), null);
        return com.tencent.mm.sdk.platformtools.x8.K0(this.f187610h) ? this.f186947d.v() : this.f187610h;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        com.tencent.mm.sdk.platformtools.x3.l(this.f187611i);
        com.tencent.mm.sdk.platformtools.x3.l(this.f187612m);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        if (this.f187607e) {
            n8 n8Var = (n8) ((hx4.k0) this.f186947d.f315255c.a(hx4.k0.class));
            n8Var.f187816e.setLbsMode(true);
            ChatFooter chatFooter = n8Var.f187816e;
            ImageButton imageButton = chatFooter.f179777w;
            if (imageButton != null) {
                imageButton.setVisibility(8);
            }
            chatFooter.Q0(false);
            WeImageButton weImageButton = n8Var.f187816e.f179741q;
            if (weImageButton != null) {
                weImageButton.setVisibility(8);
            }
        }
    }
}
