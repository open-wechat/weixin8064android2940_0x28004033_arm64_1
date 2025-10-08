package com.tencent.mm.feature.lite;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public class a0 implements ec0.e {
    public a0(i iVar) {
    }

    @Override // ec0.e
    public void a(String str) {
        m2.j("MicroMsg.LiteAppFeatureService", "checkGameLiteApp onError: " + str, null);
    }

    @Override // ec0.e
    public void onSuccess(String str) {
        m2.j("MicroMsg.LiteAppFeatureService", "checkGameLiteApp onSuccess: " + str, null);
    }
}
