package com.tencent.mm.plugin.appbrand.launching.teenmode;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n\u00a2\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "<anonymous parameter 0>", "", "_bizKey", "", "_isAuthed", "Loh5/f0;", "invoke", "(ILjava/lang/String;Z)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class AppBrandTeenModeTempAuthMgr$IPCGoAuthTask$handleRequest$1 extends q implements di5.q {
    final /* synthetic */ AppBrandTeenModeTempAuthMgr$IPCGoAuthTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandTeenModeTempAuthMgr$IPCGoAuthTask$handleRequest$1(AppBrandTeenModeTempAuthMgr$IPCGoAuthTask appBrandTeenModeTempAuthMgr$IPCGoAuthTask) {
        super(3);
        this.this$0 = appBrandTeenModeTempAuthMgr$IPCGoAuthTask;
    }

    @Override // di5.q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke(((Number) obj).intValue(), (String) obj2, ((Boolean) obj3).booleanValue());
        return f0.f319900a;
    }

    public final void invoke(int i16, String _bizKey, boolean z16) {
        o.g(_bizKey, "_bizKey");
        m2.j("MicroMsg.AppBrandTeenModeTempAuthMgr", "IPCGoAuthTask callback", null);
        AppBrandTeenModeTempAuthMgr$IPCGoAuthTask appBrandTeenModeTempAuthMgr$IPCGoAuthTask = this.this$0;
        AppBrandTeenModeTempAuthMgr$IPCGoAuthResult appBrandTeenModeTempAuthMgr$IPCGoAuthResult = new AppBrandTeenModeTempAuthMgr$IPCGoAuthResult();
        appBrandTeenModeTempAuthMgr$IPCGoAuthResult.setBizKey(_bizKey);
        appBrandTeenModeTempAuthMgr$IPCGoAuthResult.setCanGoOn(z16);
        appBrandTeenModeTempAuthMgr$IPCGoAuthTask.finishProcess(appBrandTeenModeTempAuthMgr$IPCGoAuthResult);
    }
}
