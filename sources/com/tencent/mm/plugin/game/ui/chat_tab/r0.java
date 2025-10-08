package com.tencent.mm.plugin.game.ui.chat_tab;

/* loaded from: classes6.dex */
public class r0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ GameTabWidget2 f132866d;

    public r0(GameTabWidget2 gameTabWidget2) {
        this.f132866d = gameTabWidget2;
    }

    @Override // java.lang.Runnable
    public void run() {
        c1 c1Var = this.f132866d.f132748e;
        if (c1Var != null) {
            c1Var.notifyDataSetInvalidated();
        }
    }
}
