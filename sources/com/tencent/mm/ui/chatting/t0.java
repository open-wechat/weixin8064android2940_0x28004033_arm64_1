package com.tencent.mm.ui.chatting;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class t0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rn0.q f190168d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f190169e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f190170f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v0 f190171g;

    public t0(v0 v0Var, rn0.q qVar, String str, int i16) {
        this.f190171g = v0Var;
        this.f190168d = qVar;
        this.f190169e = str;
        this.f190170f = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        rn0.q qVar = this.f190168d;
        com.tencent.mm.pluginsdk.model.app.q3 q3Var = new com.tencent.mm.pluginsdk.model.app.q3(2, new com.tencent.mm.pluginsdk.model.app.a4(qVar.f347415d, 0, "0"));
        v0 v0Var = this.f190171g;
        v0.b(v0Var, q3Var);
        vt2.b1 b1VarA = vt2.a1.a();
        if (b1VarA != null) {
            ((com.tencent.mm.plugin.game.h0) b1VarA).ya(v0Var.f190247e.g(), this.f190169e, qVar.f347415d, qVar.f347435i, this.f190170f, qVar.W, 2);
        }
    }
}
