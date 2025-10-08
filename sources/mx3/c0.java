package mx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class c0 implements t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f307517a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f307518b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f307519c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f307520d;

    public c0(e0 e0Var, String str, int i16, String str2) {
        this.f307517a = e0Var;
        this.f307518b = str;
        this.f307519c = i16;
        this.f307520d = str2;
    }

    public void a() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadFileHelper$5");
        String str = this.f307518b;
        m2.j("MicroMsg.AdLandingPageDownloadFileHelper", " download error for cdn file %s", str);
        this.f307517a.d();
        if (this.f307519c == 0) {
            qu3.t.b(1, 1, 1, str);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadFileHelper$5");
    }
}
