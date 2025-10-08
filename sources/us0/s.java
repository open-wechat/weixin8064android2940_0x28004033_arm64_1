package us0;

import com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoPlayUIC;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class s extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f375329d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f375330e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MaasFakeVideoPlayUIC f375331f;

    /* renamed from: g, reason: collision with root package name */
    public int f375332g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(MaasFakeVideoPlayUIC maasFakeVideoPlayUIC, Continuation continuation) {
        super(continuation);
        this.f375331f = maasFakeVideoPlayUIC;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f375330e = obj;
        this.f375332g |= Integer.MIN_VALUE;
        return this.f375331f.G3(this);
    }
}
