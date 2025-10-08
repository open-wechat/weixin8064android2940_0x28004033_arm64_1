package com.tencent.mm.plugin.game.model;

import android.content.Context;
import com.tencent.mm.plugin.game.ui.LiteAppGameTabUI;

/* loaded from: classes6.dex */
public class j2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f131910d;

    public j2(q2 q2Var, Context context) {
        this.f131910d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((LiteAppGameTabUI) this.f131910d).f132554e.setVisibility(8);
    }
}
