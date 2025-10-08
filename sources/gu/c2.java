package gu;

import android.content.Context;
import android.content.Intent;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class c2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f255883d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f255884e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Intent f255885f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g2 f255886g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f255887h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(long j16, Intent intent, g2 g2Var, Context context, Continuation continuation) {
        super(2, continuation);
        this.f255884e = j16;
        this.f255885f = intent;
        this.f255886g = g2Var;
        this.f255887h = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c2(this.f255884e, this.f255885f, this.f255886g, this.f255887h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x06b7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x06a8  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r42) {
        /*
            Method dump skipped, instructions count: 1738
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gu.c2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
