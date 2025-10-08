package rq2;

import com.tencent.mm.autogen.mmdata.rpt.FlutterEngineGroupMemInfoStruct;
import com.tencent.pigeon.mm_foundation.FlutterMemInfo;

/* loaded from: classes11.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f348552d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FlutterMemInfo f348553e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f348554f;

    public a0(f0 f0Var, FlutterMemInfo flutterMemInfo, boolean z16) {
        this.f348552d = f0Var;
        this.f348553e = flutterMemInfo;
        this.f348554f = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f0 f0Var = this.f348552d;
        f0Var.f348566a.f55328i = f0.a(f0Var);
        FlutterEngineGroupMemInfoStruct flutterEngineGroupMemInfoStruct = f0Var.f348566a;
        flutterEngineGroupMemInfoStruct.f55326g = flutterEngineGroupMemInfoStruct.f55328i;
        FlutterMemInfo flutterMemInfo = this.f348553e;
        if (flutterMemInfo != null) {
            flutterEngineGroupMemInfoStruct.f55330k = flutterMemInfo.getVmSize();
            flutterEngineGroupMemInfoStruct.f55332m = flutterMemInfo.getImageSize();
            flutterEngineGroupMemInfoStruct.f55334o = flutterMemInfo.getPictureSize();
        } else {
            flutterEngineGroupMemInfoStruct.f55330k = 0L;
            flutterEngineGroupMemInfoStruct.f55332m = 0L;
            flutterEngineGroupMemInfoStruct.f55334o = 0L;
        }
        flutterEngineGroupMemInfoStruct.f55338s = this.f348554f ? 10 : 11;
        flutterEngineGroupMemInfoStruct.f55339t = f0Var.f348567b;
        flutterEngineGroupMemInfoStruct.f55335p = bd0.q.f14391s;
        flutterEngineGroupMemInfoStruct.f55336q = bd0.q.f14392t;
        flutterEngineGroupMemInfoStruct.f55337r = bd0.q.f14393u;
        flutterEngineGroupMemInfoStruct.k();
    }
}
