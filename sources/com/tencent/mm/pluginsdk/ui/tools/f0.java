package com.tencent.mm.pluginsdk.ui.tools;

import java.util.Map;

/* loaded from: classes7.dex */
public class f0 extends rn0.h {

    /* renamed from: b, reason: collision with root package name */
    public String f181160b;

    /* renamed from: c, reason: collision with root package name */
    public String f181161c;

    /* renamed from: d, reason: collision with root package name */
    public int f181162d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f181163e;

    /* renamed from: f, reason: collision with root package name */
    public String f181164f;

    @Override // rn0.h
    public rn0.h a() {
        f0 f0Var = new f0();
        f0Var.f181160b = this.f181160b;
        f0Var.f181161c = this.f181161c;
        f0Var.f181162d = this.f181162d;
        f0Var.f181163e = this.f181163e;
        f0Var.f181164f = this.f181164f;
        return f0Var;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, rn0.q qVar, String str, dm.g gVar, int i16, int i17) {
        sb6.append("<ecskfcard>");
        sb6.append("<framesetname>");
        sb6.append(com.tencent.mm.sdk.platformtools.x8.p(this.f181161c));
        sb6.append("</framesetname>");
        sb6.append("<mbcarddata>");
        sb6.append(com.tencent.mm.sdk.platformtools.x8.p(this.f181160b));
        sb6.append("</mbcarddata>");
        sb6.append("<minupdateunixtimestamp>");
        sb6.append(this.f181162d);
        sb6.append("</minupdateunixtimestamp>");
        sb6.append("<needheader>");
        sb6.append(this.f181163e);
        sb6.append("</needheader>");
        sb6.append("<summary>");
        sb6.append(com.tencent.mm.sdk.platformtools.x8.p(this.f181164f));
        sb6.append("</summary>");
        sb6.append("</ecskfcard>");
    }

    @Override // rn0.h
    public void d(Map map, rn0.q qVar) {
        this.f181160b = (String) map.get(".msg.appmsg.ecskfcard.mbcarddata");
        this.f181161c = (String) map.get(".msg.appmsg.ecskfcard.framesetname");
        this.f181162d = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.ecskfcard.minupdateunixtimestamp"), 0);
        this.f181163e = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.ecskfcard.needheader"), 0) == 1;
        this.f181164f = (String) map.get(".msg.appmsg.ecskfcard.summary");
    }
}
