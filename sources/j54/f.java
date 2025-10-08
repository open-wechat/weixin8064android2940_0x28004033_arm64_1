package j54;

import com.tencent.mm.sdk.platformtools.m2;
import ht4.o0;
import ht4.u0;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class f implements o0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h54.b f277352d;

    public f(h54.b bVar) {
        this.f277352d = bVar;
    }

    @Override // ht4.o0
    public final void onNotifyChange(String str, u0 u0Var) {
        int i16 = uk.b.f373543a;
        m2.j("cclover_test", "event = " + str + ", eventData = " + u0Var, null);
        h54.b bVar = this.f277352d;
        o.d(str);
        h54.b.e0(bVar, str, u0Var.f264843b, null, 4, null);
    }
}
