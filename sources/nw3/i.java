package nw3;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.v1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class i implements xu0.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f314887a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f314888b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f314889c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f314890d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f314891e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f314892f;

    public i(String str, long j16, String str2, l lVar, boolean z16, String str3) {
        this.f314887a = str;
        this.f314888b = j16;
        this.f314889c = str2;
        this.f314890d = lVar;
        this.f314891e = z16;
        this.f314892f = str3;
    }

    @Override // xu0.d
    public final void a(boolean z16, Object[] objArr) {
        SnsMethodCalculate.markStartTimeMs("onImageDownload", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate$setImagePath$1");
        if (z16) {
            v1 v1VarRb = l4.Rb();
            String str = this.f314887a;
            long j16 = this.f314888b;
            String str2 = this.f314889c;
            v1VarRb.R0(str, j16, str2);
            SnsMethodCalculate.markStartTimeMs("access$setImagePath", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate");
            this.f314890d.c(str2, this.f314891e);
            SnsMethodCalculate.markEndTimeMs("access$setImagePath", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate");
        } else {
            m2.e("MicroMsg.SnsCoverFadeImageView", "downloadImage error:" + this.f314892f, null);
        }
        SnsMethodCalculate.markEndTimeMs("onImageDownload", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate$setImagePath$1");
    }
}
