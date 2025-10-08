package com.tencent.mm.plugin.appbrand.launching.teenmode;

import di5.p;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import wk5.i0;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n\u00a2\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "<anonymous parameter 0>", "", "bizKey", "", "isAuthed", "Loh5/f0;", "invoke", "(ILjava/lang/String;Z)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes4.dex */
final class AppBrandTeenModeTempAuthMgr$jumpToSendAuthorizationReqUI$1 extends q implements di5.q {
    final /* synthetic */ p $afterCheckAuthCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandTeenModeTempAuthMgr$jumpToSendAuthorizationReqUI$1(p pVar) {
        super(3);
        this.$afterCheckAuthCallback = pVar;
    }

    @Override // di5.q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke(((Number) obj).intValue(), (String) obj2, ((Boolean) obj3).booleanValue());
        return f0.f319900a;
    }

    public final void invoke(int i16, String bizKey, boolean z16) {
        o.g(bizKey, "bizKey");
        p pVar = this.$afterCheckAuthCallback;
        String strU = i0.u(bizKey, "weapp_", "", false);
        pVar.invoke(strU != null ? strU : "", Boolean.valueOf(z16));
    }
}
