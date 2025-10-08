package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes13.dex */
public class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f141065d;

    public z0(a1 a1Var) {
        this.f141065d = a1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        a1 a1Var = this.f141065d;
        Map map = a1Var.f140705a.f140821e2;
        i4 i4Var = a1Var.f140705a;
        if (map != null && ((ConcurrentHashMap) map).size() > 0) {
            ((ConcurrentHashMap) i4Var.f140821e2).clear();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "accept call timeout", null);
        c cVar = i4Var.Y;
        cVar.getClass();
        com.tencent.mm.sdk.platformtools.x3.h(new e(cVar, i4Var.f140822f));
        i4Var.t();
    }
}
