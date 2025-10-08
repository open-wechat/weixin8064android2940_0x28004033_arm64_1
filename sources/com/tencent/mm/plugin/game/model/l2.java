package com.tencent.mm.plugin.game.model;

import android.content.Context;
import com.tencent.mm.plugin.game.ui.LiteAppGameTabUI;

/* loaded from: classes6.dex */
public class l2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f131924d;

    /* renamed from: e */
    public final /* synthetic */ Context f131925e;

    public l2(q2 q2Var, int i16, Context context) {
        this.f131924d = i16;
        this.f131925e = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f131925e;
        int i16 = this.f131924d;
        if (i16 == 0) {
            ((LiteAppGameTabUI) context).f132554e.getGameTabWidget().setTabSwitchEnable(false);
        } else if (i16 == 1) {
            ((LiteAppGameTabUI) context).f132554e.getGameTabWidget().setTabSwitchEnable(true);
        }
    }
}
