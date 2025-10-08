package ol2;

import android.content.IntentFilter;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;

/* loaded from: classes11.dex */
public final class o implements ac5.d {

    /* renamed from: a */
    public final ac5.a f320503a;

    /* renamed from: b */
    public boolean f320504b;

    /* renamed from: c */
    public boolean f320505c;

    /* renamed from: d */
    public ug.c f320506d;

    /* renamed from: e */
    public float f320507e;

    public o(ac5.a collectWhat) {
        kotlin.jvm.internal.o.g(collectWhat, "collectWhat");
        this.f320503a = collectWhat;
    }

    @Override // ac5.d
    public void a(Map map) {
        StringBuilder sb6 = new StringBuilder("stopAndReport, profiler");
        ug.c cVar = this.f320506d;
        sb6.append(cVar != null ? Integer.valueOf(cVar.f372745b) : null);
        m2.j("PowerConsumptionEasyCollector", sb6.toString(), null);
        if (this.f320504b && !this.f320505c) {
            this.f320504b = false;
            kotlinx.coroutines.l.d(y0.b(), p1.f293214a, null, new n(this, map, null), 2, null);
        }
    }

    public final float c() {
        try {
            if (a3.f181960a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")) != null) {
                return r0.getIntExtra(oa.b.LEVEL, -1) / r0.getIntExtra("scale", -1);
            }
        } catch (Exception e16) {
            m2.e("PowerConsumptionEasyCollector", "err:%s", e16.getMessage());
        }
        return 0.0f;
    }

    @Override // ac5.d
    public void cancel() {
        StringBuilder sb6 = new StringBuilder("cancel, profiler");
        ug.c cVar = this.f320506d;
        sb6.append(cVar != null ? Integer.valueOf(cVar.f372745b) : null);
        m2.j("PowerConsumptionEasyCollector", sb6.toString(), null);
        this.f320505c = true;
        this.f320504b = false;
        ug.c cVar2 = this.f320506d;
        if (cVar2 != null) {
            cVar2.c();
        }
    }

    @Override // ac5.d
    public void start() {
        StringBuilder sb6 = new StringBuilder("start, profiler");
        ug.c cVar = this.f320506d;
        sb6.append(cVar != null ? Integer.valueOf(cVar.f372745b) : null);
        m2.j("PowerConsumptionEasyCollector", sb6.toString(), null);
        if (this.f320504b) {
            return;
        }
        this.f320504b = true;
        ug.c cVar2 = new ug.c("Live");
        StringBuilder sb7 = new StringBuilder("new, profiler");
        ug.c cVar3 = this.f320506d;
        sb7.append(cVar3 != null ? Integer.valueOf(cVar3.f372745b) : null);
        m2.j("PowerConsumptionEasyCollector", sb7.toString(), null);
        cVar2.d();
        this.f320506d = cVar2;
        this.f320505c = false;
        this.f320507e = c();
    }
}
