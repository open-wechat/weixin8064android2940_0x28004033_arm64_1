package io1;

import java.util.HashSet;

/* loaded from: classes10.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashSet f271628d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(HashSet hashSet) {
        super(1);
        this.f271628d = hashSet;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xl1.h it = (xl1.h) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (this.f271628d.contains(Long.valueOf(it.field_msgId))) {
            it.field_flags |= 1;
        }
        return oh5.f0.f319900a;
    }
}
