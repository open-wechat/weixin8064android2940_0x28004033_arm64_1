package tq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes4.dex */
public final class c extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f366562d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(long j16) {
        super(1);
        this.f366562d = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$deleteRecord$delRet$1");
        b it = (b) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$deleteRecord$delRet$1");
        o.g(it, "it");
        Boolean boolValueOf = Boolean.valueOf(this.f366562d == it.d());
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$deleteRecord$delRet$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$deleteRecord$delRet$1");
        return boolValueOf;
    }
}
