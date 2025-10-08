package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import b45.u5;
import kotlin.Metadata;
import nt0.b2;
import p53.s1;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/gamelife/c0;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/gamelife/SendMsgParams;", "Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/gamelife/GamelifeGeneralReturnParam;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes9.dex */
final class c0 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        f fVar;
        SendMsgParams sendMsgParams = (SendMsgParams) obj;
        if (sendMsgParams == null) {
            if (rVar != null) {
                rVar.a(new GamelifeGeneralReturnParam(false, "system err"));
                return;
            }
            return;
        }
        iw2.t tVarGa = ((iw2.q) ((dw2.a0) bv4.n0.c(dw2.a0.class))).ga();
        String str = sendMsgParams.f176038d;
        if (tVarGa.G0(str).systemRowid == -1) {
            if (rVar != null) {
                rVar.a(new GamelifeGeneralReturnParam(false, "no conversation"));
                return;
            }
            return;
        }
        f.f176050e.getClass();
        f[] fVarArrValues = f.values();
        int length = fVarArrValues.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                fVar = null;
                break;
            }
            fVar = fVarArrValues[i16];
            if (fVar.f176052d == sendMsgParams.f176042h) {
                break;
            } else {
                i16++;
            }
        }
        int i17 = fVar == null ? -1 : b0.f176043a[fVar.ordinal()];
        String selfUserName = sendMsgParams.f176040f;
        String content = sendMsgParams.f176039e;
        if (i17 == 1) {
            kotlin.jvm.internal.o.g(content, "content");
            kotlin.jvm.internal.o.g(selfUserName, "selfUserName");
            ((u5) s1.a()).Fa(str, content, b2.A(str), 0);
        } else if (i17 == 2) {
            kotlin.jvm.internal.o.g(content, "md5");
        } else if (i17 != 3) {
            if (rVar != null) {
                rVar.a(new GamelifeGeneralReturnParam(false, "system err"));
                return;
            }
            return;
        } else {
            kotlin.jvm.internal.o.g(content, "content");
            String talker = sendMsgParams.f176041g;
            kotlin.jvm.internal.o.g(talker, "talker");
            kotlin.jvm.internal.o.g(selfUserName, "selfUserName");
        }
        if (rVar != null) {
            rVar.a(new GamelifeGeneralReturnParam(true, "sendmsg"));
        }
    }
}
