package ry3;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class q0 implements wx3.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f350769a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f350770b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v0 f350771c;

    public q0(v0 v0Var, String str, String str2) {
        this.f350771c = v0Var;
        this.f350769a = str;
        this.f350770b = str2;
    }

    @Override // wx3.u
    public void a(boolean z16, String str, Bitmap bitmap, String str2) {
        SnsMethodCalculate.markStartTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$1");
        if (str2 == null || !str2.equals(this.f350769a)) {
            SnsMethodCalculate.markEndTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$1");
            return;
        }
        v0 v0Var = this.f350771c;
        if (bitmap != null) {
            v0.l(v0Var).setImageBitmap(bitmap);
        } else {
            m2.j("MicroMsg.SphereImageView.SphereCardAdDetailItem", "show progressView", null);
            v0.m(v0Var).setVisibility(0);
            v0.m(v0Var).a();
            String str3 = this.f350770b;
            if (TextUtils.isEmpty(str3)) {
                m2.e("MicroMsg.SphereImageView.SphereCardAdDetailItem", "thumbUrl is empty", null);
            } else {
                m2.j("MicroMsg.SphereImageView.SphereCardAdDetailItem", "have no shot and thumb cache, start download thumb image", null);
                mx3.t0.c(str3, false, 133, 0, new p0(this));
            }
        }
        SnsMethodCalculate.markEndTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$1");
    }

    @Override // wx3.u
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$1");
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$1");
    }
}
