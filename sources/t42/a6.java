package t42;

import android.view.View;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class a6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b52.h f360760d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e6 f360761e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f360762f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y42.l0 f360763g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a7 f360764h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(b52.h hVar, e6 e6Var, View view, y42.l0 l0Var, a7 a7Var, Continuation continuation) {
        super(2, continuation);
        this.f360760d = hVar;
        this.f360761e = e6Var;
        this.f360762f = view;
        this.f360763g = l0Var;
        this.f360764h = a7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a6(this.f360760d, this.f360761e, this.f360762f, this.f360763g, this.f360764h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a6 a6Var = (a6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        a6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c3  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t42.a6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
