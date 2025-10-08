package com.tencent.mm.pluginsdk.ui.otherway;

import java.util.function.Predicate;

/* loaded from: classes6.dex */
public final class l implements Predicate {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f180544a;

    public l(String str) {
        this.f180544a = str;
    }

    @Override // java.util.function.Predicate
    public boolean test(Object obj) {
        u it = (u) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return kotlin.jvm.internal.o.b(it.b(), this.f180544a);
    }
}
