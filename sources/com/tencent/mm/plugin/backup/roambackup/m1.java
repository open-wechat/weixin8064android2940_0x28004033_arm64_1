package com.tencent.mm.plugin.backup.roambackup;

/* loaded from: classes7.dex */
public final class m1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o1 f87231d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f87232e;

    public m1(o1 o1Var, String str) {
        this.f87231d = o1Var;
        this.f87232e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        oh5.l lVar = (oh5.l) this.f87231d.f87246e.remove(this.f87232e);
        if (lVar != null) {
            ue.e.e(new l1(lVar));
        }
    }
}
