package com.tencent.mm.pluginsdk.model.app;

/* loaded from: classes9.dex */
public class j implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ l f178698d;

    public j(l lVar) {
        this.f178698d = lVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        this.f178698d.f178727d.clear();
        return false;
    }
}
