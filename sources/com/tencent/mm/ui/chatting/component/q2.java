package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public final class q2 {

    /* renamed from: a, reason: collision with root package name */
    public final Class f187982a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f187983b;

    public q2(Class clazz, Class instanceClazz) {
        kotlin.jvm.internal.o.g(clazz, "clazz");
        kotlin.jvm.internal.o.g(instanceClazz, "instanceClazz");
        this.f187982a = clazz;
        this.f187983b = instanceClazz;
    }

    public final ym.e a() {
        Class clazz = this.f187983b;
        kotlin.jvm.internal.o.g(clazz, "clazz");
        try {
            return (ym.e) clazz.newInstance();
        } catch (IllegalAccessException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("ChattingComponentFactory", e16, "", new Object[0]);
            return null;
        } catch (InstantiationException e17) {
            com.tencent.mm.sdk.platformtools.m2.n("ChattingComponentFactory", e17, "", new Object[0]);
            return null;
        }
    }
}
