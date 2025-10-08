package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.platformtools.ExportFileUtil;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class p4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zc.b f172403d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j4 f172404e;

    public p4(j4 j4Var, zc.b bVar) {
        this.f172404e = j4Var;
        this.f172403d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        zc.b bVar = this.f172403d;
        JSONObject jSONObject = bVar.f443392b.f380908c;
        j4 j4Var = this.f172404e;
        j4Var.getClass();
        f5 f5Var = f5.GAME_SHARE_TYPE_LINK;
        f5 f5Var2 = f5.GAME_SHARE_TYPE_IMG;
        if (jSONObject != null && jSONObject.optString("shareType", "link").equals("image")) {
            f5Var = f5Var2;
        }
        j4Var.f172328e = f5Var;
        if (f5Var != f5Var2) {
            j4.f(j4Var, bVar);
            return;
        }
        n70.b0 b0Var = (n70.b0) bv4.n0.c(n70.b0.class);
        Context context = ((zc.a) bVar.f443391a).getContext();
        k4 k4Var = new k4(this);
        ((m70.g) b0Var).getClass();
        ExportFileUtil.h(context, k4Var);
    }
}
