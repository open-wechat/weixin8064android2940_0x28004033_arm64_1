package com.tencent.mm.plugin.webview.ui.tools.media;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class w0 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public static final w0 f175769a = new w0();

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        m2.j("MicroMsg.MpVideoShareReport", "appmsg_report errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
    }
}
