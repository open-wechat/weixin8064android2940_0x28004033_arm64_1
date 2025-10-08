package com.tencent.mm.plugin.fts.ui.widget;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class o implements ej.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f129966a;

    public o(s sVar) {
        this.f129966a = sVar;
    }

    @Override // ej.l
    public void onJumpAppCancel() throws JSONException {
        this.f129966a.f129978b.W3(ph4.a.f327350t, ph4.b.f327369u);
    }

    @Override // ej.l
    public void onJumpAppCheckExpose() throws JSONException {
        this.f129966a.f129978b.W3(ph4.a.f327348r, ph4.b.f327369u);
    }

    @Override // ej.l
    public void onJumpAppFail() {
        m2.e("MicroMsg.FTS.FTSActionBarAISearchViewModel", "[handleYuanbaoAdClick] adInfo is not null but jump failed.", null);
    }

    @Override // ej.l
    public void onJumpAppSuccess() throws JSONException {
        this.f129966a.f129978b.W3(ph4.a.f327349s, ph4.b.f327369u);
    }

    @Override // ej.l
    public void onJumpDownloadPage() throws JSONException {
        this.f129966a.f129978b.W3(ph4.a.f327352v, ph4.b.f327369u);
    }
}
