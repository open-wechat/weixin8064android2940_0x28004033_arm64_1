package com.tencent.mm.plugin.game.model;

import android.content.Context;
import com.tencent.mm.plugin.game.ui.LiteAppGameTabUI;

/* loaded from: classes6.dex */
public class o2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f131958d;

    /* renamed from: e */
    public final /* synthetic */ String f131959e;

    public o2(q2 q2Var, Context context, String str) {
        this.f131958d = context;
        this.f131959e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((LiteAppGameTabUI) this.f131958d).f132555f.setTitleText(this.f131959e);
    }
}
