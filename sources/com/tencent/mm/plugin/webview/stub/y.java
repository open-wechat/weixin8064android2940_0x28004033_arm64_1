package com.tencent.mm.plugin.webview.stub;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.f8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import nt0.w6;
import nt0.x7;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class y extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f173528h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(s sVar, long j16, Void r46, String str) {
        super(j16, r46);
        this.f173528h = str;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        d3 d3VarG0;
        if (j1.a()) {
            o3 o3VarFa = ((u1) ((i3) j1.s(i3.class))).fa();
            String str = this.f173528h;
            d3 d3VarN = o3VarFa.n(str, true);
            if ((d3VarN == null || ((int) d3VarN.f61774x2) <= 0) && ((d3VarG0 = ((u1) ((i3) j1.s(i3.class))).fa().g0(str)) == null || ((int) d3VarG0.f61774x2) <= 0)) {
                ((w6) x7.a()).a(str, "", null);
            }
        }
        return null;
    }
}
