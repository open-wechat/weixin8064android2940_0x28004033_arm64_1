package com.tencent.mm.plugin.finder.megavideo.topstory.flow;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class q0 implements androidx.lifecycle.y {

    /* renamed from: d, reason: collision with root package name */
    public boolean f114066d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f114067e;

    /* renamed from: g, reason: collision with root package name */
    public boolean f114069g;

    /* renamed from: i, reason: collision with root package name */
    public boolean f114071i;

    /* renamed from: f, reason: collision with root package name */
    public final androidx.lifecycle.b0 f114068f = new androidx.lifecycle.b0(this);

    /* renamed from: h, reason: collision with root package name */
    public final List f114070h = new ArrayList();

    public final synchronized void a(di5.a event) {
        kotlin.jvm.internal.o.g(event, "event");
        if (this.f114069g) {
            event.invoke();
        } else {
            ((ArrayList) this.f114070h).add(event);
        }
    }

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        return this.f114068f;
    }
}
