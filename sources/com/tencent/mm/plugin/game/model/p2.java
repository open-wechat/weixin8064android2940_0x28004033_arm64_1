package com.tencent.mm.plugin.game.model;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.plugin.game.ui.LiteAppGameTabUI;

/* loaded from: classes6.dex */
public class p2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f131970d;

    /* renamed from: e */
    public final /* synthetic */ Bundle f131971e;

    public p2(q2 q2Var, Context context, Bundle bundle) {
        this.f131970d = context;
        this.f131971e = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((LiteAppGameTabUI) this.f131970d).f132555f.setNavigationBarButtons(this.f131971e);
    }
}
