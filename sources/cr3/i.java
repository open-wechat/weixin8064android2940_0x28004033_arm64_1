package cr3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import rd5.t0;

/* loaded from: classes4.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f205591d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f205592e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f205593f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f205594g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f205595h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f205596i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ View f205597m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f205598n;

    public i(SnsInfo snsInfo, Context context, k kVar, String str, View view, int i16, View view2, int i17) {
        this.f205591d = snsInfo;
        this.f205592e = context;
        this.f205593f = kVar;
        this.f205594g = str;
        this.f205595h = view;
        this.f205596i = i16;
        this.f205597m = view2;
        this.f205598n = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$refreshUI$1");
        if (k.f205599h.a(this.f205591d, this.f205592e)) {
            ((t0) t0.f344539d).B(new g(this.f205593f, this.f205594g, this.f205595h));
        } else {
            ((t0) t0.f344539d).B(new h(this.f205593f, this.f205592e, this.f205594g, this.f205596i, this.f205595h, this.f205597m, this.f205598n, this.f205591d));
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$refreshUI$1");
    }
}
