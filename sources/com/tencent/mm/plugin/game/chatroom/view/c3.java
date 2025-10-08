package com.tencent.mm.plugin.game.chatroom.view;

/* loaded from: classes9.dex */
public class c3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f130650d;

    /* renamed from: e */
    public final /* synthetic */ int f130651e;

    /* renamed from: f */
    public final /* synthetic */ d3 f130652f;

    public c3(d3 d3Var, int i16, int i17) {
        this.f130652f = d3Var;
        this.f130650d = i16;
        this.f130651e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f130652f.f130665a.f130770r.Y1.notifyItemRangeChanged(this.f130650d, this.f130651e + 10, null);
    }
}
