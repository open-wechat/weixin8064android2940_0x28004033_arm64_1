package ix3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import di5.l;
import kotlin.jvm.internal.q;
import nz3.p;

/* loaded from: classes4.dex */
public final class a extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f274978d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(p pVar) {
        super(1);
        this.f274978d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.router.SnsRouter$jumpToFoldPage$list$1$1");
        Long l16 = (Long) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.router.SnsRouter$jumpToFoldPage$list$1$1");
        Boolean boolValueOf = Boolean.valueOf(l16 != null && l16.longValue() == this.f274978d.G0());
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.router.SnsRouter$jumpToFoldPage$list$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.router.SnsRouter$jumpToFoldPage$list$1$1");
        return boolValueOf;
    }
}
