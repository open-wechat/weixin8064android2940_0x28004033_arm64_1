package com.tencent.mm.plugin.webview.modeltools;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public class d1 implements com.tencent.mm.ipcinvoker.wx_extension.v {
    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        m2.j("MicroMsg.WebViewReportOnLeaveHelper", "doReport callback errType:%d errCode:%d msg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
    }
}
