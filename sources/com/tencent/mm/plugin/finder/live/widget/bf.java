package com.tencent.mm.plugin.finder.live.widget;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class bf implements com.tencent.mm.plugin.finder.live.plugin.tn {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ jf f111338a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f111339b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Continuation f111340c;

    public bf(jf jfVar, int i16, Continuation continuation) {
        this.f111338a = jfVar;
        this.f111339b = i16;
        this.f111340c = continuation;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.tn
    public void a(boolean z16, int i16, com.tencent.mm.plugin.finder.live.plugin.sn errType, String str, Long l16, int i17, String str2, String str3, rb2.v1 v1Var) {
        kotlin.jvm.internal.o.g(errType, "errType");
        jf jfVar = this.f111338a;
        if (z16) {
            jfVar.f112199y = l16 != null ? l16.longValue() : 0L;
        } else {
            int iOrdinal = errType.ordinal();
            if (iOrdinal == 1) {
                jfVar.getClass();
                ah0.v.V(new cf(str3, jfVar));
            } else if (iOrdinal == 2) {
                if (i16 == 10003) {
                    jfVar.getClass();
                    ah0.v.V(new hf(jfVar, this.f111339b));
                } else {
                    jfVar.getClass();
                    ah0.v.V(new cf(str3, jfVar));
                }
            }
        }
        this.f111340c.resumeWith(Result.m311constructorimpl(Boolean.valueOf(z16)));
    }
}
