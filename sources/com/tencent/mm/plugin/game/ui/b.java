package com.tencent.mm.plugin.game.ui;

/* loaded from: classes9.dex */
public class b implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ d f132602d;

    public b(d dVar) {
        this.f132602d = dVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        this.f132602d.notifyDataSetChanged();
        return false;
    }
}
