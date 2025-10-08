package com.tencent.mm.plugin.scanner.model;

import com.tencent.mm.autogen.events.CancelRecogImageFileEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.dq;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes13.dex */
public class v0 extends com.tencent.mm.sdk.event.n {

    /* renamed from: d, reason: collision with root package name */
    public final Map f149722d;

    /* renamed from: e, reason: collision with root package name */
    public final w80.q2 f149723e;

    public v0() {
        super(0);
        this.f149722d = new HashMap();
        this.f149723e = new u0(this);
    }

    public boolean b(IEvent iEvent) {
        if (iEvent == null) {
            return false;
        }
        if (iEvent instanceof RecogQBarOfImageFileEvent) {
            gc5.d0 d0Var = gc5.d0.G;
            synchronized (d0Var.E) {
                d0Var.f237299a = 0L;
                d0Var.f237300b = false;
                d0Var.f237301c = 0;
                d0Var.f237304f = null;
                d0Var.f237305g = "";
                d0Var.f237306h = "";
                d0Var.f237307i = "";
                d0Var.f237308j = 0;
                d0Var.f237309k = 0;
                d0Var.f237310l = "";
                d0Var.f237302d = 0L;
                d0Var.f237318t = false;
                d0Var.f237313o = 0;
                d0Var.f237319u = false;
                d0Var.f237311m = 0;
                d0Var.f237312n = 0;
                d0Var.f237320v = "";
                d0Var.f237321w = 0.0f;
                d0Var.f237322x = 0;
                d0Var.f237323y = 0;
                d0Var.f237324z = 0;
                d0Var.A = 0;
                d0Var.f237314p = 0;
                d0Var.f237315q = 0;
                d0Var.f237317s = 0L;
                d0Var.B = "";
                d0Var.C = "";
                d0Var.D = "";
            }
            d0Var.f237303e = 2;
            RecogQBarOfImageFileEvent recogQBarOfImageFileEvent = (RecogQBarOfImageFileEvent) iEvent;
            ((HashMap) this.f149722d).put(Long.valueOf(recogQBarOfImageFileEvent.f52008g.f212627a), recogQBarOfImageFileEvent.f52008g.f212628b);
            w80.r2 r2Var = new w80.r2();
            dq dqVar = recogQBarOfImageFileEvent.f52008g;
            r2Var.f389757a = dqVar.f212631e;
            r2Var.f389758b = dqVar.f212632f;
            r2Var.f389759c = dqVar.f212633g;
            r2Var.f389760d = dqVar.f212634h;
            r2Var.f389761e = dqVar.f212635i;
            int i16 = dqVar.f212636j;
            r2Var.f389762f = i16;
            r2Var.f389763g = (i16 == 1 || i16 == 2) ? false : true;
            gc5.r0.f237424h.a(com.tencent.mm.sdk.platformtools.a3.f181960a, dqVar.f212627a, dqVar.f212628b, dqVar.f212629c, this.f149723e, new int[]{0}, r2Var);
        } else if (iEvent instanceof CancelRecogImageFileEvent) {
            gc5.d0.G.a();
            CancelRecogImageFileEvent cancelRecogImageFileEvent = (CancelRecogImageFileEvent) iEvent;
            gc5.r0 r0Var = gc5.r0.f237424h;
            long j16 = cancelRecogImageFileEvent.f51373g.f213968a;
            synchronized (r0Var.f237429d) {
                if (((HashMap) r0Var.f237426a).containsKey(Long.valueOf(j16))) {
                    String str = (String) ((HashMap) r0Var.f237426a).get(Long.valueOf(j16));
                    if (((HashMap) r0Var.f237428c).containsKey(str)) {
                        ((List) ((HashMap) r0Var.f237428c).get(str)).remove(Long.valueOf(j16));
                        if (((List) ((HashMap) r0Var.f237428c).get(str)).isEmpty()) {
                            ((HashMap) r0Var.f237428c).remove(str);
                        }
                    }
                    ((HashMap) r0Var.f237426a).remove(Long.valueOf(j16));
                    ((HashMap) r0Var.f237427b).remove(Long.valueOf(j16));
                }
            }
            ((HashMap) this.f149722d).remove(Long.valueOf(cancelRecogImageFileEvent.f51373g.f213968a));
        }
        return false;
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        if (iEvent instanceof RecogQBarOfImageFileEvent) {
            b(iEvent);
            return false;
        }
        if (iEvent instanceof CancelRecogImageFileEvent) {
            b(iEvent);
        }
        return false;
    }
}
