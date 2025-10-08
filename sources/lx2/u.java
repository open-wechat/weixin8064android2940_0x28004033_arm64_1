package lx2;

import android.content.Context;
import com.tencent.mm.ipcinvoker.wx_extension.i0;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.i8;
import rg0.j1;

@cv4.b(dependencies = {i0.class})
/* loaded from: classes6.dex */
public final class u extends bv4.w implements mx2.j {

    /* renamed from: d */
    public final String f301278d = "PluginHandOff";

    /* renamed from: e */
    public final z40.j f301279e = s.f301276a;

    /* renamed from: f */
    public final i8 f301280f = new t(this);

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j(this.f301278d, "onAccountInitialized", null);
        j1.b().a(this.f301280f);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j(this.f301278d, "onAccountRelease", null);
        j1.b().A(this.f301280f);
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j(this.f301278d, "execute", null);
    }
}
