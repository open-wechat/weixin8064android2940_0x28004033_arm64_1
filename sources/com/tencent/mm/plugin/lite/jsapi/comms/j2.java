package com.tencent.mm.plugin.lite.jsapi.comms;

import gf5.jb0;
import gf5.mc0;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ l2 f135087d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f135088e;

    /* renamed from: f */
    public final /* synthetic */ String f135089f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(l2 l2Var, kotlin.jvm.internal.h0 h0Var, String str) {
        super(1);
        this.f135087d = l2Var;
        this.f135088e = h0Var;
        this.f135089f = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        jb0 result = (jb0) obj;
        kotlin.jvm.internal.o.g(result, "result");
        String str = this.f135089f;
        boolean zB = kotlin.jvm.internal.o.b(str, "cover");
        boolean[] zArr = result.f241292n;
        l2 l2Var = this.f135087d;
        kotlin.jvm.internal.h0 h0Var = this.f135088e;
        if (zB) {
            mc0 mc0Var = zArr[3] ? result.f241287f : new mc0();
            kotlin.jvm.internal.o.f(mc0Var, "getCoverColor(...)");
            h0Var.f292782d = l2.y(l2Var, mc0Var);
        } else if (kotlin.jvm.internal.o.b(str, "playerbg")) {
            mc0 mc0Var2 = zArr[4] ? result.f241288g : new mc0();
            kotlin.jvm.internal.o.f(mc0Var2, "getPlayerBackgroundColor(...)");
            h0Var.f292782d = l2.y(l2Var, mc0Var2);
        } else if (kotlin.jvm.internal.o.b(str, "minibar")) {
            mc0 mc0Var3 = zArr[5] ? result.f241289h : new mc0();
            kotlin.jvm.internal.o.f(mc0Var3, "getMinibarColor(...)");
            h0Var.f292782d = l2.y(l2Var, mc0Var3);
        } else if (kotlin.jvm.internal.o.b(str, "link")) {
            mc0 mc0Var4 = zArr[6] ? result.f241290i : new mc0();
            kotlin.jvm.internal.o.f(mc0Var4, "getLinkColor(...)");
            h0Var.f292782d = l2.y(l2Var, mc0Var4);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiGetThemeColorForImage", "do not support this scene now! scene: %s", str);
        }
        String str2 = l2.f135104g;
        l2Var.f134947f.c(ph5.b1.d(new oh5.l("color", h0Var.f292782d)));
        return oh5.f0.f319900a;
    }
}
