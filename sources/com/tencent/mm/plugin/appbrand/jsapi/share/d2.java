package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.content.Intent;
import com.tencent.mm.ui.v9;

/* loaded from: classes6.dex */
public final class d2 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f78228d;

    public d2(di5.l lVar) {
        this.f78228d = lVar;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 != e2.f78237a) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.ShareGifToConversationLogic", "doShare, requestCode: " + i16 + " is not match", null);
            return;
        }
        di5.l lVar = this.f78228d;
        if (i17 == -1) {
            lVar.invoke(p2.f78313f);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.ShareGifToConversationLogic", "doShare, resultCode is not RESULT_OK: " + i17, null);
        lVar.invoke(p2.f78314g);
    }
}
