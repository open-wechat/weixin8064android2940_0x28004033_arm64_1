package com.tencent.mm.plugin.appbrand.launching.precondition;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.g9;

/* loaded from: classes8.dex */
public class h implements f4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f80119a;

    public h(f fVar) {
        this.f80119a = fVar;
    }

    @Override // f4.a
    public void accept(Object obj) {
        g9 g9Var = (g9) obj;
        f fVar = this.f80119a;
        Context baseContext = fVar.f80109b.f80087f.getBaseContext();
        String str = g9Var.f182101b;
        String str2 = g9Var.f182100a;
        String str3 = g9Var.f182102c;
        String str4 = g9Var.f182103d;
        DialogInterface.OnClickListener onClickListener = g9Var.f182104e;
        com.tencent.mm.plugin.appbrand.ipc.d.a(baseContext, str, str2, str3, str4, onClickListener, g9Var.f182105f, onClickListener);
        fVar.f80109b.f80087f.e(null, null);
    }
}
