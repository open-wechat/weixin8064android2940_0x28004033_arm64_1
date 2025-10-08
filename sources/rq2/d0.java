package rq2;

import com.tencent.mm.autogen.mmdata.rpt.FlutterEngineGroupMemInfoStruct;
import com.tencent.pigeon.mm_foundation.FlutterMemInfo;

/* loaded from: classes11.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f348560d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FlutterMemInfo f348561e;

    public d0(f0 f0Var, FlutterMemInfo flutterMemInfo) {
        this.f348560d = f0Var;
        this.f348561e = flutterMemInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f0 f0Var = this.f348560d;
        f0Var.f348566a.f55327h = f0.a(f0Var);
        FlutterEngineGroupMemInfoStruct flutterEngineGroupMemInfoStruct = f0Var.f348566a;
        flutterEngineGroupMemInfoStruct.f55325f = flutterEngineGroupMemInfoStruct.f55327h;
        FlutterMemInfo flutterMemInfo = this.f348561e;
        if (flutterMemInfo == null) {
            flutterEngineGroupMemInfoStruct.f55329j = 0L;
            flutterEngineGroupMemInfoStruct.f55331l = 0L;
            flutterEngineGroupMemInfoStruct.f55333n = 0L;
        } else {
            flutterEngineGroupMemInfoStruct.f55329j = flutterMemInfo.getVmSize();
            f0Var.f348566a.f55331l = flutterMemInfo.getImageSize();
            f0Var.f348566a.f55333n = flutterMemInfo.getPictureSize();
        }
    }
}
