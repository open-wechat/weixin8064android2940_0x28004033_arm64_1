package u75;

import com.tencent.mm.voipmp.LifeCycledFrameLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class s2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f371165d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LifeCycledFrameLayout f371166e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(LifeCycledFrameLayout lifeCycledFrameLayout, Continuation continuation) {
        super(2, continuation);
        this.f371166e = lifeCycledFrameLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s2(this.f371166e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00e3  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u75.s2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
