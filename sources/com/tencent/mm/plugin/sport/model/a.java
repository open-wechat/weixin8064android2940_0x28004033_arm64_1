package com.tencent.mm.plugin.sport.model;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.kc;

/* loaded from: classes14.dex */
public class a implements at4.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f161882d;

    public a(d dVar) {
        this.f161882d = dVar;
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        Integer num = (Integer) obj;
        int iIntValue = num.intValue();
        d dVar = this.f161882d;
        if (iIntValue == 1 || iIntValue == 2 || iIntValue == 3) {
            t.d();
            dVar.getClass();
            if (c0.a(a3.f181960a) && c0.e()) {
                dVar.b();
                long jA = dVar.a();
                if (num.intValue() == 1) {
                    zD = dVar.d(jA);
                } else {
                    if (dVar.f161890c == 0) {
                        dVar.f161890c = z.f161938a.a("KEY_LAST_UPLOAD_DEVICE_STEP_COUNT_LONG", 0L);
                    }
                    if (c0.c(dVar.f161890c, jA)) {
                        zD = dVar.d(jA);
                    }
                }
                m2.j("MicroMsg.Sport.DeviceStepManager", "upload step %d %d %b", num, Long.valueOf(jA), Boolean.valueOf(zD));
                return;
            }
            return;
        }
        if (iIntValue == 4 || iIntValue == 5) {
            t.d();
            dVar.getClass();
            if (c0.a(a3.f181960a) && c0.e()) {
                dVar.b();
                long jA2 = dVar.a();
                if (dVar.f161891d == 0) {
                    dVar.f161891d = z.f161938a.a("KEY_LAST_UPLOAD_DEVICE_STEP_TIME_LONG", 0L);
                }
                boolean zD = c0.d(dVar.f161891d, kc.c());
                if (dVar.f161890c == 0) {
                    dVar.f161890c = z.f161938a.a("KEY_LAST_UPLOAD_DEVICE_STEP_COUNT_LONG", 0L);
                }
                boolean zC = c0.c(dVar.f161890c, jA2);
                m2.j("MicroMsg.Sport.DeviceStepManager", "upload step %d %d result %b timeCondition %b stepCountCondition %b", num, Long.valueOf(jA2), Boolean.valueOf((zC || zD) ? dVar.d(jA2) : false), Boolean.valueOf(zD), Boolean.valueOf(zC));
            }
        }
    }
}
