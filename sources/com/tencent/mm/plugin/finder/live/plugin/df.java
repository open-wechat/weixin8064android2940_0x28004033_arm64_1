package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class df implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f106376d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vf f106377e;

    public df(int i16, vf vfVar) {
        this.f106376d = i16;
        this.f106377e = vfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f106376d;
        if (i16 >= 0) {
            vf vfVar = this.f106377e;
            if (i16 < vfVar.F.f318257m.size()) {
                vfVar.F.notifyItemChanged(i16);
            }
        }
    }
}
