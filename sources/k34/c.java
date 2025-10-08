package k34;

import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.o;
import l23.a0;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class c extends f {
    /* JADX WARN: Removed duplicated region for block: B:22:0x002b  */
    @Override // l23.b0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s(l23.a0 r4) {
        /*
            r3 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.o.g(r4, r0)
            java.lang.String r0 = "frameSetId"
            java.lang.String r1 = ""
            java.lang.String r0 = r4.optString(r0, r1)
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            r2 = 0
            if (r1 == 0) goto L15
            goto L2b
        L15:
            java.lang.Class<ok0.r> r1 = ok0.r.class
            bv4.m r1 = bv4.n0.c(r1)
            ok0.r r1 = (ok0.r) r1
            kotlin.jvm.internal.o.d(r0)
            nk0.z r1 = (nk0.z) r1
            nk0.x r0 = r1.da(r0)
            if (r0 == 0) goto L2b
            com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer r0 = r0.f312505l
            goto L2c
        L2b:
            r0 = r2
        L2c:
            if (r0 != 0) goto L3c
            java.lang.String r4 = "MicroMsg.MBBaseOperateCoverViewJsApi"
            java.lang.String r0 = "invoke JsApi failed, rootView is null"
            com.tencent.mm.sdk.platformtools.m2.s(r4, r0, r2)
            java.lang.String r4 = "rootView is null"
            r3.u(r4)
            return
        L3c:
            k34.b r1 = new k34.b
            r1.<init>(r0, r3, r4)
            ah0.v.V(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k34.c.s(l23.a0):void");
    }

    public final void u(String errMsg) {
        o.g(errMsg, "errMsg");
        new a0();
        if (x8.K0(errMsg)) {
            r().invoke(k());
        } else {
            r().invoke(h(1, errMsg));
        }
    }

    public void v(JSONObject data, MagicSclViewContainer rootView, int i16) {
        o.g(data, "data");
        o.g(rootView, "rootView");
        throw new IllegalStateException("invokeImpl must be impl." + this);
    }
}
