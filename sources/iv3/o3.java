package iv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class o3 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f272926d;

    /* renamed from: e, reason: collision with root package name */
    public Object f272927e;

    /* renamed from: f, reason: collision with root package name */
    public Object f272928f;

    /* renamed from: g, reason: collision with root package name */
    public Object f272929g;

    /* renamed from: h, reason: collision with root package name */
    public long f272930h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f272931i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ d4 f272932m;

    /* renamed from: n, reason: collision with root package name */
    public int f272933n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(d4 d4Var, Continuation continuation) {
        super(continuation);
        this.f272932m = d4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$1");
        this.f272931i = obj;
        this.f272933n |= Integer.MIN_VALUE;
        Object objY = d4.y(this.f272932m, null, null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$1");
        return objY;
    }
}
