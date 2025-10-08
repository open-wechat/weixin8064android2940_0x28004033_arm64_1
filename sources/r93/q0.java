package r93;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.eg4;

/* loaded from: classes9.dex */
public final class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiTaskInfo f343613d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u0 f343614e;

    public q0(MultiTaskInfo multiTaskInfo, u0 u0Var) {
        this.f343613d = multiTaskInfo;
        this.f343614e = u0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        oh5.f0 f0Var;
        eg4 eg4VarE0;
        com.tencent.mm.plugin.multitask.u0 u0Var = com.tencent.mm.plugin.multitask.u0.f141695a;
        MultiTaskInfo multiTaskInfo = this.f343613d;
        Bitmap bitmapA = s93.b.f354099a.a(u0Var.c(multiTaskInfo), null);
        Integer numValueOf = bitmapA != null ? Integer.valueOf(bitmapA.getWidth()) : null;
        Integer numValueOf2 = bitmapA != null ? Integer.valueOf(bitmapA.getHeight()) : null;
        u0 u0Var2 = this.f343614e;
        MultiTaskInfo multiTaskInfo2 = this.f343613d;
        if (numValueOf == null || numValueOf2 == null) {
            f0Var = null;
        } else {
            ah0.v.V(new o0(u0Var2, numValueOf.intValue(), multiTaskInfo2, numValueOf2.intValue(), bitmapA));
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            StringBuilder sb6 = new StringBuilder("showSnapshotUIC, error! id:");
            sb6.append(multiTaskInfo != null ? multiTaskInfo.field_id : null);
            sb6.append(", title:");
            sb6.append((multiTaskInfo == null || (eg4VarE0 = multiTaskInfo.E0()) == null) ? null : eg4VarE0.getString(1));
            m2.j("MicroMsg.SnapShotMultiTaskUIC", sb6.toString(), null);
            ah0.v.V(new p0(this.f343614e));
        }
    }
}
