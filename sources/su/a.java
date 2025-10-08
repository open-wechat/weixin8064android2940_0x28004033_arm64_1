package su;

import av.b;
import bv4.n0;
import com.tencent.mm.autogen.events.BizRecommandDeleteCardEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wechat.mm.biz.r0;
import cv.a3;
import cv.w0;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import l23.z;
import ou.c0;
import yt.p2;

/* loaded from: classes8.dex */
public final class a extends b0 {
    @Override // l23.c0
    public String f() {
        return "deleteCard";
    }

    @Override // l23.b0
    public void s(a0 data) {
        r0 r0VarB;
        o.g(data, "data");
        m2.j("MBJsApiDeleteCard", "data: " + data, null);
        boolean zA = false;
        int iOptInt = data.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        if (iOptInt != 0) {
            if (iOptInt != 1) {
                return;
            }
            String strOptString = data.optString("cardId");
            BizRecommandDeleteCardEvent bizRecommandDeleteCardEvent = new BizRecommandDeleteCardEvent();
            bizRecommandDeleteCardEvent.f51356g.f212268a = strOptString;
            bizRecommandDeleteCardEvent.e();
            r().invoke(k());
            return;
        }
        long jOptLong = data.optLong("msgId");
        c0 c0Var = (c0) this.f295323a;
        String strL = c0Var != null ? c0Var.L() : null;
        int i16 = o.b(strL, "MagicBrandService") ? 1 : o.b(strL, "MagicAdBrandService") ? 2 : 0;
        ((b) ((p2) n0.c(p2.class))).getClass();
        if (w0.f206343a.j() && (r0VarB = a3.f206169a.b()) != null) {
            zA = r0VarB.a(jOptLong, i16);
        }
        m2.j("MBJsApiDeleteCard", "deleteCard msgId:" + jOptLong + " ret:" + zA, null);
        if (zA) {
            r().invoke(k());
        } else {
            r().invoke(i(new z(1, "fail")));
        }
    }
}
