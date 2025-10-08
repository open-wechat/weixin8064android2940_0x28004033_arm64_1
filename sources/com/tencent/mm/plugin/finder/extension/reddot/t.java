package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final pp2.z8 f100128a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedList f100129b;

    public t(pp2.z8 manager) {
        kotlin.jvm.internal.o.g(manager, "manager");
        this.f100128a = manager;
        this.f100129b = new LinkedList();
    }

    public final void a() {
        LinkedList linkedList = this.f100129b;
        pp2.z8 z8Var = this.f100128a;
        linkedList.add(new l42.a(z8Var));
        linkedList.add(new l42.f());
        linkedList.add(new l42.j(z8Var));
    }
}
