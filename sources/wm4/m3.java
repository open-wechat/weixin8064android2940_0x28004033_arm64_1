package wm4;

import com.tencent.mm.autogen.mmdata.rpt.WeVisionModelResStruct;
import com.tencent.mm.vfs.w6;
import java.util.LinkedList;
import wq4.bv6;
import wq4.cv6;

/* loaded from: classes6.dex */
public final class m3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public static final m3 f393862a = new m3();

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        bv6 bv6Var = (bv6) fVar.f66523d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeVisModelMgr", "CgiWeVisGetModel: " + i16 + ", " + i17, null);
        if (i16 == 0 && i17 == 0) {
            p3 p3Var = p3.f393888a;
            kotlin.jvm.internal.o.d(bv6Var);
            p3.f393891d = bv6Var;
            p3.f393888a.b().D("target_info", ah0.v.C(p3.f393891d));
            LinkedList<cv6> NewConfigList = bv6Var.f395944d;
            kotlin.jvm.internal.o.f(NewConfigList, "NewConfigList");
            for (cv6 cv6Var : NewConfigList) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeVisModelMgr", "resp: " + cv6Var.f396829d + '.' + cv6Var.f396830e + ", " + cv6Var.f396831f + ", " + ((qw.a) ((rw.r) bv4.n0.c(rw.r.class))).ma(cv6Var.f396829d, cv6Var.f396830e) + ", " + cv6Var.f396832g, null);
            }
            LinkedList<cv6> NewConfigList2 = p3.f393891d.f395944d;
            kotlin.jvm.internal.o.f(NewConfigList2, "NewConfigList");
            for (cv6 cv6Var2 : NewConfigList2) {
                if (!w6.k(a3.f393686e + '/' + cv6Var2.f396829d + '.' + cv6Var2.f396830e + '/' + cv6Var2.f396832g)) {
                    String strFa = ((qw.a) ((rw.r) bv4.n0.c(rw.r.class))).fa(cv6Var2.f396829d, cv6Var2.f396830e);
                    if (strFa != null) {
                        String strMa = ((qw.a) ((rw.r) bv4.n0.c(rw.r.class))).ma(cv6Var2.f396829d, cv6Var2.f396830e);
                        if (kotlin.jvm.internal.o.b(cv6Var2.f396831f, strMa)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeVisModelMgr", "checkCopyResFile: get cached " + cv6Var2.f396829d + '.' + cv6Var2.f396830e + ", " + strFa, null);
                            p3.f393888a.a(cv6Var2.f396829d, cv6Var2.f396830e, strFa);
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WeVisModelMgr", "checkCopyResFile: cached md5 mismatch res:" + strMa + ", config:" + cv6Var2.f396831f, null);
                        }
                    }
                }
            }
            p3 p3Var2 = p3.f393888a;
            p3Var2.e();
            p3Var2.f();
            p3Var2.b().putLong("cgi_time", System.currentTimeMillis());
            l4.f393854a.c();
            StringBuilder sb6 = new StringBuilder("checkRes: [");
            LinkedList linkedList = p3.f393892e;
            sb6.append(ph5.n0.e0(linkedList, null, null, null, 0, null, null, 63, null));
            sb6.append(']');
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeVisModelMgr", sb6.toString(), null);
            if (!linkedList.isEmpty()) {
                ((qw.a) ((rw.r) bv4.n0.c(rw.r.class))).getClass();
                rg0.j1.n().f345592b.g(new com.tencent.mm.pluginsdk.res.downloader.checkresupdate.k0(linkedList));
            }
            p3Var2.d(86400000L);
            a3 a3Var = a3.f393682a;
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_wevision_model_delete_unused_enable_android, true)) {
                ah0.v.K("WeVisFileUtil_checkDeleteFile", true, y2.f393976d);
            }
        } else if (i16 == 4) {
            p3 p3Var3 = p3.f393888a;
            p3Var3.b().putLong("cgi_time", System.currentTimeMillis());
            WeVisionModelResStruct weVisionModelResStruct = new WeVisionModelResStruct();
            if (qa5.i.f334114a == 0) {
                qa5.i.f334114a = 2014100;
            }
            weVisionModelResStruct.f60019d = qa5.i.f334114a;
            weVisionModelResStruct.f60024i = ((bo3.p) ((xm3.j) bv4.n0.c(xm3.j.class))).fa();
            weVisionModelResStruct.f60022g = 10;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeVisionModelReporter", "reportCgiFailed: " + weVisionModelResStruct.n(), null);
            weVisionModelResStruct.k();
            p3Var3.d(86400000L);
        } else {
            ah0.v.T(1800000L, l3.f393853d);
        }
        return oh5.f0.f319900a;
    }
}
