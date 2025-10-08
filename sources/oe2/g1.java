package oe2;

import android.graphics.Bitmap;

/* loaded from: classes4.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f318944d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zk5.w f318945e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f318946f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(kotlinx.coroutines.x0 x0Var, zk5.w wVar, Bitmap bitmap) {
        super(1);
        this.f318944d = x0Var;
        this.f318945e = wVar;
        this.f318946f = bitmap;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        kotlinx.coroutines.x0 x0Var = this.f318944d;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.internal.b0.f293133a, null, new f1(this.f318945e, (Bitmap) obj, this.f318946f, null), 2, null);
        return oh5.f0.f319900a;
    }
}
