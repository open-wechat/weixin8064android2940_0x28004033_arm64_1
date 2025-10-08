package com.tencent.mm.ui.report;

import java.util.function.Predicate;
import kotlin.jvm.internal.o;

/* loaded from: classes15.dex */
public final class h0 implements Predicate {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f196508a;

    public h0(String str) {
        this.f196508a = str;
    }

    @Override // java.util.function.Predicate
    public boolean test(Object obj) {
        String key = (String) obj;
        o.g(key, "key");
        return wk5.i0.w(key, this.f196508a, false);
    }
}
