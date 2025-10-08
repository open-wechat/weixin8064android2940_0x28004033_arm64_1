package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes7.dex */
public class al implements ym.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f190605d;

    public al(ChattingItemDyeingTemplate chattingItemDyeingTemplate) {
        this.f190605d = chattingItemDyeingTemplate;
    }

    @Override // ym.l
    public void C() {
    }

    @Override // ym.l
    public void G() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "onChattingExitAnimEnd, then remove AppBrandTmplMsgReceivingSwitchListener.", null);
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f190605d;
        chattingItemDyeingTemplate.C.dead();
        nx4.c cVar = chattingItemDyeingTemplate.f190419s;
        if (cVar != null) {
            ((com.tencent.mm.ui.chatting.component.v3) ((ym.j) cVar.f315255c.a(ym.j.class))).c(this);
        }
    }

    @Override // ym.l
    public void H() {
    }

    @Override // ym.l
    public void a() {
    }

    @Override // ym.l
    public void w() {
    }

    @Override // ym.l
    public void x() {
    }

    @Override // ym.l
    public void y() {
    }
}
