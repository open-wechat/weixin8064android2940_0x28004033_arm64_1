package com.tencent.mm.plugin.webview.webcompt;

import android.os.PowerManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f177753d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(y yVar) {
        super(0);
        this.f177753d = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        y yVar = this.f177753d;
        if (!yVar.f177759d) {
            Object systemService = a3.f181960a.getSystemService("power");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            if (!((PowerManager) systemService).isInteractive() || !x8.V0(a3.f181960a)) {
                h0 h0Var = f1.f177608e;
                m2.j("MicroMsg.WebComponent", "jsEngine pause", null);
                yVar.f177759d = true;
                h0.b(h0Var).pause();
            }
        }
        return oh5.f0.f319900a;
    }
}
