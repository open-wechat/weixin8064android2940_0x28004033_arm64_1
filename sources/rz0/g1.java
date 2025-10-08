package rz0;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.thumbplayer.api.TPOptionalID;
import gl.d4;
import java.util.LinkedList;
import java.util.List;
import r53.i3;
import wq4.a93;
import wq4.b93;
import wq4.fc4;
import wq4.fy5;
import wq4.i70;
import wq4.j34;
import wq4.k34;
import wq4.qj0;

/* loaded from: classes7.dex */
public class g1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.o f350930d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f350931e = null;

    /* renamed from: f */
    public final List f350932f;

    /* renamed from: g */
    public final List f350933g;

    public g1() {
        K();
        a93 a93Var = (a93) this.f350930d.f66620a.f66594a;
        a93Var.f394550e = "";
        a93Var.f394554i = null;
        a93Var.f394553h = 0;
        a93Var.f394552g = null;
        a93Var.f394551f = 0;
        a93Var.f394549d = 0;
        a93Var.f394555m = 1;
    }

    public final void K() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new a93();
        lVar.f66575b = new b93();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getmfriend";
        lVar.f66577d = TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f350930d = lVar.a();
    }

    public final void L(a aVar, k34 k34Var) {
        aVar.f350866u = k34Var.f402847f;
        aVar.f350867v = k34Var.f402848g;
        aVar.f350868w = k34Var.f402849h;
        aVar.f350869x = k34Var.f402850i;
        aVar.f350870y = k34Var.f402851m;
        aVar.f350871z = k34Var.f402852n;
        aVar.A = k34Var.f402853o;
        aVar.B = k34Var.f402855q;
        aVar.D = k34Var.f402857s;
        aVar.C = k34Var.f402856r;
        aVar.E = k34Var.f402859u;
        aVar.F = k34Var.f402860v;
        fy5 fy5Var = k34Var.f402858t;
        if (fy5Var != null) {
            aVar.G = fy5Var.f399500d;
            aVar.H = fy5Var.f399501e;
            aVar.I = fy5Var.f399502f;
        }
        i70 i70Var = k34Var.f402861w;
        if (i70Var != null) {
            aVar.f350845J = i70Var.f401386d;
            aVar.K = i70Var.f401387e;
            aVar.L = i70Var.f401388f;
            aVar.M = i70Var.f401389g;
        }
    }

    public void M() {
        a93 a93Var = (a93) this.f350930d.f66620a.f66594a;
        a93Var.f394550e = (String) rg0.j1.u().d().l(65828, null);
        a93Var.f394549d = 1;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f350931e = u0Var;
        a93 a93Var = (a93) this.f350930d.f66620a.f66594a;
        if (a93Var.f394549d == 2) {
            List<String> list = this.f350933g;
            List<String> list2 = this.f350932f;
            if ((list2 == null || list2.size() == 0) && (list == null || list.size() == 0)) {
                m2.e("MicroMsg.NetSceneGetMFriend", "doScene failed, mobile list and email list empty.", null);
                return -1;
            }
            if (list2 != null && list2.size() > 0) {
                list2.size();
                LinkedList linkedList = new LinkedList();
                for (String str : list2) {
                    fc4 fc4Var = new fc4();
                    fc4Var.f398967d = str;
                    linkedList.add(fc4Var);
                }
                a93Var.f394552g = linkedList;
                a93Var.f394551f = linkedList.size();
            }
            if (list != null && list.size() > 0) {
                list.size();
                LinkedList linkedList2 = new LinkedList();
                for (String str2 : list) {
                    j34 j34Var = new j34();
                    j34Var.f402070d = str2;
                    linkedList2.add(j34Var);
                }
                a93Var.f394554i = linkedList2;
                a93Var.f394553h = linkedList2.size();
            }
        }
        return dispatch(sVar, this.f350930d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 32;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        b93 b93Var;
        long j16;
        d3 d3VarN;
        int i19;
        com.tencent.mm.modelbase.o oVar = this.f350930d;
        b93 b93Var2 = (b93) oVar.f66621b.f66604a;
        a93 a93Var = (a93) oVar.f66620a.f66594a;
        if (i17 == 4 && i18 == -68) {
            this.f350931e.onSceneEnd(i17, i18, b93Var2.getBaseResponse().f403045e.f406577d, this);
            return;
        }
        Object[] objArr = null;
        if (i17 != 0 || i18 != 0) {
            m2.e("MicroMsg.NetSceneGetMFriend", "onGYNetEnd  errType:" + i17 + " errCode:" + i18, null);
            this.f350931e.onSceneEnd(i17, i18, str, this);
            return;
        }
        String str2 = (String) rg0.j1.u().d().l(65828, null);
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        int i26 = 1;
        if (a93Var.f394549d == 1 && !x8.K0(b93Var2.f395375f) && !b93Var2.f395375f.equals(str2)) {
            rg0.j1.u().d().w(65828, b93Var2.f395375f);
            ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
            nz0.k.fa().f350921d.i("facebookfriend", "delete from facebookfriend");
        }
        LinkedList linkedList = b93Var2.f395374e;
        if (linkedList == null) {
            m2.e("MicroMsg.NetSceneGetMFriend", "onGYNetEnd  friendlist null", null);
            return;
        }
        m2.j("MicroMsg.NetSceneGetMFriend", "onGYNetEnd friend list size:%d", Integer.valueOf(linkedList.size()));
        long jB = rg0.j1.u().f345459f.b(Thread.currentThread().getId());
        int i27 = 0;
        while (true) {
            LinkedList linkedList2 = b93Var2.f395374e;
            if (i27 >= linkedList2.size()) {
                rg0.j1.u().f345459f.h(jB);
                this.f350931e.onSceneEnd(i17, i18, str, this);
                return;
            }
            k34 k34Var = (k34) linkedList2.get(i27);
            if (k34Var == null) {
                m2.e("MicroMsg.NetSceneGetMFriend", "Err getFriendList null", objArr);
            } else {
                ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
                a aVarH = nz0.k.aa().h(k34Var.f402847f);
                if (aVarH != null || a93Var.f394549d == i26) {
                    b93Var = b93Var2;
                    ((nr.a) ((or.e) bv4.n0.c(or.e.class))).da(k34Var.f402845d, 10, k34Var.f402864z);
                    d0 d0Var = new d0();
                    if (a93Var.f394549d == 1) {
                        qj0 qj0Var = k34Var.f402854p;
                        if (qj0Var == null) {
                            m2.e("MicroMsg.NetSceneGetMFriend", "ERR: facebook friend return null info", null);
                            j16 = jB;
                            i19 = 1;
                            i27++;
                            i26 = i19;
                            b93Var2 = b93Var;
                            jB = j16;
                            objArr = null;
                        } else {
                            d0Var.f350894a = qj0Var.f408326d;
                            d0Var.f350896c = qj0Var.f408328f;
                            rt.c0 c0Var = (rt.c0) bv4.n0.c(rt.c0.class);
                            StringBuilder sb6 = new StringBuilder("");
                            j16 = jB;
                            sb6.append(k34Var.f402854p.f408326d);
                            ((com.tencent.mm.feature.avatar.w) c0Var).Ka(sb6.toString());
                            String str3 = k34Var.f402854p.f408327e;
                            d0Var.f350895b = str3;
                            d0Var.f350907n = k34Var.f402853o;
                            d0Var.f350905l = k34Var.f402850i;
                            d0Var.f350904k = k34Var.f402849h;
                            d0Var.f350906m = k34Var.f402851m;
                            d0Var.f350903j = k34Var.f402852n;
                            d0Var.f350902i = k34Var.f402848g;
                            d0Var.f350899f = k34Var.f402846e;
                            d0Var.f350900g = yy0.k.b(str3);
                            d0Var.f350901h = yy0.k.a(k34Var.f402854p.f408327e);
                            d0Var.f350898e = k34Var.f402845d;
                        }
                    } else {
                        j16 = jB;
                        if (x8.K0(k34Var.f402845d)) {
                            m2.s("MicroMsg.NetSceneGetMFriend", "username null for mobile", null);
                            i19 = 1;
                            i27++;
                            i26 = i19;
                            b93Var2 = b93Var;
                            jB = j16;
                            objArr = null;
                        }
                    }
                    n0 n0Var = new n0();
                    String str4 = k34Var.f402845d;
                    n0Var.f350975a = str4;
                    n0Var.f350978d = k34Var.f402849h;
                    n0Var.f350979e = k34Var.f402850i;
                    n0Var.f350980f = k34Var.f402851m;
                    n0Var.f350976b = k34Var.f402848g;
                    n0Var.f350977c = k34Var.f402852n;
                    if (x8.K0(str4) || (d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(k34Var.f402845d, true)) == null || !k34Var.f402845d.equals(d3VarN.h1())) {
                        d3VarN = null;
                    } else if (!x8.K0(k34Var.f402853o) && !k34Var.f402853o.equals(d3VarN.y0())) {
                        d3VarN.u1(k34Var.f402853o);
                        ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().o0(d3VarN.h1(), d3VarN);
                    }
                    if (x8.K0(k34Var.f402845d)) {
                        nh5.a.g("mobile friend never go here", a93Var.f394549d == 1);
                        d0Var.f350897d = 102;
                    } else if (d3VarN == null || !d3VarN.u2()) {
                        d0Var.f350897d = 100;
                        if (aVarH != null) {
                            aVarH.f350860o = 1;
                            aVarH.f350853h = k34Var.f402845d;
                            aVarH.f350854i = k34Var.f402846e;
                            aVarH.f350855j = yy0.k.b(k34Var.f402854p.f408327e);
                            aVarH.f350856k = yy0.k.a(k34Var.f402854p.f408327e);
                            aVarH.f350865t = aVarH.a();
                            L(aVarH, k34Var);
                            aVarH.O = -1;
                            ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
                            nz0.k.aa().i(aVarH.e(), aVarH);
                            com.tencent.mm.modelavatar.q0 q0Var = new com.tencent.mm.modelavatar.q0();
                            q0Var.f66410a = k34Var.f402845d;
                            q0Var.f66414e = k34Var.f402862x;
                            q0Var.f66413d = k34Var.f402863y;
                            q0Var.f66415f = 1;
                            q0Var.f66411b = 3;
                            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                            com.tencent.mm.modelavatar.b1.ma().x0(q0Var);
                        }
                    } else {
                        d0Var.f350897d = 101;
                        if (aVarH != null) {
                            aVarH.f350860o = 2;
                            aVarH.f350853h = k34Var.f402845d;
                            aVarH.f350854i = k34Var.f402846e;
                            aVarH.f350865t = aVarH.a();
                            L(aVarH, k34Var);
                            aVarH.O = -1;
                            ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
                            nz0.k.aa().i(aVarH.e(), aVarH);
                            rt.c0 c0Var2 = (rt.c0) bv4.n0.c(rt.c0.class);
                            String str5 = k34Var.f402845d;
                            ((com.tencent.mm.feature.avatar.w) c0Var2).getClass();
                            com.tencent.mm.modelavatar.g.f(str5, 3);
                        }
                    }
                    i19 = 1;
                    if (a93Var.f394549d == 1) {
                        ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
                        nz0.k.fa().e0(d0Var);
                    }
                    ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
                    rg0.j1.b().c();
                    if (nz0.k.da().f315539f == null) {
                        nz0.k.da().f315539f = new o0(rg0.j1.u().f345459f);
                    }
                    o0 o0Var = nz0.k.da().f315539f;
                    o0Var.getClass();
                    String str6 = n0Var.f350975a;
                    if (str6 == null) {
                        str6 = "";
                    }
                    StringBuilder sb7 = new StringBuilder("select friend_ext.username,friend_ext.sex,friend_ext.personalcard,friend_ext.province,friend_ext.city,friend_ext.signature from friend_ext   where friend_ext.username = \"");
                    x8.n(str6);
                    sb7.append(str6);
                    sb7.append("\"");
                    String string = sb7.toString();
                    xu4.a0 a0Var = o0Var.f350994d;
                    Cursor cursorA = a0Var.a(string, null, 2);
                    boolean zMoveToFirst = cursorA.moveToFirst();
                    cursorA.close();
                    if (zMoveToFirst) {
                        ContentValues contentValuesA = n0Var.a();
                        if (contentValuesA.size() > 0) {
                            a0Var.e("friend_ext", contentValuesA, "username=?", new String[]{d4.COL_USERNAME});
                        }
                    } else {
                        n0Var.f350981g = -1;
                        a0Var.y("friend_ext", d4.COL_USERNAME, n0Var.a(), false);
                    }
                    o0Var.doNotify();
                    i27++;
                    i26 = i19;
                    b93Var2 = b93Var;
                    jB = j16;
                    objArr = null;
                } else {
                    m2.e("MicroMsg.NetSceneGetMFriend", "Err MD5 %s not found in AddrUploadStg, md5: ", k34Var.f402847f);
                }
            }
            b93Var = b93Var2;
            j16 = jB;
            i19 = 1;
            i27++;
            i26 = i19;
            b93Var2 = b93Var;
            jB = j16;
            objArr = null;
        }
    }

    public g1(List list, List list2) {
        K();
        if ((list == null || list.size() == 0) && (list2 == null || list2.size() == 0)) {
            return;
        }
        this.f350932f = list;
        this.f350933g = list2;
        a93 a93Var = (a93) this.f350930d.f66620a.f66594a;
        a93Var.f394550e = "";
        a93Var.f394549d = 2;
        a93Var.f394555m = 1;
    }
}
