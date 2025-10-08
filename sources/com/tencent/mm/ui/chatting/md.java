package com.tencent.mm.ui.chatting;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;

/* loaded from: classes7.dex */
public class md implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WXMediaMessage f189768a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.m f189769b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ nd f189770c;

    public md(nd ndVar, WXMediaMessage wXMediaMessage, com.tencent.mm.pluginsdk.model.app.m mVar) {
        this.f189770c = ndVar;
        this.f189768a = wXMediaMessage;
        this.f189769b = mVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) throws Throwable {
        if (z16) {
            WXMediaMessage wXMediaMessage = this.f189768a;
            int type = wXMediaMessage.getType();
            nd ndVar = this.f189770c;
            com.tencent.mm.pluginsdk.model.app.m mVar = this.f189769b;
            String strJ = null;
            if (type == 8) {
                if (wXMediaMessage.thumbData == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WXAppMessageReceiver", "code should not reach here due to WXMediaMessage::checkArgs, sendEmoji Fail cause thumbData is null", null);
                    return;
                }
                strJ = ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).J(ndVar.f189802a.getContext(), wXMediaMessage, mVar.field_appId);
                if (strJ == null) {
                    return;
                }
            }
            nt0.ub.d().a(27, 1);
            WXMediaMessage wXMediaMessage2 = this.f189768a;
            String str2 = wXMediaMessage2.messageAction;
            String str3 = wXMediaMessage2.messageExt;
            com.tencent.mm.pluginsdk.model.app.t0.D(wXMediaMessage2, mVar.field_appId, mVar.field_appName, ndVar.f189803b.v(), 1, strJ);
        }
    }
}
