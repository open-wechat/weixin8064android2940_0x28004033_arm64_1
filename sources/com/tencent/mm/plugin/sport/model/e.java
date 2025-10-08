package com.tencent.mm.plugin.sport.model;

import android.os.Looper;
import com.tencent.mm.autogen.events.ExtStepCountEvent;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.kc;

/* loaded from: classes14.dex */
public class e implements at4.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f161892d;

    public e(f fVar) {
        this.f161892d = fVar;
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        Integer num = (Integer) obj;
        int iIntValue = num.intValue();
        f fVar = this.f161892d;
        if (iIntValue != 1 && iIntValue != 2 && iIntValue != 3) {
            if ((iIntValue == 4 || iIntValue == 5) && c0.b()) {
                long jB = fVar.b();
                if (fVar.f161894b == 0) {
                    fVar.f161894b = z.f161938a.a("KEY_LAST_UPLOAD_EXT_API_STEP_TIME_LONG", 0L);
                }
                boolean zD = c0.d(fVar.f161894b, kc.c());
                boolean zC = c0.c(fVar.a(), jB);
                m2.j("MicroMsg.Sport.ExtApiStepManager", "upload step %d %d result %b timeCondition %b stepCountCondition %b", num, Long.valueOf(jB), Boolean.valueOf((zC || zD) ? fVar.c(jB) : false), Boolean.valueOf(zD), Boolean.valueOf(zC));
                return;
            }
            return;
        }
        if (c0.b()) {
            long jB2 = fVar.b();
            if (num.intValue() == 1) {
                zC = fVar.c(jB2);
                ExtStepCountEvent extStepCountEvent = new ExtStepCountEvent();
                extStepCountEvent.f51559g.f214339a = 1;
                extStepCountEvent.b(Looper.getMainLooper());
            } else if (c0.c(fVar.a(), jB2)) {
                zC = fVar.c(jB2);
            }
            m2.j("MicroMsg.Sport.ExtApiStepManager", "upload step %d %d %b", num, Long.valueOf(jB2), Boolean.valueOf(zC));
        }
    }
}
