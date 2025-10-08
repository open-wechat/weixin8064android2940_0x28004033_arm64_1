package v62;

import ah0.b0;
import com.tencent.mm.sdk.platformtools.m2;
import r62.q;
import wq4.g21;
import wq4.ih1;
import zd2.o0;
import zd2.v0;

/* loaded from: classes3.dex */
public final class e extends q {

    /* renamed from: a, reason: collision with root package name */
    public final tb2.e f379302a;

    /* renamed from: b, reason: collision with root package name */
    public final String f379303b;

    public e(tb2.e liveContext) {
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f379302a = liveContext;
        this.f379303b = "LiveMsgRealTimeCheerInfoInterceptor";
    }

    @Override // r62.q
    public boolean b(r62.b respWrapper) {
        Object objG;
        kotlin.jvm.internal.o.g(respWrapper, "respWrapper");
        g21 g21Var = respWrapper.f342815a;
        if (g21Var != null) {
            StringBuilder sb6 = new StringBuilder("receive: ");
            ih1 ih1Var = (ih1) g21Var.getCustom(32);
            if (ih1Var == null || (objG = b0.g(ih1Var)) == null) {
                objG = "null";
            }
            sb6.append(objG);
            m2.j(this.f379303b, sb6.toString(), null);
            v0 v0Var = (v0) this.f379302a.a(v0.class);
            ih1 ih1Var2 = (ih1) g21Var.getCustom(32);
            boolean z16 = false;
            String str = v0Var.f444143f;
            if (ih1Var2 == null) {
                m2.j(str, "[canUpdateCheerInfo] newCheerInfo = null , not need update", null);
            } else if (ih1Var2.getBoolean(6)) {
                o0 o0Var = new o0(ih1Var2.getString(4), ih1Var2.getInteger(5));
                m2.j(str, "[canUpdateCheerInfo]  is_modified = " + ih1Var2.getBoolean(6) + ",localCheerInfoVersion = " + v0Var.f444229u3 + ", newVersionInfo = " + o0Var, null);
                o0 o0Var2 = v0Var.f444229u3;
                if (o0Var2 == null || o0Var2.a(o0Var)) {
                    v0Var.f444229u3 = o0Var;
                    z16 = true;
                }
                m2.j(str, "[canUpdateCheerInfo] result = " + z16, null);
            } else {
                m2.j(str, "[canUpdateCheerInfo] is_modified = false,  not need update", null);
            }
            if (z16) {
                v0Var.O6(ih1Var2);
            }
        }
        return true;
    }
}
