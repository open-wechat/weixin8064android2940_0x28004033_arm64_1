package dc4;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class b0 implements xb4.e {

    /* renamed from: a */
    public final /* synthetic */ f0 f209987a;

    /* renamed from: b */
    public final /* synthetic */ ui3.z f209988b;

    public b0(f0 f0Var, ui3.z zVar) {
        this.f209987a = f0Var;
        this.f209988b = zVar;
    }

    @Override // xb4.e
    public void a(long j16, long j17, boolean z16) {
        mj3.d dVar;
        mj3.d dVar2;
        mj3.d dVar3;
        StringBuilder sb6 = new StringBuilder("onCropCallback: [");
        sb6.append(j16);
        sb6.append(", ");
        sb6.append(j17);
        sb6.append("], onUp:");
        sb6.append(z16);
        sb6.append(", showTime start:");
        f0 f0Var = this.f209987a;
        kj3.a aVar = f0Var.f210013t;
        sb6.append((aVar == null || (dVar3 = aVar.f290587c) == null) ? null : Long.valueOf(dVar3.c()));
        sb6.append(" end:");
        kj3.a aVar2 = f0Var.f210013t;
        sb6.append((aVar2 == null || (dVar2 = aVar2.f290587c) == null) ? null : Long.valueOf(dVar2.b()));
        m2.j("MicroMsg.VLogTimeEditPlugin", sb6.toString(), null);
        if (f0Var.f210009p != j16) {
            f0Var.f210009p = j16;
            f0Var.f210010q = j17;
        } else {
            f0Var.f210009p = j16;
            f0Var.f210010q = j17;
            j16 = j17;
        }
        kj3.a aVar3 = f0Var.f210013t;
        if (aVar3 != null && (dVar = aVar3.f290586b) != null) {
            dVar.d(f0Var.f210009p, f0Var.f210010q);
        }
        ui3.y yVar = ui3.y.f373210d2;
        Bundle bundle = new Bundle();
        bundle.putLong("EDIT_CROP_VLOG_LENGTH_START_TIME_LONG", f0Var.f210009p);
        bundle.putLong("EDIT_CROP_VLOG_LENGTH_END_TIME_LONG", f0Var.f210010q);
        bundle.putLong("EDIT_CROP_VLOG_SEEKTIME_LONG", j16);
        bundle.putBoolean("EDIT_CROP_VLOG_ON_UP_BOOLEAN", z16);
        this.f209988b.l(yVar, bundle);
    }
}
