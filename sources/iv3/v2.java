package iv3;

import android.content.res.Resources;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class v2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f273052d;

    /* renamed from: e, reason: collision with root package name */
    public Object f273053e;

    /* renamed from: f, reason: collision with root package name */
    public Object f273054f;

    /* renamed from: g, reason: collision with root package name */
    public Object f273055g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f273056h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d4 f273057i;

    /* renamed from: m, reason: collision with root package name */
    public int f273058m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(d4 d4Var, Continuation continuation) {
        super(continuation);
        this.f273057i = d4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$changeCommentsAndLikesToGold$1");
        this.f273056h = obj;
        this.f273058m |= Integer.MIN_VALUE;
        Object objX = d4.x(this.f273057i, null, null, null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$changeCommentsAndLikesToGold$1");
        return objX;
    }
}
