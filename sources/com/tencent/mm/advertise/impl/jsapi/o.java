package com.tencent.mm.advertise.impl.jsapi;

import android.net.Uri;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import java.util.List;
import l23.a0;
import l23.b0;
import wk5.i0;

/* loaded from: classes.dex */
public final class o extends b0 {

    /* renamed from: e */
    public final oh5.g f50529e = oh5.h.a(m.f50526d);

    @Override // l23.c0
    public String f() {
        return "getAdIdInfo";
    }

    @Override // l23.b0
    public void s(a0 data) {
        kotlin.jvm.internal.o.g(data, "data");
        try {
            String strOptString = data.optString("url");
            String host = Uri.parse(strOptString).getHost();
            boolean z16 = false;
            if (x8.K0(host)) {
                String strO = new r6(vj0.b.h(), "websearch/template").o();
                kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
                if (strOptString != null && i0.w(strOptString, "file://".concat(strO), false)) {
                    m2.j("MicroMsg.MBJsApiGetAdIdInfo", "getAdIdInfo, isWebSearchUrl=true", null);
                    z16 = true;
                }
            } else if (((List) ((oh5.n) this.f50529e).getValue()).contains(host)) {
                z16 = true;
            }
            if (z16) {
                ah0.v.J(null, new n(data, this));
                return;
            }
            m2.s("MicroMsg.MBJsApiGetAdIdInfo", "getAdIdInfo but not valid host " + host, null);
            r().invoke(h(1, "invalid host"));
        } catch (Exception e16) {
            m2.s("MicroMsg.MBJsApiGetAdIdInfo", "getAdIdInfo ex " + e16.getMessage(), null);
            r().invoke(h(2, "url parse error"));
        }
    }
}
