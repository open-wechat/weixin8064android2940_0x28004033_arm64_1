package com.tencent.mm.ui.tools;

import android.content.Intent;
import android.graphics.Bitmap;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXWebpageObject;
import wq4.l44;

/* loaded from: classes9.dex */
public class c8 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f197065a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ShareImgUI f197066b;

    public c8(ShareImgUI shareImgUI, String str) {
        this.f197066b = shareImgUI;
        this.f197065a = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            final WXMediaMessage wXMediaMessage = new WXMediaMessage(new WXWebpageObject(this.f197065a));
            l44 l44Var = (l44) fVar.f66523d;
            wXMediaMessage.title = l44Var.f403741d;
            wXMediaMessage.description = l44Var.f403743f;
            ((c30.i) ((d30.m0) bv4.n0.c(d30.m0.class))).sa(((l44) fVar.f66523d).f403742e, new d30.l0() { // from class: com.tencent.mm.ui.tools.c8$$a
                @Override // d30.l0
                public final void a(String str, Bitmap bitmap, String str2) {
                    c8 c8Var = this.f197067a;
                    c8Var.getClass();
                    com.tencent.mm.sdk.platformtools.x3.h(new d8(c8Var, wXMediaMessage, bitmap));
                }
            });
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "Parse Url success title: " + wXMediaMessage.title + " description: " + wXMediaMessage.description + " imageUrl: " + ((l44) fVar.f66523d).f403742e, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "Parse Url fail errType: " + fVar.f66520a + " errCode: " + fVar.f66521b + " errMsg: " + fVar.f66522c, null);
            ShareImgUI shareImgUI = this.f197066b;
            Intent intent = shareImgUI.getIntent();
            int i16 = ShareImgUI.f196908x;
            shareImgUI.T6(intent);
        }
        return fVar;
    }
}
