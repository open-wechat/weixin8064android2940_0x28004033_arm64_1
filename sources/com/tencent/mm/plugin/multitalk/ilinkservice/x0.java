package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import wq4.y40;

/* loaded from: classes13.dex */
public class x0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ y40 f141053d;

    /* renamed from: e */
    public final /* synthetic */ y0 f141054e;

    public x0(y0 y0Var, y40 y40Var) {
        this.f141054e = y0Var;
        this.f141053d = y40Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "recv invite busy callback!", null);
        y0 y0Var = this.f141054e;
        y40 y40Var = this.f141053d;
        if (y40Var != null) {
            Map map = y0Var.f141059a.f140821e2;
            if (map != null && ((ConcurrentHashMap) map).size() > 0) {
                ((ConcurrentHashMap) y0Var.f141059a.f140821e2).clear();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "recv invite busy, imroomid:%d roomid:%d selfmemberid:%d", Long.valueOf(y40Var.f414886d), Long.valueOf(y40Var.f414887e), Integer.valueOf(y40Var.f414889g));
        }
        i4 i4Var = y0Var.f141059a;
        i4 i4Var2 = i4.INSTANCE;
        i4Var.t();
    }
}
