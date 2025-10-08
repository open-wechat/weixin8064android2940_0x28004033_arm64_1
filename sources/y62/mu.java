package y62;

import android.content.Context;

/* loaded from: classes3.dex */
public final class mu extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ tu f431290d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mu(tu tuVar) {
        super(0);
        this.f431290d = tuVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        tu tuVar = this.f431290d;
        return new ra2.b(context, tuVar.f431856t, tuVar.f431857u);
    }
}
