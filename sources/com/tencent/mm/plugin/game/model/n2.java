package com.tencent.mm.plugin.game.model;

import android.content.Context;
import com.tencent.mm.plugin.game.ui.LiteAppGameTabUI;

/* loaded from: classes6.dex */
public class n2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f131950d;

    /* renamed from: e */
    public final /* synthetic */ String f131951e;

    /* renamed from: f */
    public final /* synthetic */ int f131952f;

    public n2(q2 q2Var, Context context, String str, int i16) {
        this.f131950d = context;
        this.f131951e = str;
        this.f131952f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f131950d;
        ((LiteAppGameTabUI) context).f132555f.setTitleText(this.f131951e);
        ((LiteAppGameTabUI) context).f132555f.setTitleColor(this.f131952f);
    }
}
