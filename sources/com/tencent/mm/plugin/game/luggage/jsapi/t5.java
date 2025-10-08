package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes6.dex */
public final class t5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f131336d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.webview.luggage.jsapi.q5 f131337e;

    /* renamed from: f */
    public final /* synthetic */ u5 f131338f;

    /* renamed from: g */
    public final /* synthetic */ Context f131339g;

    public t5(String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var, u5 u5Var, Context context) {
        this.f131336d = str;
        this.f131337e = q5Var;
        this.f131338f = u5Var;
        this.f131339g = context;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        com.tencent.mm.plugin.game.p0 p0Var = (com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class));
        String str = this.f131336d;
        vt2.g1 g1VarNa = p0Var.Na(str);
        com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var = this.f131337e;
        if (g1VarNa == null) {
            q5Var.a("videoId not exist in client", null);
        }
        if (!w6.k(g1VarNa.f386071d)) {
            this.f131338f.getClass();
            com.tencent.mm.sdk.platformtools.m2.e("uploadMiniGameVideoToShare", "gamelog.jsapi, web , uploadMiniGameVideoToShare, error videoId = " + str + ", local file not exist", null);
            q5Var.a("local file not exist", null);
            return;
        }
        vt2.k1 k1Var = new vt2.k1();
        k1Var.f386084a = g1VarNa.f386069b;
        k1Var.f386087d = g1VarNa.f386077j;
        k1Var.f386085b = g1VarNa.f386070c;
        k1Var.f386086c = g1VarNa.f386071d;
        k1Var.f386088e = g1VarNa.f386075h;
        k1Var.f386089f = g1VarNa.f386076i;
        com.tencent.mm.plugin.appbrand.utils.s4.b(new s5(this.f131339g, k1Var, this.f131338f, this.f131336d, this.f131337e));
    }
}
