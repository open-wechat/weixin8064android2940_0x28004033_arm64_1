package com.tencent.mm.plugin.finder.profile.widget;

import java.util.Iterator;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import wq4.dt1;
import wq4.ns0;

/* loaded from: classes.dex */
public final class x2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f117942a;

    public x2(Continuation continuation) {
        this.f117942a = continuation;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        boolean zD = m82.g.d(fVar);
        Continuation continuation = this.f117942a;
        if (zD) {
            Iterator it = ((dt1) fVar.f66523d).getList(1).iterator();
            while (true) {
                if (!it.hasNext()) {
                    Result.Companion companion = Result.INSTANCE;
                    continuation.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
                    break;
                }
                ns0 ns0Var = (ns0) it.next();
                StringBuilder sb6 = new StringBuilder("#cgiModNoticeInfo ret:");
                kotlin.jvm.internal.o.d(ns0Var);
                sb6.append(ah0.b0.g(ns0Var));
                com.tencent.mm.sdk.platformtools.m2.j("FinderMoreLiveNoticeListWidget", sb6.toString(), null);
                if (ns0Var.getInteger(0) == 10) {
                    if (ns0Var.getInteger(1) == 0) {
                        Result.Companion companion2 = Result.INSTANCE;
                        continuation.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
                    } else {
                        Result.Companion companion3 = Result.INSTANCE;
                        continuation.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
                    }
                }
            }
        } else {
            StringBuilder sb7 = new StringBuilder("#cgiModNoticeInfo errType ");
            sb7.append(fVar != null ? Integer.valueOf(fVar.f66520a) : null);
            sb7.append(",errCode:");
            sb7.append(fVar != null ? Integer.valueOf(fVar.f66521b) : null);
            sb7.append(",errMsg:");
            sb7.append(fVar != null ? fVar.f66522c : null);
            com.tencent.mm.sdk.platformtools.m2.e("FinderMoreLiveNoticeListWidget", sb7.toString(), null);
            Result.Companion companion4 = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
        }
        return oh5.f0.f319900a;
    }
}
