package com.tencent.mm.pluginsdk.ui.tools;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class j0 extends rn0.h {

    /* renamed from: b, reason: collision with root package name */
    public String f181269b;

    /* renamed from: c, reason: collision with root package name */
    public String f181270c;

    /* renamed from: d, reason: collision with root package name */
    public String f181271d;

    /* renamed from: e, reason: collision with root package name */
    public String f181272e;

    /* renamed from: f, reason: collision with root package name */
    public int f181273f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f181274g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f181275h = 0;

    @Override // rn0.h
    public rn0.h a() {
        j0 j0Var = new j0();
        j0Var.f181269b = this.f181269b;
        j0Var.f181270c = this.f181270c;
        j0Var.f181271d = this.f181271d;
        j0Var.f181272e = this.f181272e;
        j0Var.f181273f = this.f181273f;
        j0Var.f181274g = this.f181274g;
        j0Var.f181275h = this.f181275h;
        return j0Var;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, rn0.q qVar, String str, dm.g gVar, int i16, int i17) {
        sb6.append("<wxgamecard>");
        sb6.append("<framesetname>");
        sb6.append(com.tencent.mm.sdk.platformtools.x8.p(this.f181270c));
        sb6.append("</framesetname>");
        sb6.append("<mbcarddata>");
        sb6.append(com.tencent.mm.sdk.platformtools.x8.p(this.f181269b));
        sb6.append("</mbcarddata>");
        sb6.append("<minpkgversion>");
        sb6.append(com.tencent.mm.sdk.platformtools.x8.p(this.f181271d));
        sb6.append("</minpkgversion>");
        sb6.append("<clientextinfo>");
        sb6.append(com.tencent.mm.sdk.platformtools.x8.p(this.f181272e));
        sb6.append("</clientextinfo>");
        sb6.append("<mbcardheight>");
        sb6.append(this.f181273f);
        sb6.append("</mbcardheight>");
        sb6.append("<isoldversion>");
        sb6.append(this.f181274g);
        sb6.append("</isoldversion>");
        sb6.append("</wxgamecard>");
    }

    @Override // rn0.h
    public void d(Map map, rn0.q qVar) {
        this.f181269b = (String) map.get(".msg.appmsg.wxgamecard.mbcarddata");
        this.f181270c = (String) map.get(".msg.appmsg.wxgamecard.framesetname");
        this.f181271d = (String) map.get(".msg.appmsg.wxgamecard.minpkgversion");
        this.f181272e = (String) map.get(".msg.appmsg.wxgamecard.clientextinfo");
        this.f181273f = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.wxgamecard.mbcardheight"), 0);
        this.f181274g = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.wxgamecard.isoldversion"), 0);
        try {
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f181272e)) {
                return;
            }
            this.f181275h = new JSONObject(this.f181272e).optInt("msgtype", 0);
        } catch (JSONException unused) {
        }
    }
}
