package fr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import rd5.t0;

/* loaded from: classes4.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f232972a;

    /* renamed from: b, reason: collision with root package name */
    public final int f232973b;

    /* renamed from: c, reason: collision with root package name */
    public final b f232974c;

    public d(String str, int i16, b bVar) {
        this.f232972a = str;
        this.f232973b = i16;
        this.f232974c = bVar;
    }

    public void b(int i16, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest$RequestCallback");
        b bVar = this.f232974c;
        if (bVar != null) {
            try {
                ((t0) t0.f344539d).B(new c(this, i16, bVar, obj));
            } catch (Throwable unused) {
            }
        }
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest$RequestCallback");
    }
}
