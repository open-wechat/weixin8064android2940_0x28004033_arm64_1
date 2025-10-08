package uw2;

import bv4.n0;
import bv4.w;
import com.tencent.mm.plugin.gamesharecard.GameShareCardInfo;
import com.tencent.mm.plugin.gamesharecard.LiteAppBizDataInfo;
import com.tencent.mm.pluginsdk.model.app.m;
import com.tencent.mm.pluginsdk.model.app.t0;
import com.tencent.mm.pluginsdk.ui.tools.g0;
import com.tencent.mm.pluginsdk.ui.tools.h0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ds.i0;
import java.util.HashSet;
import kotlin.jvm.internal.o;
import rn0.d1;
import rn0.q;
import ww.w0;

@cv4.b
/* loaded from: classes7.dex */
public class h extends w implements vw2.g {
    public void aa(q content, Long l16, int i16) {
        long jLongValue = l16.longValue();
        HashSet hashSet = ww2.a.f417782a;
        o.g(content, "content");
        StringBuilder sb6 = new StringBuilder("johnexpose : msgSvrId is ");
        sb6.append(jLongValue);
        sb6.append(", chatsetlen is ");
        HashSet hashSet2 = ww2.a.f417782a;
        sb6.append(hashSet2.size());
        m2.j("MicroMsg.GameShareCardReport", sb6.toString(), null);
        if (Long.valueOf(jLongValue).equals(0)) {
            return;
        }
        if (i16 == 1) {
            if (hashSet2.contains(Long.valueOf(jLongValue))) {
                return;
            } else {
                hashSet2.add(Long.valueOf(jLongValue));
            }
        }
        g0 g0Var = (g0) content.x(g0.class);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28466, Integer.valueOf(g0Var.f181186g == 0 ? 1 : 2), "", 1, content.f347415d, 0, g0Var.f181184e, Integer.valueOf(i16), Integer.valueOf(x8.K0(content.f347415d) ? 2 : 1));
    }

    public void da(GameShareCardInfo gameShareCardInfo, byte[] bArr, String str) {
        q qVar = new q();
        qVar.f347423f = gameShareCardInfo.f133645g;
        qVar.f347427g = gameShareCardInfo.f133649n;
        qVar.f347435i = 101;
        String str2 = gameShareCardInfo.f133648m;
        if (!x8.K0(str2)) {
            qVar.f347415d = str2;
            ((cs.c) ((i0) n0.c(i0.class))).getClass();
            m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str2);
            if (mVarG != null) {
                qVar.G = mVarG.field_appName;
            }
        }
        qVar.f347439j = "https://support.weixin.qq.com/update/";
        h0 h0Var = new h0();
        LiteAppBizDataInfo liteAppBizDataInfo = gameShareCardInfo.f133642d;
        h0Var.f181205b = liteAppBizDataInfo.f133650d;
        h0Var.f181206c = liteAppBizDataInfo.f133651e;
        h0Var.f181207d = liteAppBizDataInfo.f133652f;
        h0Var.f181208e = liteAppBizDataInfo.f133654h.intValue();
        qVar.f(h0Var);
        g0 g0Var = new g0();
        g0Var.f181181b = liteAppBizDataInfo.f133653g;
        g0Var.f181182c = liteAppBizDataInfo.f133655i;
        g0Var.f181184e = gameShareCardInfo.f133643e;
        g0Var.f181185f = gameShareCardInfo.f133644f;
        g0Var.f181186g = gameShareCardInfo.f133646h;
        g0Var.f181187h = gameShareCardInfo.f133647i;
        qVar.f(g0Var);
        ((w0) d1.a()).getClass();
        t0.I(qVar, "", "", str, "", bArr);
    }

    public void fa(String str, String str2, int i16, String str3, int i17) {
        HashSet hashSet = ww2.a.f417782a;
        StringBuilder sb6 = new StringBuilder("johnexpose : snsId is ");
        sb6.append(str);
        sb6.append(", snssetlen is ");
        HashSet hashSet2 = ww2.a.f417783b;
        sb6.append(hashSet2.size());
        m2.j("MicroMsg.GameShareCardReport", sb6.toString(), null);
        if (x8.K0(str)) {
            return;
        }
        if (i17 == 1) {
            if (ph5.n0.M(hashSet2, str)) {
                return;
            }
            if (str != null) {
                hashSet2.add(str);
            }
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28466, Integer.valueOf(i16 == 0 ? 1 : 2), "", 2, str2, 0, str3, Integer.valueOf(i17), Integer.valueOf(x8.K0(str2) ? 2 : 1));
    }

    public void ga(int i16, String url) {
        HashSet hashSet = ww2.a.f417782a;
        o.g(url, "url");
        m2.j("MicroMsg.GameShareCardReport", "sourceImgInfoReport : actionId is " + i16 + ", url is " + url, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28466, 1, "", 1, "", 0, "", Integer.valueOf(i16), 0, 3, url);
    }
}
