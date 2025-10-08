package px;

import android.content.Context;
import bv4.m;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.m2;
import j11.w0;
import kotlin.jvm.internal.o;
import oh5.f0;
import ox.h2;

/* loaded from: classes8.dex */
public final class e implements d {

    /* renamed from: a */
    public final w0 f331614a;

    /* renamed from: b */
    public final Context f331615b;

    public e(w0 appOpenBundle, Context context) {
        o.g(appOpenBundle, "appOpenBundle");
        o.g(context, "context");
        this.f331614a = appOpenBundle;
        this.f331615b = context;
    }

    @Override // px.d
    public Object a(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        w0 w0Var = this.f331614a;
        if (zBooleanValue) {
            m2.j("RealStartAppBrandTask", "force pull , set appOpenBundle version is INT_MAX", null);
            w0Var.f275956d = Integer.MAX_VALUE;
            w0Var.M = true;
            m mVarC = n0.c(h2.class);
            o.f(mVarC, "getService(...)");
            h2.a8((h2) mVarC, "EcsNeedSyncWeAppContact", 1, null, 4, null);
        }
        ((oc) ((b5) n0.c(b5.class))).Ia(this.f331615b, w0Var);
        return f0.f319900a;
    }
}
