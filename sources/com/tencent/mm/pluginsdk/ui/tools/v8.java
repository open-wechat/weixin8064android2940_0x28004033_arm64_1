package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class v8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f181474d;

    /* renamed from: e */
    public final /* synthetic */ y8 f181475e;

    public v8(y8 y8Var, Context context) {
        this.f181475e = y8Var;
        this.f181474d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        y8 y8Var = this.f181475e;
        if (y8Var.f181534r) {
            return;
        }
        vk4.h hVar = vk4.h.f384002a;
        Context context = this.f181474d;
        y8Var.f181533q = hVar.a(context.getString(R.string.zq), context, y8Var.f181533q);
    }
}
