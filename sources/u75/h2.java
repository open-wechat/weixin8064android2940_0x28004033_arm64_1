package u75;

import com.tencent.mm.voipmp.LifeCycledFrameLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class h2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f370986d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LifeCycledFrameLayout f370987e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f370988f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(LifeCycledFrameLayout lifeCycledFrameLayout, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f370987e = lifeCycledFrameLayout;
        this.f370988f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h2(this.f370987e, this.f370988f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f1  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u75.h2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
