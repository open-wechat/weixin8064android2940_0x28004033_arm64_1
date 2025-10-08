package x85;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.voipmp.platform.f0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.t1;
import s95.o;

/* loaded from: classes13.dex */
public final class g implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f421544a;

    public g(h hVar) {
        this.f421544a = hVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        this.f421544a.f421547c.b(false, false, false);
        bv4.m mVarC = n0.c(o.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        o.Rc((o) mVarC, context, false, 2, null);
        f0.f167272b.d(true, true, f.f421543a);
    }
}
