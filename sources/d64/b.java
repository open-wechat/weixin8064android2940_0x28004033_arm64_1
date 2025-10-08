package d64;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import e64.g2;
import e64.h2;
import kotlin.jvm.internal.o;
import oh5.f0;
import qr.c1;
import rg0.j1;
import so3.r;

/* loaded from: classes10.dex */
public final class b implements u0 {

    /* renamed from: d */
    public final g2 f208427d;

    /* renamed from: e */
    public long f208428e;

    public b(g2 postInfo) {
        o.g(postInfo, "postInfo");
        this.f208427d = postInfo;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.TextStatus.PostTask", "[doPost] end cost:" + (System.currentTimeMillis() - this.f208428e) + ",errType" + i16 + ",errCode" + i17 + ", errMsg=" + str, null);
        j1.d().s(5293, this);
        if (i16 == 0 && i17 == 0) {
            return;
        }
        String strR = is4.a.r(a3.f181960a, R.string.jx_);
        j jVar = j.f208434a;
        g2 postInfo = this.f208427d;
        o.g(postInfo, "postInfo");
        m2.j("MicroMsg.TextStatus.UploadManager", "makeCgiFail " + jVar.a(postInfo), null);
        boolean zK0 = x8.K0(strR);
        f0 f0Var = f0.f319900a;
        if (zK0) {
            postInfo.f219111m++;
            jVar.g(postInfo);
            String str2 = postInfo.f219115q;
            if (str2 != null) {
                ((r) ((c1) n0.c(c1.class))).fa(8, "StatusTextPost_".concat(str2), h2.class, new f64.l(str2, 2L, "", ""));
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.j("MicroMsg.TextStatus.tsReport", "postReport: cliPostID is null", null);
            }
            jVar.f(postInfo);
            return;
        }
        postInfo.f219114p = strR;
        jVar.g(postInfo);
        r44.f0.f341985a.I(6, tf1.a.a(), postInfo.f219105d.f219025q);
        String str3 = postInfo.f219115q;
        if (str3 != null) {
            ((r) ((c1) n0.c(c1.class))).fa(8, "StatusTextPost_".concat(str3), h2.class, new f64.l(str3, 5L, "", ""));
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.j("MicroMsg.TextStatus.tsReport", "postReport: cliPostID is null", null);
        }
    }
}
