package bv3;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.storage.w6;
import wq4.q84;

/* loaded from: classes4.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q84 f18260d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f18261e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f18262f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ mx3.e0 f18263g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ pw3.q0 f18264h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f18265i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f18266m;

    public f(q84 q84Var, String str, String str2, mx3.e0 e0Var, pw3.q0 q0Var, String str3, String str4) {
        this.f18260d = q84Var;
        this.f18261e = str;
        this.f18262f = str2;
        this.f18263g = e0Var;
        this.f18264h = q0Var;
        this.f18265i = str3;
        this.f18266m = str4;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$4");
        l4.Zb().c(new k(this.f18260d.f408099d, this.f18261e, this.f18262f, this.f18263g));
        com.tencent.mm.plugin.sns.model.m0 m0VarZb = l4.Zb();
        q84 q84Var = this.f18260d;
        pw3.q0 q0Var = this.f18264h;
        w6 w6VarD = w6.d();
        w6VarD.f183871b = (int) (System.currentTimeMillis() / 1000);
        m0VarZb.g(q84Var, 8, q0Var, w6VarD, this.f18265i, this.f18266m);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$4");
    }
}
