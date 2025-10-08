package r82;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f343281d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar) {
        super(0);
        this.f343281d = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new b92.k1(context, new o(this.f343281d), true);
    }
}
