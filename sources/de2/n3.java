package de2;

import com.tencent.mm.plugin.finder.assist.s8;
import com.tencent.mm.plugin.finder.assist.u8;
import com.tencent.mm.plugin.finder.assist.z8;

/* loaded from: classes3.dex */
public final class n3 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k4 f210480a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f210481b;

    public n3(k4 k4Var, int i16) {
        this.f210480a = k4Var;
        this.f210481b = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        u8 u8Var = u8.f97112a;
        s8.f97066b = 0;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(u8.f97115d, 1122L);
        z8 z8Var = z8.f97262a;
        tb2.e eVar = this.f210480a.f389186a;
        int i16 = this.f210481b;
        StringBuilder sb6 = new StringBuilder("0-vBitrate:");
        sh0.w wVar = sh0.w.f356154a;
        sb6.append(sh0.w.f356156c);
        z8Var.b(eVar, 1122, i16, "anchorErrorCancel", sb6.toString());
    }
}
