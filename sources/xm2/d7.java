package xm2;

import com.tencent.mm.plugin.finder.video.FinderVLogCompositionPlayView;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class d7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l65.w f424865d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderVLogCompositionPlayView f424866e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f424867f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(l65.w wVar, FinderVLogCompositionPlayView finderVLogCompositionPlayView, kotlin.jvm.internal.h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f424865d = wVar;
        this.f424866e = finderVLogCompositionPlayView;
        this.f424867f = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d7(this.f424865d, this.f424866e, this.f424867f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Throwable {
        d7 d7Var = (d7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        d7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x012d  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xm2.d7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
