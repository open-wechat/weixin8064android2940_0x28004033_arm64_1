package xy;

import android.os.Bundle;
import ds2.x;

/* loaded from: classes7.dex */
public final class p implements x {

    /* renamed from: a */
    public final /* synthetic */ q f428297a;

    public p(q qVar) {
        this.f428297a = qVar;
    }

    @Override // ds2.x
    public final void a(boolean z16, String str, Bundle extInfo) {
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        q qVar = this.f428297a;
        if (!z16) {
            qVar.a();
        } else {
            qVar.f428300f = extInfo.getBoolean("is_group_to_do");
            kotlinx.coroutines.l.d(qVar.f428243c, null, null, new m(qVar, null), 3, null);
        }
    }
}
