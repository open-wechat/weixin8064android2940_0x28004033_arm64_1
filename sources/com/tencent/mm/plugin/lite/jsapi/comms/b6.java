package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Intent;
import com.tencent.mm.ui.v9;

/* loaded from: classes6.dex */
public final class b6 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f135007d;

    public b6(di5.l lVar) {
        this.f135007d = lVar;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        di5.l lVar = this.f135007d;
        if (i17 == -1) {
            lVar.invoke(y5.f135218d);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppSendGifToConversation", "doShare, resultCode is not RESULT_OK: " + i17, null);
        lVar.invoke(y5.f135219e);
    }
}
