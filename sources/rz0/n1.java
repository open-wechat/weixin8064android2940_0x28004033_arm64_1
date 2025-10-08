package rz0;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import r53.i3;
import wq4.dk3;
import wq4.ek3;
import wq4.sw3;
import wq4.tw3;

/* loaded from: classes4.dex */
public class n1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f350982d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f350983e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f350984f;

    /* renamed from: g, reason: collision with root package name */
    public final int f350985g;

    /* renamed from: h, reason: collision with root package name */
    public int f350986h;

    /* renamed from: i, reason: collision with root package name */
    public int f350987i;

    /* renamed from: m, reason: collision with root package name */
    public int f350988m;

    /* renamed from: n, reason: collision with root package name */
    public final HashMap f350989n;

    /* renamed from: o, reason: collision with root package name */
    public final String f350990o;

    public n1(ArrayList arrayList, int i16, HashMap map, String str) {
        this.f350989n = new HashMap();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new sw3();
        lVar.f66575b = new tw3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/listgooglecontact";
        lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.sensor.z.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f350982d = lVar.a();
        this.f350984f = arrayList;
        this.f350985g = i16;
        this.f350986h = 0;
        this.f350988m = 1;
        this.f350989n = map;
        this.f350990o = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        m2.j("MicroMsg.GoogleContact.NetSceneListGoogleContact", "doScene", null);
        this.f350983e = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f350982d;
        sw3 sw3Var = (sw3) oVar.f66620a.f66594a;
        ArrayList arrayList = this.f350984f;
        if (arrayList != null) {
            LinkedList linkedList = new LinkedList();
            this.f350987i = arrayList.size();
            for (int i16 = this.f350986h; i16 < this.f350987i && i16 < this.f350986h + 500; i16++) {
                ek3 ek3Var = new ek3();
                ek3Var.f398247d = ((r0) arrayList.get(i16)).field_googlegmail;
                linkedList.add(ek3Var);
            }
            sw3Var.f410246e = linkedList;
            sw3Var.f410245d = linkedList.size();
            int i17 = this.f350986h + 500;
            int i18 = this.f350987i;
            if (i17 > i18) {
                this.f350988m = 0;
            } else {
                this.f350988m = 1;
            }
            sw3Var.f410247f = this.f350988m;
            sw3Var.f410248g = this.f350985g;
            m2.j("MicroMsg.GoogleContact.NetSceneListGoogleContact", "doscene mTotalSize:%d, mStarIndex:%d, mContinueFlag:%d", Integer.valueOf(i18), Integer.valueOf(this.f350986h), Integer.valueOf(this.f350988m));
        }
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return com.tencent.mm.plugin.appbrand.jsapi.sensor.z.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        int i19;
        m2.j("MicroMsg.GoogleContact.NetSceneListGoogleContact", "NetId:%d, ErrType:%d, ErrCode:%d, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 != 0 || i18 != 0) {
            this.f350983e.onSceneEnd(i17, i18, str, this);
            return;
        }
        tw3 tw3Var = (tw3) this.f350982d.f66621b.f66604a;
        synchronized (this) {
            m2.j("MicroMsg.GoogleContact.NetSceneListGoogleContact", "handleListGoogleContactCGIResponse Count:%d", Integer.valueOf(tw3Var.f411117d));
            LinkedList linkedList = tw3Var.f411118e;
            if (linkedList != null && linkedList.size() > 0) {
                int size = tw3Var.f411118e.size();
                ArrayList arrayList = new ArrayList();
                LinkedList linkedList2 = new LinkedList();
                for (int i26 = 0; i26 < size; i26++) {
                    dk3 dk3Var = (dk3) tw3Var.f411118e.get(i26);
                    if (TextUtils.isEmpty(dk3Var.f397399e)) {
                        i19 = 1;
                    } else {
                        d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(dk3Var.f397399e, true);
                        i19 = (d3VarN == null || !d3VarN.u2()) ? 0 : 2;
                    }
                    HashMap map = this.f350989n;
                    if (map != null && map.containsKey(dk3Var.f397398d)) {
                        r0 r0Var = (r0) this.f350989n.get(dk3Var.f397398d);
                        r0Var.field_username = dk3Var.f397399e;
                        String str2 = dk3Var.f397403i;
                        r0Var.field_nickname = str2;
                        r0Var.field_usernamepy = yy0.k.b(str2);
                        r0Var.field_nicknameqp = yy0.k.a(dk3Var.f397403i);
                        r0Var.field_ret = dk3Var.f397402h;
                        r0Var.field_small_url = dk3Var.f397401g;
                        r0Var.field_big_url = dk3Var.f397400f;
                        r0Var.field_status = i19;
                        r0Var.field_googlecgistatus = 2;
                        if (i19 == 2 || i19 == 0) {
                            r0Var.field_contecttype = "weixin" + i26;
                        } else {
                            r0Var.field_contecttype = "google";
                        }
                        r0Var.field_googlenamepy = yy0.k.b(r0Var.field_googlename);
                        arrayList.add(r0Var);
                        ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).Ma(r0Var.field_googleid, r0Var.field_googlephotourl, this.f350990o);
                        ((nr.a) ((or.e) bv4.n0.c(or.e.class))).getClass();
                        com.tencent.mm.storage.h hVar = new com.tencent.mm.storage.h();
                        hVar.field_userName = dk3Var.f397399e;
                        hVar.field_scene = 58;
                        hVar.field_ticket = dk3Var.f397404m;
                        linkedList2.add(hVar);
                    }
                }
                ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
                nz0.k.ga().G0(arrayList);
                ((nr.a) ((or.e) bv4.n0.c(or.e.class))).aa(linkedList2);
            }
        }
        if (this.f350988m == 1) {
            this.f350986h += 500;
            if (doScene(dispatcher(), this.f350983e) < 0) {
                m2.e("MicroMsg.GoogleContact.NetSceneListGoogleContact", "doScene again failed", null);
                this.f350983e.onSceneEnd(3, -1, "", this);
            }
        }
        this.f350983e.onSceneEnd(i17, i18, str, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 20;
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        return com.tencent.mm.modelbase.p1.EOk;
    }
}
