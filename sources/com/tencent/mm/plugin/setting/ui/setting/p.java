package com.tencent.mm.plugin.setting.ui.setting;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f151890d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(v vVar, Continuation continuation) {
        super(2, continuation);
        this.f151890d = vVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f151890d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Throwable {
        p pVar = (p) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        pVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        v vVar = this.f151890d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = vVar.f152094q;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        vVar.f152094q = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Setting.ColorSelfQRCodeGradientFgWhiteBgUIC", "dealNetSceneQrCode done, updateQrCode", null);
        vVar.N3(true);
        return oh5.f0.f319900a;
    }
}
