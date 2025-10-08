package u75;

import android.content.Context;

/* loaded from: classes3.dex */
public final class o5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f371089d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5(boolean z16) {
        super(1);
        this.f371089d = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.l callback = (di5.l) obj;
        kotlin.jvm.internal.o.g(callback, "callback");
        t2 t2Var = t2.f371180d;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        t2Var.v(context, this.f371089d);
        callback.invoke(Boolean.TRUE);
        return oh5.f0.f319900a;
    }
}
