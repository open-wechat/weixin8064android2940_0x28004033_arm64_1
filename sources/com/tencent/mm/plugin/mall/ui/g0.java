package com.tencent.mm.plugin.mall.ui;

import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;

/* loaded from: classes9.dex */
public class g0 implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o3 f139607a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MallIndexBaseUIv2 f139608b;

    public g0(MallIndexBaseUIv2 mallIndexBaseUIv2, o3 o3Var) {
        this.f139608b = mallIndexBaseUIv2;
        this.f139607a = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", "btn click, hide dialog", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14419, this.f139608b.f139489m, 8);
        this.f139607a.z();
    }
}
