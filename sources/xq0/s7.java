package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class s7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f426710d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426711e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f426712f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f426713g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s7(ShootComposingPluginLayout shootComposingPluginLayout, boolean z16, kotlin.jvm.internal.c0 c0Var, Continuation continuation) {
        super(2, continuation);
        this.f426711e = shootComposingPluginLayout;
        this.f426712f = z16;
        this.f426713g = c0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s7(this.f426711e, this.f426712f, this.f426713g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01dc  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 575
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xq0.s7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
