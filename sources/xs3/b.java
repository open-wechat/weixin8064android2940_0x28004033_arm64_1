package xs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public int f427495a;

    /* renamed from: b, reason: collision with root package name */
    public int f427496b;

    /* renamed from: c, reason: collision with root package name */
    public int f427497c;

    public final void a(int i16) {
        SnsMethodCalculate.markStartTimeMs("setCompType", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper$TypeTriple");
        this.f427496b = i16;
        SnsMethodCalculate.markEndTimeMs("setCompType", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper$TypeTriple");
    }

    public final void b(int i16) {
        SnsMethodCalculate.markStartTimeMs("setNodeType", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper$TypeTriple");
        this.f427495a = i16;
        SnsMethodCalculate.markEndTimeMs("setNodeType", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper$TypeTriple");
    }

    public final void c(int i16) {
        SnsMethodCalculate.markStartTimeMs("setSubCompType", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper$TypeTriple");
        this.f427497c = i16;
        SnsMethodCalculate.markEndTimeMs("setSubCompType", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper$TypeTriple");
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper$TypeTriple");
        boolean z16 = false;
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (bVar.f427495a == this.f427495a && bVar.f427496b == this.f427496b && bVar.f427497c == this.f427497c) {
                z16 = true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper$TypeTriple");
        return z16;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper$TypeTriple");
        int i16 = this.f427495a + this.f427496b + this.f427497c;
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper$TypeTriple");
        return i16;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper$TypeTriple");
        String str = "[nodeType=" + this.f427495a + ",compType=" + this.f427496b + ",subCompType=" + this.f427497c + ']';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper$TypeTriple");
        return str;
    }
}
