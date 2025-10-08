package com.tencent.mm.plugin.profile.ui.tab;

import com.tencent.mm.autogen.events.BizProfileBlockFinderNotifyEvent;
import wq4.hh;
import wq4.hk;
import wq4.kl;

/* loaded from: classes7.dex */
public final class h3 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ContactWidgetTabBizInfo f145236a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f145237b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f145238c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f145239d;

    public h3(ContactWidgetTabBizInfo contactWidgetTabBizInfo, kotlin.jvm.internal.f0 f0Var, String str, int i16) {
        this.f145236a = contactWidgetTabBizInfo;
        this.f145237b = f0Var;
        this.f145238c = str;
        this.f145239d = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        int i18;
        hh hhVar;
        kl klVar;
        hh hhVar2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetTabBizInfo", "bizProfileSetting errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
        if (i16 == 0 && i17 == 0) {
            int i19 = this.f145237b.f292775d;
            ContactWidgetTabBizInfo contactWidgetTabBizInfo = this.f145236a;
            contactWidgetTabBizInfo.G = i19;
            zs4.b.g(new g3(contactWidgetTabBizInfo, this.f145238c, this.f145239d));
            hk hkVar = contactWidgetTabBizInfo.f145151p;
            String str2 = (hkVar == null || (hhVar2 = hkVar.f400830d) == null) ? null : hhVar2.f400787d;
            String strB = yy0.j1.b((hkVar == null || (klVar = hkVar.f400842s) == null) ? null : klVar.f403217d);
            BizProfileBlockFinderNotifyEvent bizProfileBlockFinderNotifyEvent = new BizProfileBlockFinderNotifyEvent();
            dl.z0 z0Var = bizProfileBlockFinderNotifyEvent.f51355g;
            z0Var.getClass();
            z0Var.getClass();
            int i26 = contactWidgetTabBizInfo.G;
            z0Var.getClass();
            bizProfileBlockFinderNotifyEvent.e();
            if (1 == contactWidgetTabBizInfo.G) {
                bu0.e eVarFa = bu0.x2.fa();
                if (eVarFa != null && str2 != null && strB != null) {
                    nt0.v vVar = new nt0.v();
                    vVar.field_bizUsername = str2;
                    vVar.field_finderUsername = strB;
                    nt0.v vVar2 = eVarFa.get(vVar, new String[0]) ? vVar : null;
                    if (vVar2 != null) {
                        eVarFa.update(vVar2, new String[0]);
                    } else {
                        eVarFa.insert(vVar);
                    }
                }
                i18 = 602;
            } else {
                bu0.e eVarFa2 = bu0.x2.fa();
                if (eVarFa2 != null) {
                    eVarFa2.e(str2);
                }
                i18 = 603;
            }
            int i27 = i18;
            hk hkVar2 = contactWidgetTabBizInfo.f145151p;
            fg3.g.b((hkVar2 == null || (hhVar = hkVar2.f400830d) == null) ? null : hhVar.f400787d, i27, contactWidgetTabBizInfo.f145150o, contactWidgetTabBizInfo.f145144g, contactWidgetTabBizInfo.f145141d.getIntent());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetTabBizInfo", "sync blockStatus=" + contactWidgetTabBizInfo.G + " success", null);
        }
    }
}
