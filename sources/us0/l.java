package us0;

import com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoPlayUIC;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class l extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f375315d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f375316e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MaasFakeVideoPlayUIC f375317f;

    /* renamed from: g, reason: collision with root package name */
    public int f375318g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(MaasFakeVideoPlayUIC maasFakeVideoPlayUIC, Continuation continuation) {
        super(continuation);
        this.f375317f = maasFakeVideoPlayUIC;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f375316e = obj;
        this.f375318g |= Integer.MIN_VALUE;
        return MaasFakeVideoPlayUIC.B3(this.f375317f, this);
    }
}
