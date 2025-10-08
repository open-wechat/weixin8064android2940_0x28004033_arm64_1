package com.tencent.mm.plugin.offline;

/* loaded from: classes10.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f143971d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f143972e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f143973f;

    public x(a0 a0Var, int i16, int i17) {
        this.f143973f = a0Var;
        this.f143971d = i16;
        this.f143972e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f143973f.b(this.f143971d, this.f143972e);
    }
}
