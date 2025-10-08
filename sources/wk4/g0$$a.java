package wk4;

import com.tencent.mm.storage.v8;

/* loaded from: classes7.dex */
public final /* synthetic */ class g0$$a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f393191d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f393192e;

    public /* synthetic */ g0$$a(g0 g0Var, long j16) {
        this.f393191d = g0Var;
        this.f393192e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = 0;
        while (true) {
            g0 g0Var = this.f393191d;
            if (i16 >= g0Var.f393189d.f183822d.size()) {
                return;
            }
            v8 v8Var = (v8) g0Var.f393189d.f183822d.get(i16);
            if (v8Var.f183843d == this.f393192e) {
                g0Var.f393189d.f183822d.remove(v8Var);
                g0Var.c();
                return;
            }
            i16++;
        }
    }
}
