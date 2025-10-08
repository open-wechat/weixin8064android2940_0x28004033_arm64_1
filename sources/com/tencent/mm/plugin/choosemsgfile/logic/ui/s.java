package com.tencent.mm.plugin.choosemsgfile.logic.ui;

/* loaded from: classes13.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f90174d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f90175e;

    public s(t tVar, int i16) {
        this.f90175e = tVar;
        this.f90174d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        t tVar = this.f90175e;
        u uVar = tVar.f90179g;
        uVar.f90180d.f90149h = false;
        uVar.f90147b.A(tVar.f90178f, this.f90174d);
    }
}
