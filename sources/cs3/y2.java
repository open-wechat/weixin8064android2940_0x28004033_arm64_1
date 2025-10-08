package cs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes4.dex */
public final class y2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.ui.span.o f205867d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bs3.b f205868e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f205869f;

    public y2(com.tencent.mm.pluginsdk.ui.span.o oVar, bs3.b bVar, List list) {
        this.f205867d = oVar;
        this.f205868e = bVar;
        this.f205869f = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ShowPhoneNumberMenu$doAction$3$1");
        ((ww.z0) this.f205867d).aa(this.f205868e.a(), this.f205869f, x2.f205865d);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ShowPhoneNumberMenu$doAction$3$1");
    }
}
