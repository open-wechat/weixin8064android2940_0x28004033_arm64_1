package mv0;

import android.os.Looper;
import com.tencent.mm.autogen.events.PoiCategoriesUpdateEvent;
import com.tencent.mm.autogen.events.UpdatePackageEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.r1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import dl.no;
import dl.yz;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import wq4.fb3;
import wq4.vr4;
import yy0.j1;

/* loaded from: classes8.dex */
public class g0 extends n1 implements com.tencent.mm.network.l0, r1 {

    /* renamed from: d */
    public u0 f307230d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.o f307231e;

    /* renamed from: f */
    public final int f307232f;

    /* renamed from: g */
    public final int f307233g;

    public g0(int i16, boolean z16) {
        this.f307233g = -1;
        this.f307232f = i16;
        if (z16) {
            this.f307233g = 1;
        }
    }

    public final i0 K(vr4 vr4Var) {
        i0 i0Var = new i0();
        i0Var.f307243a = vr4Var.f412768d;
        i0Var.f307244b = vr4Var.f412769e;
        i0Var.f307245c = vr4Var.f412770f;
        i0Var.f307246d = vr4Var.f412771g;
        i0Var.f307247e = vr4Var.f412773i;
        i0Var.f307248f = 5;
        i0Var.f307249g = this.f307232f;
        return i0Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public boolean acceptConcurrent(n1 n1Var) {
        if (n1Var instanceof g0) {
            return this.f307232f != ((g0) n1Var).f307232f;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x009a  */
    @Override // com.tencent.mm.modelbase.n1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int doScene(com.tencent.mm.network.s r11, com.tencent.mm.modelbase.u0 r12) {
        /*
            r10 = this;
            r10.f307230d = r12
            com.tencent.mm.modelbase.l r12 = new com.tencent.mm.modelbase.l
            r12.<init>()
            wq4.eb3 r0 = new wq4.eb3
            r0.<init>()
            r12.f66574a = r0
            wq4.fb3 r0 = new wq4.fb3
            r0.<init>()
            r12.f66575b = r0
            java.lang.String r0 = "/cgi-bin/micromsg-bin/getpackagelist"
            r12.f66576c = r0
            r0 = 159(0x9f, float:2.23E-43)
            r12.f66577d = r0
            r0 = 51
            r12.f66578e = r0
            r0 = 1000000051(0x3b9aca33, float:0.004723811)
            r12.f66579f = r0
            com.tencent.mm.modelbase.o r12 = r12.a()
            r10.f307231e = r12
            com.tencent.mm.modelbase.m r12 = r12.f66620a
            com.tencent.mm.protobuf.f r12 = r12.f66594a
            wq4.eb3 r12 = (wq4.eb3) r12
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            rg0.m r1 = rg0.j1.b()
            boolean r1 = r1.m()
            r2 = -1
            if (r1 != 0) goto L43
            return r2
        L43:
            mv0.j0 r1 = mv0.r0.fa()
            int r3 = r10.f307232f
            mv0.i0[] r1 = r1.O0(r3)
            if (r1 == 0) goto La6
            int r4 = r1.length
            if (r4 <= 0) goto La6
            r4 = 0
            r5 = r4
        L54:
            int r6 = r1.length
            if (r5 >= r6) goto La6
            wq4.vr4 r6 = new wq4.vr4
            r6.<init>()
            r7 = r1[r5]
            int r7 = r7.f307243a
            r6.f412768d = r7
            boolean r7 = yy0.o1.f440460j
            if (r7 == 0) goto L6c
            r7 = 7
            if (r3 != r7) goto L6c
            r6.f412769e = r4
            goto La0
        L6c:
            r7 = 12
            if (r7 != r3) goto L9a
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            rg0.b0 r8 = rg0.j1.u()
            java.lang.String r8 = r8.h()
            r7.append(r8)
            java.lang.String r8 = "address"
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            boolean r7 = com.tencent.mm.vfs.w6.k(r7)
            if (r7 != 0) goto L9a
            java.lang.String r7 = "MicroMsg.NetSceneGetPackageList"
            java.lang.String r8 = "MMRCPTADDRESS final save file not found, set pkg.Version=0"
            r9 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r7, r8, r9)
            r6.f412769e = r4
            goto La0
        L9a:
            r7 = r1[r5]
            int r7 = r7.f307244b
            r6.f412769e = r7
        La0:
            r0.add(r6)
            int r5 = r5 + 1
            goto L54
        La6:
            r12.f398085e = r0
            int r0 = r0.size()
            r12.f398084d = r0
            r12.f398086f = r3
            int r0 = r10.f307233g
            if (r0 == r2) goto Lb6
            r12.f398087g = r0
        Lb6:
            com.tencent.mm.modelbase.o r12 = r10.f307231e
            int r11 = r10.dispatch(r11, r12, r10)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: mv0.g0.doScene(com.tencent.mm.network.s, com.tencent.mm.modelbase.u0):int");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return com.tencent.mm.plugin.appbrand.jsapi.audio.e0.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        Integer numValueOf3 = Integer.valueOf(i18);
        int i19 = this.f307232f;
        m2.j("MicroMsg.NetSceneGetPackageList", "onGYNetEnd, netid:%d, errType:%d, errCode:%d, pkgType:%d, errMsg:%s", numValueOf, numValueOf2, numValueOf3, Integer.valueOf(i19), str);
        if (i17 != 0 && i18 != 0) {
            this.f307230d.onSceneEnd(i17, i18, str, this);
            return;
        }
        fb3 fb3Var = (fb3) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        int i26 = fb3Var.f398954h;
        if (i26 != i19) {
            m2.e("MicroMsg.NetSceneGetPackageList", "packageType is not consistent, respType = %d", Integer.valueOf(i26));
            this.f307230d.onSceneEnd(3, -1, "", this);
            return;
        }
        LinkedList<vr4> linkedList = fb3Var.f398951e;
        StringBuilder sb6 = new StringBuilder("summer list size:");
        boolean z16 = false;
        sb6.append(linkedList == null ? 0 : linkedList.size());
        sb6.append(" packageType: ");
        sb6.append(i19);
        sb6.append(" resp.Type: ");
        sb6.append(fb3Var.f398954h);
        m2.j("MicroMsg.NetSceneGetPackageList", sb6.toString(), null);
        if (i19 == 2) {
            if (linkedList != null && linkedList.size() > 0) {
                for (int i27 = 0; i27 < linkedList.size(); i27++) {
                    vr4 vr4Var = (vr4) linkedList.get(i27);
                    i0 i0VarG0 = r0.fa().G0(vr4Var.f412768d, i19);
                    i0 i0VarK = K(vr4Var);
                    i0VarK.f307254l = -1;
                    if (i0VarG0 == null) {
                        r0.fa().R0(i0VarK);
                    } else {
                        r0.fa().d1(i0VarK);
                    }
                    byte[] bArrD = j1.d(vr4Var.f412772h);
                    if (bArrD != null && bArrD.length > 0) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new String(bArrD));
                        arrayList.size();
                    }
                }
            }
        } else if (i19 == 1) {
            if (linkedList == null || linkedList.size() <= 0) {
                m2.e("MicroMsg.NetSceneGetPackageList", "empty background pkg list", null);
            } else {
                r0.fa().getClass();
                String strA = gs1.a.a();
                for (int i28 = 0; i28 < linkedList.size(); i28++) {
                    vr4 vr4Var2 = (vr4) linkedList.get(i28);
                    i0 i0VarG02 = r0.fa().G0(vr4Var2.f412768d, i19);
                    if (i0VarG02 == null || i0VarG02.f307244b != vr4Var2.f412769e) {
                        w6.h(strA + r0.fa().t0(vr4Var2.f412768d, i19));
                        i0 i0VarK2 = K(vr4Var2);
                        i0VarK2.f307254l = -1;
                        m2.j("MicroMsg.NetSceneGetPackageList", "[updateBackgroundPkg] ret:%s newInfo:%s", Boolean.valueOf(i0VarG02 == null ? r0.fa().R0(i0VarK2) : r0.fa().d1(i0VarK2)), i0VarK2);
                    }
                    byte[] bArrD2 = j1.d(vr4Var2.f412772h);
                    if (bArrD2 != null && bArrD2.length > 0) {
                        j0 j0VarFa = r0.fa();
                        int i29 = vr4Var2.f412768d;
                        j0VarFa.getClass();
                        String str2 = i29 + "_" + i19 + "_thumb.jpg";
                        w6.h(strA + str2);
                        if (w6.a(strA + str2, bArrD2) < 0) {
                            m2.e("MicroMsg.NetSceneGetPackageList", "[updateBackgroundPkg] appendBuf thumb error!", null);
                        }
                    }
                }
            }
        } else if (i19 == 4) {
            if (linkedList != null && linkedList.size() > 0) {
                linkedList.size();
                r0.fa().getClass();
                String strA2 = gs1.a.a();
                for (int i36 = 0; i36 < linkedList.size(); i36++) {
                    vr4 vr4Var3 = (vr4) linkedList.get(i36);
                    i0 i0VarG03 = r0.fa().G0(vr4Var3.f412768d, i19);
                    byte[] bArrD3 = j1.d(vr4Var3.f412772h);
                    if (vr4Var3.f412772h == null) {
                        m2.e("MicroMsg.NetSceneGetPackageList", "error give me a null thumb it should be xml", null);
                    } else {
                        if (i0VarG03 == null || i0VarG03.f307244b != vr4Var3.f412769e) {
                            String str3 = new String(bArrD3);
                            String str4 = "zh_CN";
                            if (str3.indexOf("zh_CN") < 0) {
                                str4 = "en";
                                if (str3.indexOf("en") < 0 && str3.indexOf("zh_TW") >= 0) {
                                    str4 = "zh_TW";
                                }
                            }
                            String strConcat = str4.concat("_ARTIST.mm");
                            w6.h(strA2 + strConcat);
                            w6.h(strA2 + str4 + "_ARTISTF.mm");
                            StringBuilder sb7 = new StringBuilder();
                            sb7.append(strA2);
                            sb7.append(strConcat);
                            w6.a(sb7.toString(), bArrD3);
                        }
                        i0 i0VarK3 = K(vr4Var3);
                        i0VarK3.f307254l = -1;
                        if (i0VarG03 == null) {
                            r0.fa().R0(i0VarK3);
                        } else {
                            r0.fa().d1(i0VarK3);
                        }
                    }
                }
            }
        } else if (i19 == 6) {
            m2.j("MicroMsg.NetSceneGetPackageList", "change new egg.", null);
        } else if (i19 == 7) {
            if (linkedList != null && linkedList.size() > 0) {
                linkedList.size();
                int i37 = 0;
                while (i37 < linkedList.size()) {
                    vr4 vr4Var4 = (vr4) linkedList.get(i37);
                    i0 i0VarG04 = r0.fa().G0(vr4Var4.f412768d, i19);
                    i0 i0VarK4 = K(vr4Var4);
                    i0VarK4.f307254l = -1;
                    if (i0VarG04 == null) {
                        r0.fa().R0(i0VarK4);
                    } else {
                        r0.fa().d1(i0VarK4);
                    }
                    byte[] bArrD4 = j1.d(vr4Var4.f412772h);
                    new String(bArrD4);
                    ho.e eVarA = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).a();
                    int i38 = vr4Var4.f412768d;
                    eVarA.getClass();
                    z7 z7VarA = z7.a(ho.e.f263466f);
                    String str5 = z7VarA.f199965f;
                    if (str5 != null) {
                        String strK = e8.k(str5, z16, z16);
                        if (!str5.equals(strK)) {
                            z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                        }
                    }
                    b3 b3Var = a3.f199467a;
                    z2 z2VarO = b3Var.o(z7VarA, null);
                    if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                        z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
                        if (z2VarO2.a()) {
                            z2VarO2.f199952a.t(z2VarO2.f199953b);
                        }
                    }
                    try {
                        r6 r6Var = new r6(ho.e.c(i38));
                        if (!r6Var.m()) {
                            r6Var.k();
                        }
                        w6.T(ho.e.c(i38), bArrD4, 0, bArrD4.length);
                        eVarA.g(i38, new String(bArrD4));
                        eVarA.h(i38);
                    } catch (Exception e16) {
                        boolean z17 = x8.f182599a;
                        m2.e("MicroMsg.ConfigListDecoder", "exception:%s", c4.c(e16));
                    }
                    i37++;
                    z16 = false;
                }
            }
        } else if (i19 == 9) {
            if (linkedList != null && linkedList.size() > 0) {
                r0.fa().getClass();
                String strA3 = gs1.a.a();
                for (int i39 = 0; i39 < linkedList.size(); i39++) {
                    vr4 vr4Var5 = (vr4) linkedList.get(i39);
                    i0 i0VarG05 = r0.fa().G0(vr4Var5.f412768d, i19);
                    if (i0VarG05 == null || i0VarG05.f307244b != vr4Var5.f412769e) {
                        w6.h(strA3 + r0.fa().t0(vr4Var5.f412768d, i19));
                        i0 i0VarK5 = K(vr4Var5);
                        i0VarK5.f307254l = -1;
                        if (i0VarG05 == null) {
                            r0.fa().R0(i0VarK5);
                        } else {
                            r0.fa().d1(i0VarK5);
                        }
                        rg0.j1.n().f345592b.g(new f0(i0VarK5.f307243a, 9));
                    }
                    if (j1.d(vr4Var5.f412772h) != null) {
                        new String(j1.d(vr4Var5.f412772h));
                    }
                    if (j1.d(vr4Var5.f412774m) != null) {
                        new String(j1.d(vr4Var5.f412774m));
                    }
                }
            }
        } else if (i19 == 10) {
            if (linkedList == null || linkedList.size() <= 0) {
                m2.e("MicroMsg.NetSceneGetPackageList", "empty mass send top config package", null);
            } else {
                linkedList.size();
                vr4 vr4Var6 = (vr4) linkedList.get(0);
                i0 i0VarG06 = r0.fa().G0(vr4Var6.f412768d, i19);
                i0 i0VarK6 = K(vr4Var6);
                i0VarK6.f307254l = -1;
                if (i0VarG06 == null) {
                    r0.fa().R0(i0VarK6);
                } else {
                    r0.fa().d1(i0VarK6);
                }
            }
        } else if (i19 != 11) {
            if (i19 == 12) {
                if (linkedList == null || linkedList.size() <= 0) {
                    m2.e("MicroMsg.NetSceneGetPackageList", "empty address pkg list", null);
                } else {
                    m2.j("MicroMsg.NetSceneGetPackageList", "updateRcptAddress pkgList size " + linkedList.size(), null);
                    for (int i46 = 0; i46 < linkedList.size(); i46++) {
                        vr4 vr4Var7 = (vr4) linkedList.get(i46);
                        i0 i0VarG07 = r0.fa().G0(vr4Var7.f412768d, i19);
                        i0 i0VarK7 = K(vr4Var7);
                        i0VarK7.f307254l = -1;
                        if (i0VarG07 == null) {
                            r0.fa().R0(i0VarK7);
                        } else {
                            r0.fa().d1(i0VarK7);
                        }
                        rg0.j1.n().f345592b.g(new f0(i0VarK7.f307243a, 12));
                    }
                }
            } else if (i19 == 5) {
                if (linkedList != null && linkedList.size() != 0) {
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        vr4 vr4Var8 = (vr4) it.next();
                        vr4Var8.getClass();
                        i0 i0VarG08 = r0.fa().G0(vr4Var8.f412768d, i19);
                        i0 i0VarK8 = K(vr4Var8);
                        i0VarK8.f307254l = -1;
                        if (i0VarG08 == null) {
                            r0.fa().R0(i0VarK8);
                        } else {
                            r0.fa().d1(i0VarK8);
                        }
                    }
                }
            } else if (i19 == 20) {
                if (linkedList != null && linkedList.size() > 0) {
                    linkedList.size();
                    Iterator it5 = linkedList.iterator();
                    while (it5.hasNext()) {
                        vr4 vr4Var9 = (vr4) it5.next();
                        i0 i0VarG09 = r0.fa().G0(vr4Var9.f412768d, i19);
                        i0 i0VarK9 = K(vr4Var9);
                        i0VarK9.f307254l = -1;
                        if (i0VarG09 == null) {
                            r0.fa().R0(i0VarK9);
                        } else {
                            r0.fa().d1(i0VarK9);
                        }
                    }
                }
            } else if (i19 == 17) {
                if (linkedList != null && linkedList.size() != 0) {
                    vr4 vr4Var10 = (vr4) linkedList.get(0);
                    String str6 = vr4Var10.f412770f;
                    i0 i0VarG010 = r0.fa().G0(vr4Var10.f412768d, i19);
                    i0 i0VarK10 = K(vr4Var10);
                    i0VarK10.f307254l = -1;
                    if (i0VarG010 == null) {
                        r0.fa().R0(i0VarK10);
                    } else {
                        r0.fa().d1(i0VarK10);
                    }
                    PoiCategoriesUpdateEvent poiCategoriesUpdateEvent = new PoiCategoriesUpdateEvent();
                    no noVar = poiCategoriesUpdateEvent.f51966g;
                    try {
                        byte[] bArrD5 = j1.d(vr4Var10.f412772h);
                        noVar.f213686a = bArrD5;
                        if (bArrD5 != null) {
                            poiCategoriesUpdateEvent.b(Looper.getMainLooper());
                        }
                    } catch (Exception e17) {
                        m2.e("MicroMsg.NetSceneGetPackageList", e17.getMessage(), null);
                    }
                }
            } else if (i19 != 18) {
                if (i19 == 19) {
                    if (linkedList != null && linkedList.size() > 0) {
                        r0.fa().getClass();
                        String strA4 = gs1.a.a();
                        for (int i47 = 0; i47 < linkedList.size(); i47++) {
                            vr4 vr4Var11 = (vr4) linkedList.get(i47);
                            i0 i0VarG011 = r0.fa().G0(vr4Var11.f412768d, i19);
                            if (i0VarG011 == null || i0VarG011.f307244b != vr4Var11.f412769e) {
                                w6.h(strA4 + r0.fa().t0(vr4Var11.f412768d, i19));
                                i0 i0VarK11 = K(vr4Var11);
                                i0VarK11.f307254l = -1;
                                if (i0VarG011 == null) {
                                    r0.fa().R0(i0VarK11);
                                } else {
                                    r0.fa().d1(i0VarK11);
                                }
                                rg0.j1.n().f345592b.g(new f0(i0VarK11.f307243a, 19));
                            }
                        }
                    }
                } else if (i19 == 21) {
                    if (linkedList != null && linkedList.size() > 0) {
                        vr4 vr4Var12 = (vr4) linkedList.get(0);
                        Objects.toString(vr4Var12);
                        int i48 = vr4Var12.f412768d;
                        i0 i0VarG012 = r0.fa().G0(vr4Var12.f412768d, i19);
                        i0 i0VarK12 = K(vr4Var12);
                        i0VarK12.f307254l = -1;
                        if (i0VarG012 == null) {
                            r0.fa().R0(i0VarK12);
                        } else if (i0VarG012.f307244b < i0VarK12.f307244b) {
                            r0.fa().d1(i0VarK12);
                        }
                    }
                } else if (23 == i19) {
                    if (linkedList != null && linkedList.size() > 0) {
                        vr4 vr4Var13 = (vr4) linkedList.get(0);
                        Objects.toString(vr4Var13);
                        int i49 = vr4Var13.f412768d;
                        i0 i0VarG013 = r0.fa().G0(vr4Var13.f412768d, i19);
                        i0 i0VarK13 = K(vr4Var13);
                        i0VarK13.f307254l = -1;
                        if (i0VarG013 == null) {
                            r0.fa().R0(i0VarK13);
                        } else if (i0VarG013.f307244b < i0VarK13.f307244b) {
                            r0.fa().d1(i0VarK13);
                        }
                    }
                } else if (i19 == 26) {
                    if (linkedList != null && linkedList.size() != 0) {
                        linkedList.size();
                        int iIntValue = ((Integer) rg0.j1.u().d().m(y2.USERINFO_IPCALL_COUNTRY_CODE_RESTRCTION_INT, -1)).intValue();
                        if (iIntValue != -1) {
                            i0 i0VarG014 = r0.fa().G0(iIntValue, i19);
                            Iterator it6 = linkedList.iterator();
                            while (true) {
                                if (!it6.hasNext()) {
                                    break;
                                }
                                i0 i0VarK14 = K((vr4) it6.next());
                                if (i0VarG014 == null || i0VarK14.f307243a != iIntValue) {
                                    if (i0VarG014 == null && i0VarK14.f307243a == iIntValue) {
                                        r0.fa().R0(i0VarK14);
                                        break;
                                    }
                                } else {
                                    r0.fa().d1(i0VarK14);
                                    break;
                                }
                            }
                        }
                    }
                } else if (i19 == 36) {
                    if (linkedList != null && linkedList.size() != 0) {
                        m2.j("MicroMsg.NetSceneGetPackageList", "start update sense where location. package list size " + linkedList.size(), null);
                        for (vr4 vr4Var14 : linkedList) {
                            i0 i0VarG015 = r0.fa().G0(vr4Var14.f412768d, i19);
                            if (i0VarG015 == null || i0VarG015.f307244b != vr4Var14.f412769e) {
                                i0 i0VarK15 = K(vr4Var14);
                                i0VarK15.f307254l = -1;
                                if (i0VarG015 == null) {
                                    r0.fa().R0(i0VarK15);
                                } else {
                                    r0.fa().d1(i0VarK15);
                                }
                                rg0.j1.n().f345592b.g(new f0(i0VarK15.f307243a, 36));
                            }
                        }
                    }
                } else if (i19 == 37 && linkedList != null && linkedList.size() != 0) {
                    m2.j("MicroMsg.NetSceneGetPackageList", "start update apple emoji. package list size " + linkedList.size(), null);
                    Iterator it7 = linkedList.iterator();
                    while (it7.hasNext()) {
                        vr4 vr4Var15 = (vr4) it7.next();
                        i0 i0VarG016 = r0.fa().G0(vr4Var15.f412768d, i19);
                        if (i0VarG016 == null || i0VarG016.f307244b != vr4Var15.f412769e) {
                            i0 i0VarK16 = K(vr4Var15);
                            i0VarK16.f307254l = -1;
                            if (i0VarG016 == null) {
                                r0.fa().R0(i0VarK16);
                            } else {
                                r0.fa().d1(i0VarK16);
                            }
                            rg0.j1.n().f345592b.g(new f0(i0VarK16.f307243a, 37));
                        }
                    }
                }
            }
        }
        UpdatePackageEvent updatePackageEvent = new UpdatePackageEvent();
        yz yzVar = updatePackageEvent.f52261g;
        yzVar.f214688b = linkedList;
        yzVar.f214687a = i19;
        updatePackageEvent.e();
        if (fb3Var.f398952f <= 0) {
            this.f307230d.onSceneEnd(i17, i18, str, this);
        } else if (doScene(dispatcher(), this.f307230d) == -1) {
            this.f307230d.onSceneEnd(3, -1, "doScene failed", this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 20;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 v0Var) {
        return p1.EOk;
    }

    @Override // com.tencent.mm.modelbase.n1
    public void setSecurityCheckError(o1 o1Var) {
    }

    @Override // com.tencent.mm.modelbase.n1
    public boolean uniqueInNetsceneQueue() {
        return true;
    }

    @Override // com.tencent.mm.modelbase.r1
    public int w() {
        return this.f307232f;
    }

    public g0(int i16) {
        this.f307233g = -1;
        this.f307232f = i16;
    }
}
