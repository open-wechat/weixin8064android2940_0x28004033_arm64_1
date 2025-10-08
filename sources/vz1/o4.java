package vz1;

import android.content.Context;
import android.content.Intent;
import android.util.SparseArray;
import com.hilive.mediasdk.SdkInfo;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FavForwardQualityStruct;
import com.tencent.mm.plugin.fav.ui.s5;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import wq4.oh5;
import wq4.or5;
import wq4.pr5;
import wq4.zk0;

/* loaded from: classes13.dex */
public class o4 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f387413d;

    /* renamed from: f */
    public final String f387415f;

    /* renamed from: g */
    public final int f387416g;

    /* renamed from: h */
    public final List f387417h;

    /* renamed from: i */
    public final int f387418i;

    /* renamed from: m */
    public final n4 f387419m;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f387414e = null;

    /* renamed from: n */
    public final SparseArray f387420n = new SparseArray();

    public o4(String str, int i16, List list, n4 n4Var, int i17) {
        this.f387419m = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new or5();
        lVar.f66575b = new pr5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/sharefav";
        lVar.f66577d = SdkInfo.ErrCode.kErrCodeNotFound;
        lVar.f66578e = 246;
        lVar.f66579f = 1000000246;
        this.f387413d = lVar.a();
        this.f387415f = str;
        this.f387416g = i16;
        this.f387417h = list;
        this.f387419m = n4Var;
        this.f387418i = i17;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        com.tencent.mm.modelbase.o oVar = this.f387413d;
        or5 or5Var = (or5) oVar.f66620a.f66594a;
        or5Var.f406757d = this.f387415f;
        or5Var.f406758e = this.f387416g;
        LinkedList linkedList = new LinkedList(this.f387417h);
        or5Var.f406760g = linkedList;
        or5Var.f406759f = linkedList.size();
        this.f387414e = u0Var;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return SdkInfo.ErrCode.kErrCodeNotFound;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        SparseArray sparseArray = this.f387420n;
        sparseArray.clear();
        if (i17 == 4 && i18 != 0) {
            r1.f(CodecError.CONFIG_SURFACE_NULL, i18, str);
        }
        boolean z16 = i17 == 0 && i18 == 0;
        HashSet hashSet = r1.f387431a;
        g2 g2Var = g2.f387336a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MircoMsg.FavReport", "[createReportSession] create report session = " + jCurrentTimeMillis, null);
        g2Var.f(3, jCurrentTimeMillis);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavApiUtil", "[startFavForwardReportEnv] session = " + jCurrentTimeMillis, null);
        long jD = g2Var.d(3);
        FavForwardQualityStruct favForwardQualityStructC = g2Var.c();
        if (favForwardQualityStructC == null || jD == -4369) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavApiUtil", "[reportFavForwardQualityForSns] struct == null, session = " + jD + ", return", null);
        } else {
            favForwardQualityStructC.f53460d = this.f387418i;
            favForwardQualityStructC.f53461e = 2;
            if (z16) {
                favForwardQualityStructC.f53462f = 0;
            } else {
                favForwardQualityStructC.f53462f = -1;
                favForwardQualityStructC.f53463g = i17;
                favForwardQualityStructC.f53464h = i18;
            }
        }
        g2Var.c().k();
        g2Var.g(3);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavApiUtil", "[endFavForwardReportEnv] session", null);
        if (i17 == 0 && i18 == 0) {
            pr5 pr5Var = (pr5) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
            int i19 = pr5Var.f407588d;
            List list = this.f387417h;
            if (i19 != list.size()) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneShareFavItem", "get url error, request count %d, response count %d", Integer.valueOf(list.size()), Integer.valueOf(pr5Var.f407588d));
            }
            int i26 = 0;
            while (true) {
                LinkedList linkedList = pr5Var.f407589e;
                if (i26 >= linkedList.size() || i26 >= list.size()) {
                    break;
                }
                list.get(i26);
                linkedList.get(i26);
                sparseArray.put(((Integer) list.get(i26)).intValue(), ((oh5) linkedList.get(i26)).f406577d);
                i26++;
            }
        }
        this.f387414e.onSceneEnd(i17, i18, str, this);
        n4 n4Var = this.f387419m;
        if (n4Var != null) {
            s5 s5Var = (s5) n4Var;
            d2 d2Var = s5Var.f95749a;
            String str2 = (String) sparseArray.get(d2Var.field_id);
            if (!x8.K0(str2)) {
                int i27 = d2Var.field_type;
                if (4 == i27) {
                    zk0 zk0VarG = o1.G(d2Var);
                    String str3 = zk0VarG.f416077d;
                    Context context = s5Var.f95750b;
                    String string = context.getString(R.string.cdy);
                    if (str3 == null) {
                        str3 = string;
                    }
                    Intent intent = new Intent();
                    intent.putExtra("Ksnsupload_link", str2);
                    intent.putExtra("Ksnsupload_title", str3);
                    intent.putExtra("Ksnsupload_imgbuf", w6.O(o1.U(zk0VarG), 0, -1));
                    intent.putExtra("Ksnsupload_type", 1);
                    oq4.l.j(context, "sns", ".ui.SnsUploadUI", intent, null);
                    String str4 = "fav_" + nt0.w1.s() + "_" + d2Var.field_id;
                    String strA = nt0.k2.a(str4);
                    nt0.k2.d().c(strA, true).i("prePublishId", str4);
                    intent.putExtra("reportSessionId", strA);
                    f2.d(d2Var.field_localId, 0, 0, -1);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavSendLogic", "unknown type %d, fav id %d", Integer.valueOf(i27), Integer.valueOf(d2Var.field_id));
                }
            }
            Runnable runnable = s5Var.f95751c;
            if (runnable != null) {
                com.tencent.mm.sdk.platformtools.x3.h(runnable);
            }
        }
    }
}
