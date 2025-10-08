package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class qq extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f108006d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f108007e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nr f108008f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qq(long j16, String str, nr nrVar) {
        super(0);
        this.f108006d = j16;
        this.f108007e = str;
        this.f108008f = nrVar;
    }

    @Override // di5.a
    public Object invoke() {
        Bundle bundle = new Bundle();
        bundle.putLong("PARAM_FINDER_LIVE_SEND_MSG_SESSION_ID", this.f108006d);
        bundle.putString("PARAM_FINDER_LIVE_NOTIFY_SEND_MSG_CONTENT", this.f108007e);
        this.f108008f.f107612p.statusChange(aj0.b.f3779l4, bundle);
        return oh5.f0.f319900a;
    }
}
