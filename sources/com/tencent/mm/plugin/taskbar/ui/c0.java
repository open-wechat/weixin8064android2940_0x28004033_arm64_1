package com.tencent.mm.plugin.taskbar.ui;

import android.content.SharedPreferences;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class c0 extends de5.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f162674e;

    public c0(z zVar) {
        this.f162674e = zVar;
    }

    @Override // de5.g
    public String getKey() {
        return "MicroMsg.TaskBarAnimController#stopMonitorRunnable";
    }

    @Override // java.lang.Runnable
    public void run() {
        b44.a aVar;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutInt;
        SharedPreferences.Editor editorEdit2;
        SharedPreferences.Editor editorPutInt2;
        b44.d dVar = b44.d.INSTANCE;
        if (dVar.f11951h) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "doStop performanceMonitor", null);
            dVar.f11948e = 0L;
            dVar.f11949f = 0;
            dVar.f11951h = false;
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Metronome", "[stop] stack:%s", new c4());
            dVar.h().removeFrameCallback(dVar);
            b44.f fVar = b44.f.INSTANCE;
            synchronized (fVar.f11959g) {
                if (fVar.f11957e) {
                    de5.c cVar = fVar.f11958f;
                    if (cVar != null) {
                        cVar.cancel(false);
                    }
                    fVar.f11957e = false;
                }
            }
            b44.b bVar = (b44.b) fVar.f11956d.get(1);
            if (bVar instanceof b44.a) {
                b44.a aVar2 = (b44.a) bVar;
                List list = aVar2.f11940a;
                if (list != null) {
                    ArrayList arrayList = (ArrayList) list;
                    if (arrayList.size() <= 10000 && arrayList.size() != 0) {
                        Iterator it = arrayList.iterator();
                        double d16 = 0.0d;
                        while (it.hasNext()) {
                            double dDoubleValue = ((Double) it.next()).doubleValue();
                            d16 += dDoubleValue;
                            aVar2.f11942c = Math.min(aVar2.f11942c, dDoubleValue);
                            aVar2.f11943d = Math.max(aVar2.f11943d, dDoubleValue);
                        }
                        aVar2.f11941b = d16 / arrayList.size();
                    }
                }
                aVar = (b44.a) bVar;
            } else {
                aVar = null;
            }
            if (aVar != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "doStop performanceMonitor dump fps, max: %f, min: %f, average: %f", Double.valueOf(aVar.f11943d), Double.valueOf(aVar.f11942c), Double.valueOf(aVar.f11941b));
                a44.c cVar2 = a44.c.f977a;
                double d17 = aVar.f11941b;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DynamicBackgroundConfig", "adjustDynamicBackgroundDrawFps currentDrawFps: %d, appFps: %f", Integer.valueOf(a44.c.f978b), Double.valueOf(d17));
                if (d17 >= 45.0d) {
                    x34.j0.c(true);
                    if (d17 >= 55.0d) {
                        a44.c.f978b = 20;
                    } else if (d17 >= 50.0d) {
                        a44.c.f978b = 15;
                    } else if (d17 >= 45.0d) {
                        a44.c.f978b = 5;
                    }
                } else if (a44.c.f978b == 2) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DynamicBackgroundConfig", "adjustDynamicBackgroundDrawFps disable DynamicBackground", null);
                    x34.j0.c(false);
                } else {
                    a44.c.f978b = 2;
                    x34.j0.c(true);
                }
                int i16 = (int) d17;
                a44.c.f980d = i16;
                SharedPreferences sharedPreferencesD = a3.d();
                if (sharedPreferencesD != null && (editorEdit2 = sharedPreferencesD.edit()) != null && (editorPutInt2 = editorEdit2.putInt("current_draw_fps", a44.c.f978b)) != null) {
                    editorPutInt2.apply();
                }
                if (sharedPreferencesD != null && (editorEdit = sharedPreferencesD.edit()) != null && (editorPutInt = editorEdit.putInt("current_app_fps", i16)) != null) {
                    editorPutInt.apply();
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DynamicBackgroundConfig", "adjustDynamicBackgroundDrawFps appFps: %f, FRAME_PER_SECOND: %d", Double.valueOf(d17), Integer.valueOf(a44.c.f978b));
                cVar2.a();
            }
            b44.f fVar2 = b44.f.INSTANCE;
            fVar2.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PerformanceMonitor", "PerformanceMonitor release", null);
            HashMap map = fVar2.f11956d;
            if (map != null) {
                map.clear();
            }
            x3.h(new b0(this));
        }
    }
}
