package com.tencent.mm.plugin.finder.view;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import wq4.au0;
import wq4.eu0;
import wq4.fu0;

/* loaded from: classes9.dex */
public final class yk extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pp2.ua f125384d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f125385e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ eu0 f125386f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w0 f125387g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w2 f125388h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f125389i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.l f125390m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk(pp2.ua uaVar, Bundle bundle, eu0 eu0Var, w0 w0Var, w2 w2Var, boolean z16, di5.l lVar) {
        super(0);
        this.f125384d = uaVar;
        this.f125385e = bundle;
        this.f125386f = eu0Var;
        this.f125387g = w0Var;
        this.f125388h = w2Var;
        this.f125389i = z16;
        this.f125390m = lVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        wq4.ha haVar;
        wq4.ha haVar2;
        wq4.ga gaVar;
        wq4.ga gaVar2;
        pp2.ua newContact = this.f125384d;
        kotlin.jvm.internal.o.f(newContact, "$newContact");
        Bundle extra = this.f125385e;
        kotlin.jvm.internal.o.g(extra, "extra");
        b32.s1 s1Var = (b32.s1) newContact;
        extra.putString("Avatar", s1Var.getAvatarUrl());
        extra.putString("Nickname", s1Var.J0());
        extra.putInt("Sex", s1Var.K0());
        extra.putLong("contactId", s1Var.systemRowid);
        au0 au0Var = s1Var.field_extInfo;
        String string = au0Var != null ? au0Var.getString(1) : null;
        if (string == null) {
            string = "";
        }
        extra.putString("Province", string);
        au0 au0Var2 = s1Var.field_extInfo;
        String string2 = au0Var2 != null ? au0Var2.getString(2) : null;
        if (string2 == null) {
            string2 = "";
        }
        extra.putString("City", string2);
        au0 au0Var3 = s1Var.field_extInfo;
        if (au0Var3 == null) {
            au0Var3 = new au0();
        }
        String string3 = au0Var3.getString(0);
        extra.putString("Country", string3 != null ? string3 : "");
        extra.putString("Signature", s1Var.L0());
        fu0 fu0Var = s1Var.field_privacyInfo;
        extra.putInt("isNotRec", (fu0Var == null || (gaVar2 = (wq4.ga) fu0Var.getCustom(1)) == null) ? 0 : gaVar2.getInteger(0));
        fu0 fu0Var2 = s1Var.field_privacyInfo;
        extra.putInt("isBlackList", (fu0Var2 == null || (gaVar = (wq4.ga) fu0Var2.getCustom(1)) == null) ? 0 : gaVar.getInteger(1));
        fu0 fu0Var3 = s1Var.field_privacyInfo;
        extra.putInt("isShieldHisLike", (fu0Var3 == null || (haVar2 = (wq4.ha) fu0Var3.getCustom(0)) == null) ? 0 : haVar2.getInteger(0));
        fu0 fu0Var4 = s1Var.field_privacyInfo;
        extra.putInt("isShieldMyLike", (fu0Var4 == null || (haVar = (wq4.ha) fu0Var4.getCustom(0)) == null) ? 0 : haVar.getInteger(1));
        xl xlVar = xl.f125343a;
        xlVar.e(this.f125386f.getString(0), extra);
        this.f125387g.a();
        View rootView = this.f125388h.f125216f;
        kotlin.jvm.internal.o.f(rootView, "rootView");
        xl.a(xlVar, rootView, extra, this.f125389i, this.f125390m);
        return oh5.f0.f319900a;
    }
}
