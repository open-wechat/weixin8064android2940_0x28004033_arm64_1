package com.tencent.mm.plugin.webview.ui.tools.floatball;

import android.content.Intent;
import com.tencent.mm.pluginsdk.model.t3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes6.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f174138d;

    public d0(y yVar) {
        this.f174138d = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Intent intent = new Intent();
        y yVar = this.f174138d;
        intent.putExtra("rawUrl", yVar.f174184a);
        if (x8.K0(yVar.f174186c)) {
            return;
        }
        intent.putExtra("float_ball_key", yVar.f174186c);
        if (yVar.f174185b == null) {
            return;
        }
        String str = t3.b() ? z9.f182649a : z9.f182651c;
        kotlin.jvm.internal.o.d(str);
        com.tencent.mm.ipcinvoker.f.a(str, intent, c0.f174135d, null);
    }
}
