package com.tencent.mm.pluginsdk.ui.tools;

import com.tencent.mm.repairer.config.chatting.mvvmitem.RepairerConfigMvvmItem_AskShare;
import java.util.Map;

/* loaded from: classes7.dex */
public class h0 extends rn0.h {

    /* renamed from: b */
    public String f181205b;

    /* renamed from: c */
    public String f181206c;

    /* renamed from: d */
    public String f181207d;

    /* renamed from: e */
    public int f181208e;

    /* renamed from: f */
    public String f181209f;

    /* renamed from: g */
    public boolean f181210g = false;

    /* renamed from: h */
    public boolean f181211h = false;

    /* renamed from: i */
    public boolean f181212i = false;

    /* renamed from: j */
    public String f181213j = null;

    /* renamed from: k */
    public boolean f181214k = false;

    /* renamed from: l */
    public fn4.e f181215l = null;

    @Override // rn0.h
    public rn0.h a() {
        h0 h0Var = new h0();
        h0Var.f181205b = this.f181205b;
        h0Var.f181206c = this.f181206c;
        h0Var.f181207d = this.f181207d;
        h0Var.f181208e = this.f181208e;
        h0Var.f181209f = this.f181209f;
        h0Var.f181210g = this.f181210g;
        h0Var.f181211h = this.f181211h;
        h0Var.f181212i = this.f181212i;
        h0Var.f181214k = this.f181214k;
        h0Var.f181213j = this.f181213j;
        h0Var.f181215l = this.f181215l;
        rn0.q qVar = this.f347284a;
        if (qVar != null) {
            qVar.B2 = this.f181212i ? 1 : 0;
        }
        return h0Var;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, rn0.q qVar, String str, dm.g gVar, int i16, int i17) {
        sb6.append("<liteapp>");
        sb6.append("<id>");
        sb6.append(this.f181205b);
        sb6.append("</id>");
        sb6.append("<path>");
        sb6.append(com.tencent.mm.sdk.platformtools.x8.p(this.f181206c));
        sb6.append("</path>");
        sb6.append("<query>");
        sb6.append(com.tencent.mm.sdk.platformtools.x8.p(this.f181207d));
        sb6.append("</query>");
        if (this.f181208e > 0) {
            sb6.append("<source>");
            sb6.append(this.f181208e);
            sb6.append("</source>");
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f181209f)) {
            sb6.append("<minversion>");
            sb6.append(this.f181209f);
            sb6.append("</minversion>");
        }
        sb6.append("<istransparent>");
        sb6.append(this.f181210g ? 1 : 0);
        sb6.append("</istransparent>");
        sb6.append("<hideicon>");
        sb6.append(this.f181211h ? 1 : 0);
        sb6.append("</hideicon>");
        sb6.append("<forbidforward>");
        sb6.append(this.f181212i ? 1 : 0);
        sb6.append("</forbidforward>");
        if (this.f181215l != null) {
            sb6.append("<oldImageCDNInfo>");
            sb6.append("<cdnthumburl>");
            sb6.append(com.tencent.mm.sdk.platformtools.x8.p(this.f181215l.r()));
            sb6.append("</cdnthumburl>");
            sb6.append("<cdnthumbmd5>");
            sb6.append(com.tencent.mm.sdk.platformtools.x8.p(this.f181215l.p()));
            sb6.append("</cdnthumbmd5>");
            sb6.append("<cdnthumblength>");
            sb6.append(this.f181215l.o());
            sb6.append("</cdnthumblength>");
            sb6.append("<cdnthumbwidth>");
            sb6.append(this.f181215l.s());
            sb6.append("</cdnthumbwidth>");
            sb6.append("<cdnthumbheight>");
            sb6.append(this.f181215l.m());
            sb6.append("</cdnthumbheight>");
            sb6.append("<cdnthumbaeskey>");
            sb6.append(com.tencent.mm.sdk.platformtools.x8.p(this.f181215l.k()));
            sb6.append("</cdnthumbaeskey>");
            sb6.append("</oldImageCDNInfo>");
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f181213j)) {
            sb6.append("<imageConf>");
            sb6.append(com.tencent.mm.sdk.platformtools.x8.p(this.f181213j));
            sb6.append("</imageConf>");
        }
        sb6.append("</liteapp>");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rn0.h
    public void d(Map map, rn0.q qVar) {
        if (map.get(".msg.appmsg.liteapp") != null) {
            this.f181205b = (String) map.get(".msg.appmsg.liteapp.id");
            this.f181206c = (String) map.get(".msg.appmsg.liteapp.path");
            this.f181207d = (String) map.get(".msg.appmsg.liteapp.query");
            this.f181208e = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.liteapp.source"), 0);
            this.f181209f = (String) map.get(".msg.appmsg.liteapp.minversion");
            this.f181210g = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.liteapp.istransparent"), 0) == 1;
            this.f181211h = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.liteapp.hideicon"), 0) == 1;
            this.f181212i = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.liteapp.forbidforward"), 0) == 1;
            boolean zContainsKey = map.containsKey(".msg.appmsg.liteapp.oldImageCDNInfo");
            byte b16 = qy1.d.g().c(new RepairerConfigMvvmItem_AskShare()) == 1;
            if (zContainsKey) {
                fn4.e eVar = new fn4.e();
                this.f181215l = eVar;
                eVar.y((String) map.get(".msg.appmsg.liteapp.oldImageCDNInfo.cdnthumburl"));
                this.f181215l.x((String) map.get(".msg.appmsg.liteapp.oldImageCDNInfo.cdnthumbmd5"));
                this.f181215l.w(com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.liteapp.oldImageCDNInfo.cdnthumblength"), 0));
                this.f181215l.z(com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.liteapp.oldImageCDNInfo.cdnthumbwidth"), 0));
                this.f181215l.u(com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.liteapp.oldImageCDNInfo.cdnthumbheight"), 0));
                this.f181215l.t((String) map.get(".msg.appmsg.liteapp.oldImageCDNInfo.cdnthumbaeskey"));
                if (b16 == false) {
                    qVar.L = this.f181215l.r();
                    qVar.N = this.f181215l.p();
                    qVar.M = this.f181215l.o();
                    qVar.P = this.f181215l.s();
                    qVar.O = this.f181215l.m();
                    qVar.T = this.f181215l.k();
                    this.f181215l = null;
                }
            }
            if (b16 != false) {
                this.f181213j = (String) map.get(".msg.appmsg.liteapp.imageConf");
            }
            this.f181214k = !com.tencent.mm.sdk.platformtools.x8.K0(this.f181213j);
            qVar.B2 = this.f181212i ? 1 : 0;
        }
    }
}
