package com.tencent.mm.plugin.webview.luggage.menu;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.plugin.webview.luggage.e0;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes6.dex */
public class e implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ e0 f172531d;

    /* renamed from: e */
    public final /* synthetic */ Context f172532e;

    public e(h hVar, e0 e0Var, Context context) {
        this.f172531d = e0Var;
        this.f172532e = context;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        boolean z16 = ((Bundle) obj).getBoolean(oa.b.SUCCESS);
        this.f172531d.f443451i.c(new b(this, z16));
        x3.h(new d(this, z16));
    }
}
