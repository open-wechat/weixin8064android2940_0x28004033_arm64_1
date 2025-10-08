package c72;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public final class p1 {

    /* renamed from: a, reason: collision with root package name */
    public final x f20129a;

    /* renamed from: b, reason: collision with root package name */
    public final String f20130b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f20131c;

    /* renamed from: d, reason: collision with root package name */
    public e80.a1 f20132d;

    public p1(x controller) {
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f20129a = controller;
        this.f20130b = controller.f20174m + "_SpamDrop";
        this.f20131c = oh5.h.a(m1.f20108d);
    }

    public final LinkedList a() {
        return (LinkedList) ((oh5.n) this.f20131c).getValue();
    }
}
