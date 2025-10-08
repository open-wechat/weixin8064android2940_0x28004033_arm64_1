package xb4;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import ui3.y;
import ui3.z;

/* loaded from: classes13.dex */
public final class o implements e {

    /* renamed from: a */
    public final /* synthetic */ s f422247a;

    /* renamed from: b */
    public final /* synthetic */ z f422248b;

    public o(s sVar, z zVar) {
        this.f422247a = sVar;
        this.f422248b = zVar;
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
        s sVar = this.f422247a;
        kj3.a aVar = sVar.f422263t;
        sb6.append((aVar == null || (dVar3 = aVar.f290587c) == null) ? null : Long.valueOf(dVar3.c()));
        sb6.append(" end:");
        kj3.a aVar2 = sVar.f422263t;
        sb6.append((aVar2 == null || (dVar2 = aVar2.f290587c) == null) ? null : Long.valueOf(dVar2.b()));
        m2.j("MicroMsg.VLogTimeEditPlugin", sb6.toString(), null);
        if (sVar.f422259p != j16) {
            sVar.f422259p = j16;
            sVar.f422260q = j17;
        } else {
            sVar.f422259p = j16;
            sVar.f422260q = j17;
            j16 = j17;
        }
        kj3.a aVar3 = sVar.f422263t;
        if (aVar3 != null && (dVar = aVar3.f290586b) != null) {
            dVar.d(sVar.f422259p, sVar.f422260q);
        }
        y yVar = y.f373210d2;
        Bundle bundle = new Bundle();
        bundle.putLong("EDIT_CROP_VLOG_LENGTH_START_TIME_LONG", sVar.f422259p);
        bundle.putLong("EDIT_CROP_VLOG_LENGTH_END_TIME_LONG", sVar.f422260q);
        bundle.putLong("EDIT_CROP_VLOG_SEEKTIME_LONG", j16);
        bundle.putBoolean("EDIT_CROP_VLOG_ON_UP_BOOLEAN", z16);
        this.f422248b.l(yVar, bundle);
    }
}
