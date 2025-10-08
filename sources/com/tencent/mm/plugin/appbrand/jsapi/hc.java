package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Intent;
import wq4.an5;
import wq4.bn5;

/* loaded from: classes.dex */
public final class hc implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ ic f76505a;

    /* renamed from: b */
    public final /* synthetic */ c0 f76506b;

    /* renamed from: c */
    public final /* synthetic */ int f76507c;

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.h0 f76508d;

    public hc(ic icVar, c0 c0Var, int i16, kotlin.jvm.internal.h0 h0Var) {
        this.f76505a = icVar;
        this.f76506b = c0Var;
        this.f76507c = i16;
        this.f76508d = h0Var;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        ic icVar = this.f76505a;
        if (i16 != icVar.f76525h) {
            return false;
        }
        int i18 = this.f76507c;
        c0 c0Var = this.f76506b;
        if (i17 != -1) {
            c0Var.a(i18, icVar.o("fail:cancel"));
            return true;
        }
        if (intent == null) {
            return true;
        }
        an5 an5Var = new an5();
        kotlin.jvm.internal.h0 h0Var = this.f76508d;
        an5Var.f394924d = (String) h0Var.f292782d;
        an5Var.f394925e = intent.getStringExtra("Select_Conv_User");
        com.tencent.mm.sdk.platformtools.m2.j(icVar.f76524g, "do send redcover appmsg: " + ((String) h0Var.f292782d) + ", " + an5Var.f394925e, null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 6446;
        lVar.f66576c = "/cgi-bin/micromsg-bin/sendsharecovermsg";
        lVar.f66574a = an5Var;
        lVar.f66575b = new bn5();
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar.a(), new gc(icVar, c0Var, i18));
        return true;
    }
}
