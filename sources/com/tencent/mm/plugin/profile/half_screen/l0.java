package com.tencent.mm.plugin.profile.half_screen;

import java.util.ArrayList;
import java.util.function.Predicate;

/* loaded from: classes.dex */
public final class l0 implements Predicate {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f144730a;

    public l0(ArrayList arrayList) {
        this.f144730a = arrayList;
    }

    @Override // java.util.function.Predicate
    public boolean test(Object obj) {
        rf3.h it = (rf3.h) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return !this.f144730a.contains(it.f344946h);
    }
}
