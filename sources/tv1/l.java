package tv1;

import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.exdevice.model.l3;
import com.tencent.mm.plugin.exdevice.ui.ExdeviceRankInfoUI;
import com.tencent.mm.plugin.exdevice.ui.i6;
import com.tencent.mm.plugin.exdevice.ui.j6;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import r53.i3;
import rg0.j1;
import wq4.bh3;
import wq4.ch3;
import wq4.dv2;
import wq4.o47;
import wq4.p47;

/* loaded from: classes7.dex */
public class l extends lv1.a {

    /* renamed from: f */
    public final boolean f367180f;

    /* renamed from: g */
    public final String f367181g;

    /* renamed from: h */
    public final String f367182h;

    /* renamed from: i */
    public final String f367183i;

    /* renamed from: m */
    public vv1.a f367184m;

    /* renamed from: n */
    public ArrayList f367185n;

    /* renamed from: o */
    public ArrayList f367186o;

    /* renamed from: p */
    public ArrayList f367187p;

    /* renamed from: q */
    public ArrayList f367188q;

    /* renamed from: r */
    public String f367189r;

    /* renamed from: s */
    public String f367190s;

    /* renamed from: t */
    public String f367191t;

    /* renamed from: u */
    public boolean f367192u;

    /* renamed from: v */
    public boolean f367193v;

    /* renamed from: w */
    public String f367194w;

    /* renamed from: x */
    public boolean f367195x;

    /* renamed from: y */
    public final WeakReference f367196y;

    /* renamed from: z */
    public k f367197z;

    public l(String str, String str2, String str3, boolean z16, lv1.b bVar) {
        this.f367196y = new WeakReference(bVar);
        this.f367189r = str;
        this.f367181g = str;
        boolean z17 = x8.f182599a;
        this.f367182h = str2 == null ? "" : str2;
        this.f367180f = z16;
        this.f367183i = str3;
    }

    @Override // lv1.a
    public com.tencent.mm.protobuf.f L() {
        return new bh3();
    }

    @Override // lv1.a
    public com.tencent.mm.protobuf.f M() {
        return new ch3();
    }

    @Override // lv1.a
    public void N(com.tencent.mm.protobuf.f fVar) {
        bh3 bh3Var = (bh3) fVar;
        bh3Var.f395565f = this.f367182h;
        bh3Var.f395564e = this.f367181g;
        bh3Var.f395563d = this.f367180f;
        bh3Var.f395566g = this.f367183i;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1042;
    }

    @Override // lv1.a
    public String getUri() {
        return "/cgi-bin/mmbiz-bin/rank/getuserranklike";
    }

