package lv;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.mm.biz.r0;
import cv.a3;
import cv.w0;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import yt.p2;

/* loaded from: classes8.dex */
public final class e extends b0 {
    @Override // l23.c0
    public String f() {
        return "setAdCardRequestInfo";
    }

    @Override // l23.b0
    public void s(a0 data) {
        r0 r0VarB;
        o.g(data, "data");
        long jOptLong = data.optLong("msgId");
        String strOptString = data.optString("adCardInfo");
        ((av.b) ((p2) n0.c(p2.class))).getClass();
        boolean zD = false;
        if (w0.f206343a.j() && (r0VarB = a3.f206169a.b()) != null) {
            zD = r0VarB.d(jOptLong, strOptString);
        }
        m2.j("MBJsApiSetAdCardRequestInfo", "setAdCardRequestInfo ret:" + zD, null);
        if (zD) {
            r().invoke(k());
        } else {
            r().invoke(h(1, "fail"));
        }
    }
}
