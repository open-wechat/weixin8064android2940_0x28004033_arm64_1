package lv;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.mm.biz.r0;
import cv.a3;
import cv.w0;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import l23.z;
import yt.p2;

/* loaded from: classes8.dex */
public final class f extends b0 {
    @Override // l23.c0
    public String f() {
        return "setAdRequestInfo";
    }

    @Override // l23.b0
    public void s(a0 data) {
        r0 r0VarB;
        o.g(data, "data");
        String adFetchControl = data.optString("adFetchControl");
        String adFetchInfo = data.optString("adFetchInfo");
        ((av.b) ((p2) n0.c(p2.class))).getClass();
        o.g(adFetchControl, "adFetchControl");
        o.g(adFetchInfo, "adFetchInfo");
        boolean zE = false;
        if (w0.f206343a.j() && (r0VarB = a3.f206169a.b()) != null) {
            zE = r0VarB.e(adFetchControl, adFetchInfo);
        }
        m2.j("MBJsApiSetAdRequestInfo", "setAdRequestInfo ret:" + zE, null);
        if (zE) {
            r().invoke(k());
        } else {
            r().invoke(i(new z(1, "fail")));
        }
    }
}
