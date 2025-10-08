package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.vfs.w6;

/* loaded from: classes9.dex */
public final class s5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f131330d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vt2.k1 f131331e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u5 f131332f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f131333g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.luggage.jsapi.q5 f131334h;

    public s5(Context context, vt2.k1 k1Var, u5 u5Var, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        this.f131330d = context;
        this.f131331e = k1Var;
        this.f131332f = u5Var;
        this.f131333g = str;
        this.f131334h = q5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vt2.l1 l1Var = (vt2.l1) bv4.n0.c(vt2.l1.class);
        final Context context = this.f131330d;
        vt2.k1 k1Var = this.f131331e;
        final r5 r5Var = new r5(this.f131332f, this.f131333g, this.f131334h);
        final com.tencent.mm.plugin.game.p0 p0Var = (com.tencent.mm.plugin.game.p0) l1Var;
        p0Var.getClass();
        if (!w6.k(k1Var.f386086c)) {
            r5Var.a("file not exist");
            return;
        }
        final uv2.i iVar = new uv2.i(k1Var, 3);
        final com.tencent.mm.ui.widget.dialog.r3 r3VarG = com.tencent.mm.ui.widget.dialog.r3.g(context, context.getString(R.string.fnv), true, 3, new DialogInterface.OnCancelListener() { // from class: com.tencent.mm.plugin.game.p0$$a
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                iVar.a();
            }
        });
        ((rd5.t0) rd5.t0.f344539d).g(new Runnable() { // from class: com.tencent.mm.plugin.game.p0$$b
            @Override // java.lang.Runnable
            public final void run() throws ClassNotFoundException {
                p0 p0Var2 = p0Var;
                p0Var2.getClass();
                iVar.b(context, new v0(p0Var2, r5Var, r3VarG));
            }
        });
    }
}
