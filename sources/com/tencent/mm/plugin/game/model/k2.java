package com.tencent.mm.plugin.game.model;

import android.content.Context;
import com.tencent.mm.plugin.game.ui.LiteAppGameTabUI;

/* loaded from: classes6.dex */
public class k2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f131918d;

    public k2(q2 q2Var, Context context) {
        this.f131918d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((LiteAppGameTabUI) this.f131918d).f132554e.setVisibility(0);
    }
}
