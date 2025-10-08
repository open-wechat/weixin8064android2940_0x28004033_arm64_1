package gu;

/* loaded from: classes7.dex */
public final class m3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f255971d;

    public m3(long j16) {
        this.f255971d = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.storage.y0 y0VarS0 = bu0.x2.Ra().S0(this.f255971d);
        if (y0VarS0 == null) {
            return;
        }
        y0VarS0.field_isExpand = true;
        bu0.x2.Ra().K1(y0VarS0, false);
    }
}
