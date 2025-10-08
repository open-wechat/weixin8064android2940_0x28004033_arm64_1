package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import java.util.Map;

/* loaded from: classes13.dex */
public class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vw.f f90521d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f90522e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f90523f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map f90524g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ o2 f90525h;

    public n1(o2 o2Var, vw.f fVar, int i16, String str, Map map) {
        this.f90525h = o2Var;
        this.f90521d = fVar;
        this.f90522e = i16;
        this.f90523f = str;
        this.f90524g = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        b bVar = this.f90525h.E;
        if (bVar == null) {
            return;
        }
        bVar.a(this.f90521d.f387007d, this.f90522e, this.f90523f, this.f90524g);
    }
}
