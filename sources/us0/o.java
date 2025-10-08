package us0;

import com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoPlayUIC;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class o extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f375322d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f375323e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MaasFakeVideoPlayUIC f375324f;

    /* renamed from: g, reason: collision with root package name */
    public int f375325g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(MaasFakeVideoPlayUIC maasFakeVideoPlayUIC, Continuation continuation) {
        super(continuation);
        this.f375324f = maasFakeVideoPlayUIC;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f375323e = obj;
        this.f375325g |= Integer.MIN_VALUE;
        return this.f375324f.F3(this);
    }
}
