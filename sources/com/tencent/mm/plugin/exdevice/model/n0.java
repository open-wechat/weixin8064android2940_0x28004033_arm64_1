package com.tencent.mm.plugin.exdevice.model;

import java.util.List;

/* loaded from: classes10.dex */
public class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final List f93451d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o0 f93452e;

    public n0(o0 o0Var, List list) {
        this.f93452e = o0Var;
        this.f93451d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "Wifi device heart beat", null);
        List<zv1.b> list = this.f93451d;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (zv1.b bVar : list) {
            yv1.h1.c().b(new aw1.k(bVar.field_brandName, bVar.field_deviceType, bVar.field_deviceID, 1));
        }
        this.f93452e.U.postDelayed(this, 300000L);
    }
}
