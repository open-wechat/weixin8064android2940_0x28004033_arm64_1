package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import java.io.IOException;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0002\u0018\u00002\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/g9;", "Lcom/tencent/mm/ipcinvoker/j;", "", "", "", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
final class g9 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        byte[] data = (byte[]) obj;
        kotlin.jvm.internal.o.g(data, "data");
        if5.j jVar = new if5.j();
        try {
            if5.j from = new if5.j().parseFrom(data);
            kotlin.jvm.internal.o.f(from, "parseFrom(...)");
            jVar = from;
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiPreviewAppMsgCommentImage", "parse launch info error: " + com.tencent.mm.sdk.platformtools.x8.H(e16, true), null);
        }
        yt.h3 h3Var = (yt.h3) bv4.n0.c(yt.h3.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        f9 f9Var = new f9(rVar);
        av.a2 a2Var = (av.a2) h3Var;
        a2Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        a2Var.Ba();
        kotlinx.coroutines.l.d(a2Var.f9373e, null, null, new av.u1(jVar, context, f9Var, null), 3, null);
    }
}
