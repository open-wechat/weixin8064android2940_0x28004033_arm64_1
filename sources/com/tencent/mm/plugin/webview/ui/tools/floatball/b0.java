package com.tencent.mm.plugin.webview.ui.tools.floatball;

import android.content.Intent;
import com.tencent.mm.pluginsdk.model.t3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import rg0.j1;
import wk5.n0;

/* loaded from: classes6.dex */
public final class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f174134d;

    public b0(y yVar) {
        this.f174134d = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y yVar = this.f174134d;
        String str = yVar.f174184a;
        boolean z16 = false;
        if ((str == null || n0.K(str)) || x8.K0(yVar.f174186c)) {
            return;
        }
        h0 h0Var = h0.f174146a;
        if (h0.f174149d.containsKey(yVar.f174186c)) {
            return;
        }
        String str2 = yVar.f174184a;
        sj1.u uVar = (sj1.u) j1.s(sj1.u.class);
        if (uVar != null && ((rj1.f0) uVar).n(str2)) {
            z16 = true;
        }
        if (z16) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", yVar.f174184a);
            intent.putExtra("float_ball_key", yVar.f174186c);
            String str3 = t3.b() ? z9.f182649a : z9.f182651c;
            kotlin.jvm.internal.o.d(str3);
            com.tencent.mm.ipcinvoker.f.a(str3, intent, z.f174188d, new a0(yVar));
        }
    }
}
