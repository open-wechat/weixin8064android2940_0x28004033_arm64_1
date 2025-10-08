package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ad implements tn {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f105964a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ wc f105965b;

    public ad(Continuation continuation, wc wcVar) {
        this.f105964a = continuation;
        this.f105965b = wcVar;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.tn
    public void a(boolean z16, int i16, sn errType, String str, Long l16, int i17, String str2, String str3, rb2.v1 v1Var) {
        kotlin.jvm.internal.o.g(errType, "errType");
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveChargePayPluginEx", "after pay left balance:" + l16, null);
        } else {
            int iOrdinal = errType.ordinal();
            wc wcVar = this.f105965b;
            if (iOrdinal == 1) {
                ah0.v.V(new bd(str3, wcVar));
            } else if (iOrdinal == 2) {
                if (i16 == 10003) {
                    ah0.v.V(new ed(wcVar));
                } else {
                    ah0.v.V(new bd(str3, wcVar));
                }
            }
        }
        this.f105964a.resumeWith(Result.m311constructorimpl(Boolean.valueOf(z16)));
    }
}
