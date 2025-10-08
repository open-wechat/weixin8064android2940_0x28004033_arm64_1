package g32;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.Html5Info;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.ad2;
import wq4.al2;
import wq4.cd2;
import wq4.ef2;
import wq4.hd0;
import wq4.kd;
import wq4.oh5;
import wq4.rq0;
import wq4.uq0;
import wq4.vo3;
import wq4.vq0;
import wq4.w26;
import wq4.wm0;
import x52.nl;

/* loaded from: classes2.dex */
public final class q extends qp2.j {

    /* renamed from: t */
    public final uq0 f235646t;

    public /* synthetic */ q(List list, int i16, int i17, int i18, String str, String str2, List list2, hd0 hd0Var, int i19, String str3, wm0 wm0Var, Integer num, String str4, al2 al2Var, com.tencent.mm.protobuf.g gVar, int i26, kotlin.jvm.internal.i iVar) {
        this(list, (i26 & 2) != 0 ? 0 : i16, (i26 & 4) != 0 ? 0 : i17, (i26 & 8) != 0 ? 0 : i18, (i26 & 16) != 0 ? "" : str, (i26 & 32) != 0 ? "" : str2, (i26 & 64) != 0 ? null : list2, (i26 & 128) != 0 ? null : hd0Var, (i26 & 256) != 0 ? 0 : i19, (i26 & 512) != 0 ? null : str3, (i26 & 1024) != 0 ? null : wm0Var, (i26 & 2048) != 0 ? null : num, (i26 & 4096) != 0 ? "" : str4, al2Var, (i26 & 16384) != 0 ? null : gVar);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        vq0 resp = (vq0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Cgi.FinderBatchGetObjectAsyncLoadInfo", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        if (((Boolean) ((q32.a) ((oh5.n) a20.f118980ca).getValue()).p()).booleanValue()) {
            FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
            finderJumpInfo.setJumpinfo_type(2);
            Html5Info html5Info = new Html5Info();
            html5Info.setUrl("https://www.gov.sg/pofma");
            html5Info.setStyle(2);
            finderJumpInfo.setHtml5_info(html5Info);
            finderJumpInfo.setBusiness_type(70);
            w26 w26Var = new w26();
            vo3 vo3Var = new vo3();
            vo3Var.set(0, "http://dldir1.qq.com/weixin/checkresupdate/icons_finder_music_Bold_new_413f42ee4bb94c6bb54bbba07c1925e8.png");
            vo3Var.set(1, "\u4f5c\u8005\u63d0\u793a:\u5185\u5bb9\u7531\u4eba\u5de5\u667a\u80fd\u6280\u672f\u751f\u6210");
            w26Var.set(37, vo3Var);
            w26Var.set(1, 1);
            w26Var.set(2, 29);
            finderJumpInfo.getStyle().add(w26Var);
            LinkedList list = resp.getList(1);
            kotlin.jvm.internal.o.f(list, "getObject_async_info_map(...)");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((ad2) it.next()).getList(11).add(finderJumpInfo);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(List units, int i16, int i17, int i18, String finderUserName, String uxInfo, List list, hd0 hd0Var, int i19, String str, wm0 wm0Var, Integer num, String source, al2 al2Var, com.tencent.mm.protobuf.g gVar) throws JSONException {
        rq0 rq0Var;
        LinkedList list2;
        cd2 cd2Var;
        rq0 rq0Var2;
        LinkedList<cd2> list3;
        super(null, null, 3, null);
        kotlin.jvm.internal.o.g(units, "units");
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        kotlin.jvm.internal.o.g(uxInfo, "uxInfo");
        kotlin.jvm.internal.o.g(source, "source");
        uq0 uq0Var = new uq0();
        this.f235646t = uq0Var;
        nl nlVar = nl.f420402a;
        uq0Var.set(1, ((Number) ((o32.g) ((oh5.n) nl.L5).getValue()).p()).intValue() == 1 ? i4.f235504a.a(6449) : i4.f235504a.b(6449, al2Var));
        StringBuilder sb6 = new StringBuilder();
        sb6.append(source);
        sb6.append(" [init] scene=");
        sb6.append(i16);
        sb6.append(",commentScene=");
        sb6.append(i18);
        sb6.append(",idList ");
        ArrayList arrayList = new ArrayList(ph5.d0.q(units, 10));
        for (Iterator it = units.iterator(); it.hasNext(); it = it) {
            ef2 ef2Var = (ef2) it.next();
            arrayList.add(ah0.v.t(ef2Var.getLong(0)) + '#' + ef2Var.getInteger(2));
        }
        sb6.append(arrayList);
        sb6.append(" triggerScene:");
        sb6.append(i19);
        sb6.append(",userLocation=");
        sb6.append(wm0Var != null ? Float.valueOf(wm0Var.getFloat(0)) : null);
        sb6.append('-');
        sb6.append(wm0Var != null ? Float.valueOf(wm0Var.getFloat(1)) : null);
        sb6.append(",time=");
        sb6.append(num);
        com.tencent.mm.sdk.platformtools.m2.j("Cgi.FinderBatchGetObjectAsyncLoadInfo", sb6.toString(), null);
        this.f235646t.getList(2).addAll(units);
        this.f235646t.set(3, Integer.valueOf(i16));
        this.f235646t.set(4, Integer.valueOf(i17));
        this.f235646t.set(5, Integer.valueOf(i18));
        this.f235646t.set(6, finderUserName);
        uq0 uq0Var2 = this.f235646t;
        ((q90.g) ((r90.q3) bv4.n0.c(r90.q3.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("getSysUserAgent", "com.tencent.mm.feature.sns.AdDeviceInfoService");
        String strE = xq3.b.e();
        SnsMethodCalculate.markEndTimeMs("getSysUserAgent", "com.tencent.mm.feature.sns.AdDeviceInfoService");
        uq0Var2.set(7, strE);
        this.f235646t.set(8, uxInfo);
        if (list != null) {
            this.f235646t.getList(9).addAll(list);
        }
        this.f235646t.set(11, Integer.valueOf(i19));
        if (wm0Var != null) {
            this.f235646t.set(12, wm0Var);
        }
        if (num != null) {
            this.f235646t.set(13, Integer.valueOf(num.intValue()));
        }
        this.f235646t.set(14, gVar);
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = units.iterator();
        while (it5.hasNext()) {
            arrayList2.add(new oh5.l(Integer.valueOf(i18), Long.valueOf(((ef2) it5.next()).getLong(0))));
        }
        nl nlVar2 = nl.f420402a;
        if (((Number) ((o32.g) ((oh5.n) nl.L5).getValue()).p()).intValue() == 1) {
            i4.f235504a.h((rq0) this.f235646t.getCustom(1), arrayList2, null);
        } else {
            i4.f235504a.h((rq0) this.f235646t.getCustom(1), arrayList2, al2Var);
        }
        String str2 = "";
        if (hd0Var != null && (rq0Var2 = (rq0) this.f235646t.getCustom(1)) != null && (list3 = rq0Var2.getList(7)) != null) {
            for (cd2 cd2Var2 : list3) {
                if (cd2Var2.getLong(0) == hd0Var.getLong(0)) {
                    String string = hd0Var.getString(1);
                    cd2Var2.set(6, string == null ? "" : string);
                    com.tencent.mm.sdk.platformtools.m2.j("Cgi.FinderBatchGetObjectAsyncLoadInfo", "objectBaseInfo.id:" + ah0.v.t(cd2Var2.getLong(0)) + ", ec_source:" + hd0Var.getString(1), null);
                }
            }
        }
        if (!(str == null || str.length() == 0) && (rq0Var = (rq0) this.f235646t.getCustom(1)) != null && (list2 = rq0Var.getList(7)) != null && (cd2Var = (cd2) ph5.n0.X(list2)) != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("search_product_data", str);
                i4 i4Var = i4.f235504a;
                String string2 = cd2Var.getString(5);
                if (string2 != null) {
                    str2 = string2;
                }
                String string3 = jSONObject.toString();
                kotlin.jvm.internal.o.f(string3, "toString(...)");
                cd2Var.set(5, i4.l(i4Var, str2, string3, false, 4, null));
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("Cgi.FinderBatchGetObjectAsyncLoadInfo", e16, "fill product extra failed", new Object[0]);
            }
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = this.f235646t;
        vq0 vq0Var = new vq0();
        vq0Var.set(0, new kd());
        kd kdVar = (kd) vq0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = vq0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderbatchgetobjectasyncloadinfo";
        lVar.f66577d = 6449;
        k(lVar.a());
    }

    public /* synthetic */ q(List list, int i16, int i17, String str, String str2, al2 al2Var, int i18, kotlin.jvm.internal.i iVar) {
        this(list, (i18 & 2) != 0 ? 0 : i16, (i18 & 4) == 0 ? i17 : 0, (i18 & 8) != 0 ? "" : str, (i18 & 16) == 0 ? str2 : "", (i18 & 32) != 0 ? null : al2Var);
    }

    public q(List objectIds, int i16, int i17, String finderUserName, String uxInfo, al2 al2Var) {
        kotlin.jvm.internal.o.g(objectIds, "objectIds");
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        kotlin.jvm.internal.o.g(uxInfo, "uxInfo");
        ArrayList arrayList = new ArrayList(ph5.d0.q(objectIds, 10));
        Iterator it = objectIds.iterator();
        while (it.hasNext()) {
            oh5.l lVar = (oh5.l) it.next();
            ef2 ef2Var = new ef2();
            ef2Var.set(0, Long.valueOf(((Number) lVar.f319907d).longValue()));
            ef2Var.set(1, (String) lVar.f319908e);
            arrayList.add(ef2Var);
        }
        this(arrayList, i16, 0, i17, finderUserName, uxInfo, null, null, 0, null, null, null, null, al2Var, null, 24512, null);
    }
}
