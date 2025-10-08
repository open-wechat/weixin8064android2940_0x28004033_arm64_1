package com.tencent.mm.plugin.game;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import java.io.File;
import java.util.ArrayList;
import rv2.l4;

/* loaded from: classes6.dex */
public class t0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ vt2.k1 f132203d;

    /* renamed from: e */
    public final /* synthetic */ vt2.i1 f132204e;

    /* renamed from: f */
    public final /* synthetic */ Context f132205f;

    public t0(p0 p0Var, vt2.k1 k1Var, vt2.i1 i1Var, Context context) {
        this.f132203d = k1Var;
        this.f132204e = i1Var;
        this.f132205f = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        l4 l4Var = new l4();
        vt2.k1 k1Var = this.f132203d;
        if (k1Var == null) {
            str = null;
        } else {
            String strB = q7.b("gameCenterVideos");
            ArrayList arrayList = new ArrayList();
            if (w6.k(k1Var.f386086c)) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(strB);
                String str2 = File.separator;
                sb6.append(str2);
                String string = sb6.toString();
                if (!x8.K0(k1Var.f386084a)) {
                    string = string + k1Var.f386084a + str2;
                }
                String strJ = rg0.j1.b().j();
                kotlin.jvm.internal.o.f(strJ, "getUinString(...)");
                yu2.a aVarA = l4Var.a(k1Var, string, strJ);
                if (aVarA != null) {
                    arrayList.add(aVarA);
                    ((yu2.d) ((p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).fa()).O0(arrayList);
                    l4Var.b(arrayList, 1);
                    str = aVarA.field_fileId;
                }
            } else {
                m2.e("MicroMsg.MiniGameVideoProcessor", "gamelog.saveToGameCenterLocal, GameExternalService, file not exist path= " + k1Var.f386086c, null);
            }
            str = null;
        }
        vt2.i1 i1Var = this.f132204e;
        if (str == null) {
            if (i1Var != null) {
                i1Var.a("videoId is null save local failed");
                return;
            }
            return;
        }
        pv2.f.f331121a = i1Var;
        com.tencent.mm.plugin.game.commlib.util.n.b(this.f132205f, "https://game.weixin.qq.com/cgi-bin/h5/static/appcenter/publish.html?wechat_pkgid=appcenter_publish&MiniGamePublish=1&needDelAfterPost=1&ssid=30&s_uia=1004&s_pid=1&s_cid=" + k1Var.f386084a + "&videoId=" + str, -1, true, null);
    }
}
