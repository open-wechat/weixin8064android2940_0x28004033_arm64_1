package ry3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class r0 implements wx3.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f350773a;

    public r0(v0 v0Var) {
        this.f350773a = v0Var;
    }

    @Override // wx3.u
    public void a(boolean z16, String str, Bitmap bitmap, String str2) {
        SnsMethodCalculate.markStartTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$2");
        m2.j("MicroMsg.SphereImageView.SphereCardAdDetailItem", "ImageLoader onFinish, isSucc=" + z16 + ", errInfo=" + str, null);
        this.f350773a.f350808x.j(bitmap, str2);
        SnsMethodCalculate.markEndTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$2");
    }

    @Override // wx3.u
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$2");
        m2.j("MicroMsg.SphereImageView.SphereCardAdDetailItem", "ImageLoader onStart", null);
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$2");
    }
}
