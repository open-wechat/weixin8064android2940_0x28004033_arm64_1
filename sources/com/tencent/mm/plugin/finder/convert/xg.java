package com.tencent.mm.plugin.finder.convert;

/* loaded from: classes2.dex */
public final class xg implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h42.a f99251d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ji f99252e;

    public xg(h42.a aVar, ji jiVar) {
        this.f99251d = aVar;
        this.f99252e = jiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = ((h42.u) this.f99251d).f258977e;
        ji jiVar = this.f99252e;
        if (i16 == jiVar.f98111u || jiVar.f98113w) {
            return;
        }
        jiVar.B();
        jiVar.f98113w = true;
    }
}
