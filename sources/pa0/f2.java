package pa0;

import android.util.ArrayMap;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import f74.k8;
import gf5.qz;
import gf5.tc0;
import gf5.vc0;
import gf5.vz;
import java.util.List;
import java.util.Locale;
import urgen.ur_0025.UR_5769;
import vj.ca;
import vj.da;
import vj.i9;
import vj.j8;
import vj.q8;

@cv4.b
/* loaded from: classes9.dex */
public final class f2 extends bv4.w implements j8 {

    /* renamed from: d */
    public boolean f325958d;

    public vz aa(String str, String str2, String str3, String str4) {
        vz vzVar = new vz();
        vzVar.f245637d = str == null ? "" : str;
        boolean z16 = true;
        Boolean bool = Boolean.TRUE;
        ArrayMap arrayMap = vzVar.f245648r;
        arrayMap.put(1, bool);
        if (str2 == null) {
            str2 = "";
        }
        vzVar.f245639f = str2;
        arrayMap.put(3, bool);
        if (str3 == null) {
            str3 = "";
        }
        vzVar.f245641h = str3;
        arrayMap.put(5, bool);
        if (str4 != null && str4.length() != 0) {
            z16 = false;
        }
        if (z16) {
            if (str == null) {
                str = "";
            }
            String strE = rj.k.e(str);
            if (strE == null) {
                strE = "";
            }
            vzVar.f245640g = strE;
            arrayMap.put(4, bool);
            StringBuilder sb6 = new StringBuilder("buildListenLocalFileInfo1 md5: ");
            sb6.append(vzVar.hasFieldNumber(4) ? vzVar.f245640g : "");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingCommonService", sb6.toString(), null);
        } else {
            vzVar.f245640g = str4;
            arrayMap.put(4, bool);
            StringBuilder sb7 = new StringBuilder("buildListenLocalFileInfo2 md5: ");
            sb7.append(vzVar.hasFieldNumber(4) ? vzVar.f245640g : "");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingCommonService", sb7.toString(), null);
        }
        return vzVar;
    }

    public boolean da(String str) {
        if (str == null) {
            return false;
        }
        ((q8) bv4.n0.c(q8.class)).getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        x74.l lVar = x74.l.f421331a;
        return ((List) ((oh5.n) x74.l.f421332b).getValue()).contains(lowerCase);
    }

    public void fa(String key, int i16, String str) {
        kotlin.jvm.internal.o.g(key, "key");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(31890, key, Integer.valueOf(i16), str != null ? wk5.i0.s(str, ',', ';', false, 4, null) : "", Long.valueOf(System.currentTimeMillis()));
    }

    public int ga() {
        return oj.C() ? R.raw.ting_file_voice_icon_dark : R.raw.ting_file_voice_icon_light;
    }

    public void ma(ca likeRequest, da daVar) {
        kotlin.jvm.internal.o.g(likeRequest, "likeRequest");
        qz qzVar = likeRequest.f382987b;
        String listenId = qzVar.getListenId();
        kotlin.jvm.internal.o.f(listenId, "getListenId(...)");
        if (listenId.length() > 0) {
            f74.k kVar = qzVar.f243824f ? f74.k.f226783e : f74.k.f226782d;
            String listenId2 = qzVar.getListenId();
            kotlin.jvm.internal.o.f(listenId2, "getListenId(...)");
            vc0 vc0VarI = vc0.i(qzVar.f243832q);
            kotlin.jvm.internal.o.f(vc0VarI, "forNumber(...)");
            tc0 tc0Var = kVar == f74.k.f226783e ? tc0.TingReportAction_CancelLike : tc0.TingReportAction_Like;
            b94.l3 l3VarIa = ((k8) ((i9) bv4.n0.c(i9.class))).Ia();
            if (l3VarIa != null) {
                x1 x1Var = new x1(vc0VarI, listenId2);
                b94.v0 v0Var = new b94.v0();
                v0Var.f13517d = x1Var;
                UR_5769.UR_60C4(((b94.n3) l3VarIa).getCppPointer(), tc0Var.f244632d, vc0VarI.f245476d, v0Var);
            }
        }
        new k74.e(qzVar).j().i(new w1(this, likeRequest, daVar, qzVar));
    }

    public boolean sa(vz info, x74.e tingItemExt) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(tingItemExt, "tingItemExt");
        String filePath = info.getFilePath();
        if (filePath == null || wk5.n0.K(filePath)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TingCommonService", "playLocalFile but filePath is empty!", null);
            return false;
        }
        kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, kotlinx.coroutines.p1.f293214a, null, new c2(this, info, tingItemExt, null), 2, null);
        return true;
    }
}
