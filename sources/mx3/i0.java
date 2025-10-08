package mx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes4.dex */
public class i0 implements r1 {

    /* renamed from: a */
    public final /* synthetic */ long f307570a;

    /* renamed from: b */
    public final /* synthetic */ String f307571b;

    /* renamed from: c */
    public final /* synthetic */ int f307572c;

    /* renamed from: d */
    public final /* synthetic */ o0 f307573d;

    public i0(o0 o0Var, long j16, String str, int i16) {
        this.f307573d = o0Var;
        this.f307570a = j16;
        this.f307571b = str;
        this.f307572c = i16;
    }

    @Override // mx3.r1
    public int a(boolean z16, String str, Map map) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader$1");
        m2.j("AdLandingPageResPreloader", "callback() called with: isSucc = [" + z16 + "], pageId = [" + this.f307570a + "]", null);
        if (z16 && !x8.K0(str)) {
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
            this.f307573d.e(str, this.f307571b, this.f307572c);
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader$1");
        return 0;
    }
}
