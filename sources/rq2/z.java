package rq2;

import com.tencent.mm.autogen.mmdata.rpt.FlutterEngineGroupMemInfoStruct;

/* loaded from: classes11.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f348620d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f348621e;

    public z(f0 f0Var, g0 g0Var) {
        this.f348620d = f0Var;
        this.f348621e = g0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16;
        f0 f0Var = this.f348620d;
        f0Var.f348566a.f55326g = f0.a(f0Var);
        int iOrdinal = this.f348621e.ordinal();
        if (iOrdinal != 0) {
            i16 = 1;
            if (iOrdinal != 1) {
                i16 = 2;
                if (iOrdinal != 2) {
                    i16 = 3;
                }
            }
        } else {
            i16 = 0;
        }
        FlutterEngineGroupMemInfoStruct flutterEngineGroupMemInfoStruct = f0Var.f348566a;
        flutterEngineGroupMemInfoStruct.f55338s = i16;
        flutterEngineGroupMemInfoStruct.f55339t = f0Var.f348567b;
        flutterEngineGroupMemInfoStruct.f55335p = bd0.q.f14391s;
        flutterEngineGroupMemInfoStruct.f55336q = bd0.q.f14392t;
        flutterEngineGroupMemInfoStruct.f55337r = bd0.q.f14393u;
        flutterEngineGroupMemInfoStruct.k();
    }
}
