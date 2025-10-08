package com.tencent.mm.ui.chatting;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class s0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rn0.q f190104d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f190105e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f190106f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v0 f190107g;

    public s0(v0 v0Var, rn0.q qVar, String str, int i16) {
        this.f190107g = v0Var;
        this.f190104d = qVar;
        this.f190105e = str;
        this.f190106f = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        rn0.q qVar = this.f190104d;
        com.tencent.mm.pluginsdk.model.app.q3 q3Var = new com.tencent.mm.pluginsdk.model.app.q3(2, new com.tencent.mm.pluginsdk.model.app.a4(qVar.f347415d, 0, "1"));
        v0 v0Var = this.f190107g;
        v0.b(v0Var, q3Var);
        vt2.b1 b1VarA = vt2.a1.a();
        if (b1VarA != null) {
            ((com.tencent.mm.plugin.game.h0) b1VarA).ya(v0Var.f190247e.g(), this.f190105e, qVar.f347415d, qVar.f347435i, this.f190106f, qVar.W, 1);
        }
    }
}
