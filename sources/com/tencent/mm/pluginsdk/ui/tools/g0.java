package com.tencent.mm.pluginsdk.ui.tools;

import java.util.Map;

/* loaded from: classes7.dex */
public class g0 extends rn0.h {

    /* renamed from: b */
    public String f181181b;

    /* renamed from: e */
    public String f181184e;

    /* renamed from: f */
    public String f181185f;

    /* renamed from: j */
    public String f181189j;

    /* renamed from: k */
    public String f181190k;

    /* renamed from: c */
    public int f181182c = 0;

    /* renamed from: d */
    public int f181183d = -1;

    /* renamed from: g */
    public int f181186g = 0;

    /* renamed from: h */
    public int f181187h = -1;

    /* renamed from: i */
    public int f181188i = 0;

    @Override // rn0.h
    public rn0.h a() {
        g0 g0Var = new g0();
        g0Var.f181181b = this.f181181b;
        g0Var.f181182c = this.f181182c;
        g0Var.f181190k = this.f181190k;
        g0Var.f181183d = this.f181183d;
        g0Var.f181184e = this.f181184e;
        g0Var.f181185f = this.f181185f;
        g0Var.f181186g = this.f181186g;
        g0Var.f181187h = this.f181187h;
        g0Var.f181188i = this.f181188i;
        g0Var.f181189j = this.f181189j;
        return g0Var;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, rn0.q qVar, String str, dm.g gVar, int i16, int i17) {
        sb6.append("<gameshare>");
        sb6.append("<liteappext>");
        sb6.append("<liteappbizdata>");
        sb6.append(com.tencent.mm.sdk.platformtools.x8.p(this.f181181b));
        sb6.append("</liteappbizdata>");
        sb6.append("<priority>");
        sb6.append(this.f181182c);
        sb6.append("</priority>");
        sb6.append("</liteappext>");
        sb6.append("<appbrandext>");
        sb6.append("<litegameinfo>");
        sb6.append(com.tencent.mm.sdk.platformtools.x8.p(this.f181190k));
        sb6.append("</litegameinfo>");
        sb6.append("<priority>");
        sb6.append(this.f181183d);
        sb6.append("</priority>");
        sb6.append("</appbrandext>");
        sb6.append("<gameshareid>");
        sb6.append(com.tencent.mm.sdk.platformtools.x8.p(this.f181184e));
        sb6.append("</gameshareid>");
        sb6.append("<sharedata>");
        sb6.append(com.tencent.mm.sdk.platformtools.x8.p(this.f181185f));
        sb6.append("</sharedata>");
        sb6.append("<isvideo>");
        sb6.append(this.f181186g);
        sb6.append("</isvideo>");
        sb6.append("<duration>");
        sb6.append(this.f181187h);
        sb6.append("</duration>");
        sb6.append("<isexposed>");
        sb6.append(this.f181188i);
        sb6.append("</isexposed>");
        sb6.append("<readtext>");
        sb6.append(com.tencent.mm.sdk.platformtools.x8.p(this.f181189j));
        sb6.append("</readtext>");
        sb6.append("</gameshare>");
    }

    @Override // rn0.h
    public void d(Map map, rn0.q qVar) {
        this.f181181b = (String) map.get(".msg.appmsg.gameshare.liteappext.liteappbizdata");
        this.f181182c = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.gameshare.liteappext.priority"), 0);
        this.f181190k = (String) map.get(".msg.appmsg.gameshare.appbrandext.litegameinfo");
        this.f181183d = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.gameshare.appbrandext.priority"), -1);
        this.f181184e = (String) map.get(".msg.appmsg.gameshare.gameshareid");
        this.f181185f = (String) map.get(".msg.appmsg.gameshare.sharedata");
        this.f181186g = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.gameshare.isvideo"), 0);
        this.f181187h = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.gameshare.duration"), 0);
        this.f181188i = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.gameshare.isexposed"), 0);
        this.f181189j = (String) map.get(".msg.appmsg.gameshare.readtext");
    }
}
