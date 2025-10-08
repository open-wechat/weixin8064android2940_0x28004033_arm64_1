package pq3;

import android.content.Context;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class h3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l3 f329951d;

    /* renamed from: e */
    public final /* synthetic */ SnsInfo f329952e;

    /* renamed from: f */
    public final /* synthetic */ int f329953f;

    /* renamed from: g */
    public final /* synthetic */ Context f329954g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(l3 l3Var, SnsInfo snsInfo, int i16, Context context) {
        super(0);
        this.f329951d = l3Var;
        this.f329952e = snsInfo;
        this.f329953f = i16;
        this.f329954g = context;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper$doChangeStar$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper$doChangeStar$1");
        SnsMethodCalculate.markStartTimeMs("access$doChangeStarInternal", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper");
        this.f329951d.b(this.f329952e, this.f329953f, this.f329954g);
        SnsMethodCalculate.markEndTimeMs("access$doChangeStarInternal", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper$doChangeStar$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper$doChangeStar$1");
        return f0Var;
    }
}
