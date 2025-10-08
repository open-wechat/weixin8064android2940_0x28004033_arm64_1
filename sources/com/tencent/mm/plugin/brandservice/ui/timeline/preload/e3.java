package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes6.dex */
public final class e3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f88908d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f88909e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f88910f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(kotlin.jvm.internal.h0 h0Var, String str, kotlin.jvm.internal.c0 c0Var) {
        super(1);
        this.f88908d = h0Var;
        this.f88909e = str;
        this.f88910f = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        String str = (String) obj;
        ReentrantLock reentrantLock = j3.f88963c;
        kotlin.jvm.internal.h0 h0Var = this.f88908d;
        String str2 = this.f88909e;
        kotlin.jvm.internal.c0 c0Var = this.f88910f;
        reentrantLock.lock();
        if (str != null) {
            try {
                z16 = str.length() == 0;
            } catch (Throwable th6) {
                reentrantLock.unlock();
                throw th6;
            }
        }
        if (!z16 && !kotlin.jvm.internal.o.b(str, "null") && !kotlin.jvm.internal.o.b(str, "undefined")) {
            h0Var.f292782d = "_manifest_" + d.j(str2) + '_' + str;
        }
        j3.f88964d.signalAll();
        c0Var.f292771d = false;
        reentrantLock.unlock();
        return oh5.f0.f319900a;
    }
}
