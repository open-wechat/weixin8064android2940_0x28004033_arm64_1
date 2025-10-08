package com.tencent.mm.booter;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes11.dex */
public class h implements d4 {

    /* renamed from: d */
    public final /* synthetic */ i f60481d;

    public h(i iVar) {
        this.f60481d = iVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        this.f60481d.f60485d.f60340s.unLock();
        return false;
    }
}
