package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes6.dex */
public final class i4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f131263d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.webview.luggage.jsapi.q5 f131264e;

    /* renamed from: f */
    public final /* synthetic */ Context f131265f;

    /* renamed from: g */
    public final /* synthetic */ j4 f131266g;

    public i4(String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var, Context context, j4 j4Var) {
        this.f131263d = str;
        this.f131264e = q5Var;
        this.f131265f = context;
        this.f131266g = j4Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        com.tencent.mm.plugin.game.p0 p0Var = (com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class));
        String str = this.f131263d;
        vt2.g1 g1VarNa = p0Var.Na(str);
        com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var = this.f131264e;
        if (g1VarNa == null) {
            q5Var.a("videoId not exist in client", null);
        }
        boolean zK = w6.k(g1VarNa.f386071d);
        j4 j4Var = this.f131266g;
        if (zK) {
            n70.b0 b0Var = (n70.b0) bv4.n0.c(n70.b0.class);
            String str2 = g1VarNa.f386071d;
            Context context = this.f131265f;
            ((m70.g) b0Var).ga(context, str2, new h4(j4Var, context, q5Var, str));
            return;
        }
        j4Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.e("saveMiniGameVideoToAlbum", "gamelog.jsapi, web , saveMiniGameVideoToAlbum, error videoId = " + str + ", local file not exist", null);
        q5Var.a("local file not exist", null);
    }
}
