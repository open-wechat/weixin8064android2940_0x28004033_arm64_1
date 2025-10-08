package iv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f272874a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f272875b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f272876c;

    public m(boolean z16, boolean z17, boolean z18) {
        this.f272874a = z16;
        this.f272875b = z17;
        this.f272876c = z18;
    }

    public final boolean a() {
        SnsMethodCalculate.markStartTimeMs("isContinuousClickAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$LikeState");
        SnsMethodCalculate.markEndTimeMs("isContinuousClickAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$LikeState");
        return this.f272876c;
    }

    public final boolean b() {
        SnsMethodCalculate.markStartTimeMs("isLikeClickAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$LikeState");
        SnsMethodCalculate.markEndTimeMs("isLikeClickAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$LikeState");
        return this.f272875b;
    }
}
