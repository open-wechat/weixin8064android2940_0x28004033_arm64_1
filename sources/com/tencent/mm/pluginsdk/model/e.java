package com.tencent.mm.pluginsdk.model;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes6.dex */
public final class e implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f178995d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f178996e;

    public e(f fVar, String str) {
        this.f178995d = fVar;
        this.f178996e = str;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        f fVar = this.f178995d;
        fVar.getClass();
        String bizUserName = this.f178996e;
        kotlin.jvm.internal.o.g(bizUserName, "bizUserName");
        z.f179182a.a(bizUserName, false, fVar.f179002a, new d(fVar));
        return true;
    }
}