    @Override // lv1.a, com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        vv1.a aVar;
        uv1.f fVar;
        vv1.e eVar;
        vv1.d dVar;
        vv1.c cVar;
        if (i17 == 0 && i18 == 0) {
            ch3 ch3Var = (ch3) K();
            this.f367186o = new ArrayList();
            LinkedList linkedList = ch3Var.f396406q;
            String str2 = this.f367182h;
            if (linkedList != null) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    dv2 dv2Var = (dv2) it.next();
                    if (((u1) ((i3) j1.s(i3.class))).fa().h(dv2Var.f397674e)) {
                        String str3 = ch3Var.f396401i;
                        if (x8.K0(str3)) {
                            m2.s("MicroMsg.ExdeviceRankConverter", "hy: param error", null);
                            cVar = null;
                        } else {
                            cVar = new vv1.c();
                            cVar.field_rankID = str3;
                            cVar.field_username = dv2Var.f397674e;
                            cVar.field_step = dv2Var.f397675f;
                            cVar.field_appusername = str2;
                        }
                        if (cVar != null) {
                            this.f367186o.add(cVar);
                        }
                    } else {
                        j1.n().f345592b.g(new i(dv2Var.f397674e, null));
                    }
                }
            }
            this.f367185n = new ArrayList();
            LinkedList linkedList2 = ch3Var.f396396d;
            String str4 = "";
            if (linkedList2 != null) {
                Iterator it5 = linkedList2.iterator();
                while (it5.hasNext()) {
                    o47 o47Var = (o47) it5.next();
                    String str5 = ch3Var.f396401i;
                    if (x8.K0(str5) || o47Var == null) {
                        m2.s("MicroMsg.ExdeviceRankConverter", "hy: param error", null);
                        dVar = null;
                    } else {
                        dVar = new vv1.d();
                        dVar.field_appusername = str2;
                        dVar.field_rankID = str5;
                        dVar.field_likecount = o47Var.f406298g;
                        dVar.field_ranknum = o47Var.f406297f;
                        dVar.field_score = o47Var.f406296e;
                        dVar.field_selfLikeState = o47Var.f406299h;
                        dVar.field_username = o47Var.f406295d;
                        dVar.field_sportRecord = o47Var.f406300i;
                    }
                    if (dVar != null) {
                        if (dVar.field_ranknum == 1) {
                            str4 = dVar.field_username;
                        }
                        this.f367185n.add(dVar);
                    }
                }
            }
            this.f367187p = new ArrayList();
            LinkedList linkedList3 = ch3Var.f396397e;
            if (linkedList3 != null) {
                Iterator it6 = linkedList3.iterator();
                while (it6.hasNext()) {
                    p47 p47Var = (p47) it6.next();
                    String str6 = ch3Var.f396401i;
                    if (x8.K0(str6) || p47Var == null) {
                        m2.s("MicroMsg.ExdeviceRankConverter", "hy: param error", null);
                        eVar = null;
                    } else {
                        eVar = new vv1.e();
                        eVar.field_appusername = str2;
                        eVar.field_rankID = str6;
                        eVar.field_timestamp = p47Var.f407084d;
                        eVar.field_username = p47Var.f407085e;
                    }
                    if (eVar != null) {
                        this.f367187p.add(eVar);
                    }
                }
            }
            this.f367188q = new ArrayList();
            LinkedList linkedList4 = ch3Var.f396398f;
            if (linkedList4 != null) {
                Iterator it7 = linkedList4.iterator();
                while (it7.hasNext()) {
                    this.f367188q.add((String) it7.next());
                }
            }
            String str7 = this.f367183i;
            if (!x8.K0(str7)) {
                str4 = str7;
            }
            String str8 = ch3Var.f396399g;
            String str9 = ch3Var.f396400h;
            if (x8.K0(str4)) {
                m2.s("MicroMsg.ExdeviceRankConverter", "hy: param error", null);
                aVar = null;
            } else {
                aVar = new vv1.a();
                aVar.field_username = str4;
                aVar.field_championUrl = str8;
                aVar.field_championMotto = str9;
            }
            this.f367184m = aVar;
            String str10 = ch3Var.f396401i;
            this.f367189r = str10;
            this.f367191t = ch3Var.f396405p;
            this.f367190s = ch3Var.f396403n;
            this.f367192u = ch3Var.f396404o;
            this.f367193v = ch3Var.f396410u == 1;
            this.f367194w = ch3Var.f396411v;
            this.f367195x = ch3Var.f396407r;
            String str11 = this.f367181g;
            if ((str11 == null || !str11.equals(str10)) && (fVar = l3.Ka().f376235d) != null) {
                ((ExdeviceRankInfoUI) fVar).f93806y = this.f367189r;
            }
            k kVar = this.f367197z;
            boolean z16 = this.f367180f;
            if (kVar != null && z16) {
                ExdeviceRankInfoUI exdeviceRankInfoUI = (ExdeviceRankInfoUI) kVar;
                exdeviceRankInfoUI.getClass();
                exdeviceRankInfoUI.runOnUiThread(new i6(exdeviceRankInfoUI));
                exdeviceRankInfoUI.H = this.f367190s;
                exdeviceRankInfoUI.I = this.f367191t;
                exdeviceRankInfoUI.K = this.f367194w;
                boolean z17 = this.f367193v;
                exdeviceRankInfoUI.f93788J = z17;
                exdeviceRankInfoUI.Q = this.f367195x;
                ArrayList arrayList = this.f367185n;
                exdeviceRankInfoUI.E = arrayList;
                ArrayList arrayList2 = this.f367186o;
                exdeviceRankInfoUI.D = arrayList2;
                exdeviceRankInfoUI.C = exdeviceRankInfoUI.f93790f.a(arrayList2, arrayList, z17);
                exdeviceRankInfoUI.S = ((ch3) K()).f396413x;
                exdeviceRankInfoUI.runOnUiThread(new j6(exdeviceRankInfoUI, this));
            }
            if (z16) {
                l3.sa().d1(this.f367186o);
            }
            wv1.d dVarMa = l3.Ma();
            String str12 = this.f367189r;
            dVarMa.getClass();
            if (x8.K0(str12)) {
                m2.s("MicroMsg.ExdeviceRankInfoStg", "delete rankInfo by rankId failed, rankId is null or nil.", null);
            } else {
                m2.j("MicroMsg.ExdeviceRankInfoStg", "delete rankInfo by rankId (%s).(r : %d)", str12, Integer.valueOf(dVarMa.f417591d.delete("HardDeviceRankInfo", "rankID = ? ", new String[]{str12})));
            }
            wv1.d dVarMa2 = l3.Ma();
            String str13 = this.f367189r;
            ArrayList arrayList3 = this.f367185n;
            dVarMa2.getClass();
            if (x8.K0(str13) || arrayList3 == null) {
                m2.s("MicroMsg.ExdeviceRankInfoStg", "insertOrUpdateRankInfo failed, rank id is null or nil or data is null.", null);
            } else {
                m2.j("MicroMsg.ExdeviceRankInfoStg", "insertOrUpdateRankInfo, rankId(%s) , size(%d).", str13, Integer.valueOf(arrayList3.size()));
                for (int i19 = 0; i19 < arrayList3.size(); i19++) {
                    dVarMa2.G0((vv1.d) arrayList3.get(i19), false);
                }
                l3.Na().a("HardDeviceRankInfo", new uv1.d(str13, null, null));
            }
            Object[] objArr = new Object[6];
            objArr[0] = Boolean.valueOf(this.f367192u);
            ArrayList arrayList4 = this.f367186o;
            objArr[1] = Integer.valueOf(arrayList4 != null ? arrayList4.size() : 0);
            ArrayList arrayList5 = this.f367185n;
            objArr[2] = Integer.valueOf(arrayList5 != null ? arrayList5.size() : 0);
            ArrayList arrayList6 = this.f367187p;
            objArr[3] = Integer.valueOf(arrayList6 != null ? arrayList6.size() : 0);
            o47 o47Var2 = ch3Var.f396412w;
            objArr[4] = o47Var2;
            objArr[5] = Integer.valueOf(o47Var2 != null ? o47Var2.f406296e : -1);
            m2.j("MicroMsg.NetSceneGetRankInfo", "isCacheExist(%s), RankFollowInfo size(%s), RankInfo size(%d), LikeInfo size(%d). myInfo:%s myInfo.score:%s", objArr);
            wv1.e eVarIa = l3.Ia();
            String str14 = this.f367189r;
            ArrayList arrayList7 = this.f367187p;
            eVarIa.getClass();
            nh5.a.g(null, !x8.K0(str14));
            if (arrayList7 == null) {
                m2.j("MicroMsg.ExdeviceRankLikeUserStg", "batchInsertOrUpdate failed, data is null.", null);
            } else {
                Iterator it8 = arrayList7.iterator();
                while (it8.hasNext()) {
                    vv1.e eVar2 = (vv1.e) it8.next();
                    nh5.a.g(null, eVar2 != null);
                    if (!eVarIa.update(eVar2, "rankID", d4.COL_USERNAME) && !eVarIa.insert(eVar2)) {
                        m2.s("MicroMsg.ExdeviceRankLikeUserStg", "hy: insert or update failed", null);
                    }
                }
                l3.Na().a("HardDeviceLikeUser", new uv1.d(str14, str2, null));
            }
            if (this.f367184m != null) {
                l3.aa().G0(this.f367184m, true);
            }
        }
        super.onGYNetEnd(i16, i17, i18, str, v0Var, bArr);
        lv1.b bVar = (lv1.b) this.f367196y.get();
        if (bVar != null) {
            bVar.a(i17, i18, str, this);
        }
    }
}
