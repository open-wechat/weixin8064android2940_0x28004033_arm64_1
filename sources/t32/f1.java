package t32;

import android.graphics.Bitmap;

/* loaded from: classes4.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zk5.w f360431d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f360432e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(zk5.w wVar, Bitmap bitmap) {
        super(0);
        this.f360431d = wVar;
        this.f360432e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        kotlinx.coroutines.l.f(null, new e1(this.f360431d, this.f360432e, null), 1, null);
        return oh5.f0.f319900a;
    }
}
