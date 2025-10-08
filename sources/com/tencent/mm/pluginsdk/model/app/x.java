package com.tencent.mm.pluginsdk.model.app;

import java.util.HashMap;

/* loaded from: classes9.dex */
public class x implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f178896d;

    public x(y yVar) {
        this.f178896d = yVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        ((HashMap) this.f178896d.f178914d).clear();
        return false;
    }
}
