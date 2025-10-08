package y62;

import android.content.Context;

/* loaded from: classes3.dex */
public final class ku extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ tu f431137d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku(tu tuVar) {
        super(0);
        this.f431137d = tuVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        tu tuVar = this.f431137d;
        return new u92.b(context, tuVar.f431856t, tuVar.f431857u);
    }
}
