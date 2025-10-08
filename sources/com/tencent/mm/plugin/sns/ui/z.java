package com.tencent.mm.plugin.sns.ui;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.fk3;
import wq4.q84;
import wq4.s84;

/* loaded from: classes4.dex */
public class z extends o {

    /* renamed from: c */
    public wq4.ea f161756c;

    /* renamed from: d */
    public int f161757d;

    /* renamed from: e */
    public wq4.i6 f161758e;

    /* renamed from: f */
    public final a0 f161759f;

    /* renamed from: g */
    public String f161760g;

    /* renamed from: h */
    public String f161761h;

    public z(MMActivity mMActivity, a0 a0Var) {
        new ArrayList();
        this.f161757d = 0;
        this.f161760g = "";
        this.f161761h = "";
        this.f161759f = a0Var;
        jx3.e eVar = new jx3.e();
        String strF = com.tencent.mm.sdk.platformtools.k2.f(mMActivity);
        eVar.f284508d = strF;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ArtistAdapterHelper", "language:%s", strF);
        SnsMethodCalculate.markStartTimeMs("createCgi", "com.tencent.mm.plugin.sns.snstimeline.GetSnsMasterBackGroundRequest");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 21661;
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmsnsgetmasterbackground";
        lVar.f66574a = eVar;
        lVar.f66575b = new jx3.f();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
        iVar.k(oVarA);
        SnsMethodCalculate.markEndTimeMs("createCgi", "com.tencent.mm.plugin.sns.snstimeline.GetSnsMasterBackGroundRequest");
        ma5.g gVarJ = iVar.j();
        gVarJ.m(mMActivity);
        gVarJ.i(new a65.a() { // from class: com.tencent.mm.plugin.sns.ui.z$$a
            @Override // a65.a
            public final Object call(Object obj) {
                com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
                z zVar = this.f161762a;
                zVar.getClass();
                SnsMethodCalculate.markStartTimeMs("lambda$new$0", "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ArtistAdapterHelper", "GetSnsMasterBackGroundRequest errType:%d errCode:%d", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
                if (fVar.f66520a == 0 && fVar.f66521b == 0) {
                    jx3.f fVar2 = (jx3.f) fVar.f66523d;
                    if (!TextUtils.isEmpty(zVar.f161761h)) {
                        try {
                            com.tencent.mm.vfs.w6.S(zVar.f161761h + zVar.f161760g + "_ARTISTP.mm", fVar2.toByteArray());
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ArtistAdapterHelper", e16, "save error GetSnsMasterBackGroundResponse", new Object[0]);
                        }
                    }
                } else {
                    ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).aa(4, false);
                }
                SnsMethodCalculate.markEndTimeMs("lambda$new$0", "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper");
                return null;
            }
        });
    }

    public static q84 d(jx3.h hVar) {
        SnsMethodCalculate.markStartTimeMs("media2MediaObj", "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper");
        q84 q84Var = new q84();
        q84Var.f408099d = hVar.f284512d;
        q84Var.f408100e = hVar.f284513e;
        q84Var.f408108o = hVar.f284514f;
        q84Var.f408101f = hVar.f284515g;
        q84Var.f408107n = hVar.f284516h;
        q84Var.f408102g = hVar.f284517i;
        q84Var.f408104i = hVar.f284518m;
        s84 s84Var = new s84();
        s84Var.f409681d = hVar.f284519n;
        s84Var.f409682e = hVar.f284520o;
        s84Var.f409683f = hVar.f284521p;
        q84Var.f408109p = s84Var;
        q84Var.S = hVar.f284522q;
        q84Var.f408106m = hVar.f284523r;
        SnsMethodCalculate.markEndTimeMs("media2MediaObj", "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper");
        return q84Var;
    }

    @Override // com.tencent.mm.plugin.sns.ui.o
    public List b() throws Throwable {
        SnsMethodCalculate.markStartTimeMs("loadData", "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper");
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.clear();
            this.f161758e = null;
            String str = this.f161761h + this.f161760g + "_ARTISTP.mm";
            if (com.tencent.mm.vfs.w6.l(str) > 0) {
                try {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ArtistAdapterHelper", "loadData from GetSnsMasterBackGroundResponse", null);
                    byte[] bArrO = com.tencent.mm.vfs.w6.O(str, 0, -1);
                    jx3.f fVar = new jx3.f();
                    LinkedList linkedList = fVar.f284510e;
                    fVar.parseFrom(bArrO);
                    if (!fVar.f284509d && !linkedList.isEmpty()) {
                        jx3.a aVar = (jx3.a) linkedList.get(0);
                        this.f161756c = new wq4.ea();
                        wq4.fa faVar = new wq4.fa();
                        faVar.f398912d = d(aVar.f284486d.f284507h.f284511d);
                        wq4.ea eaVar = this.f161756c;
                        jx3.d dVar = aVar.f284486d;
                        eaVar.f398061d = dVar.f284503d;
                        eaVar.f398062e = dVar.f284504e;
                        eaVar.f398063f = dVar.f284506g;
                        eaVar.f398064g = dVar.f284505f;
                        eaVar.f398065h = faVar;
                        Iterator it = aVar.f284487e.iterator();
                        while (it.hasNext()) {
                            jx3.c cVar = (jx3.c) it.next();
                            String str2 = cVar.f284498d;
                            Iterator it5 = cVar.f284499e.iterator();
                            while (it5.hasNext()) {
                                q84 q84VarD = d((jx3.h) it5.next());
                                q84VarD.f408101f = str2;
                                arrayList.add(q84VarD);
                            }
                        }
                        SnsMethodCalculate.markEndTimeMs("loadData", "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper");
                        return arrayList;
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ArtistAdapterHelper", e16, "parse error GetSnsMasterBackGroundResponse", new Object[0]);
                }
            }
            String str3 = this.f161761h + this.f161760g + "_ARTISTF.mm";
            if (com.tencent.mm.vfs.w6.k(str3)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ArtistAdapterHelper", "loadData from finish file", null);
                this.f161758e = (wq4.i6) new wq4.i6().parseFrom(com.tencent.mm.vfs.w6.O(str3, 0, -1));
            }
            if (this.f161758e == null) {
                String str4 = this.f161761h + this.f161760g + "_ARTIST.mm";
                SnsMethodCalculate.markStartTimeMs("getXmlfromFile", "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper");
                String str5 = new String(com.tencent.mm.vfs.w6.O(str4, 0, (int) com.tencent.mm.vfs.w6.l(str4)));
                SnsMethodCalculate.markEndTimeMs("getXmlfromFile", "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper");
                this.f161758e = jx3.b.c(str5);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ArtistAdapterHelper", "loadData from finish xml", null);
                if (this.f161758e == null) {
                    com.tencent.mm.vfs.w6.h(str4);
                    SnsMethodCalculate.markEndTimeMs("loadData", "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper");
                    return null;
                }
                com.tencent.mm.vfs.w6.h(str3);
                com.tencent.mm.vfs.w6.S(str3, this.f161758e.toByteArray());
            }
            wq4.i6 i6Var = this.f161758e;
            if (i6Var == null) {
                SnsMethodCalculate.markEndTimeMs("loadData", "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper");
                return null;
            }
            Iterator it6 = i6Var.f401350e.iterator();
            while (it6.hasNext()) {
                fk3 fk3Var = (fk3) it6.next();
                String str6 = fk3Var.f399135d;
                Iterator it7 = fk3Var.f399136e.iterator();
                while (it7.hasNext()) {
                    q84 q84Var = (q84) it7.next();
                    q84Var.f408101f = str6;
                    arrayList.add(q84Var);
                }
            }
            this.f161756c = this.f161758e.f401349d;
            SnsMethodCalculate.markEndTimeMs("loadData", "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper");
            return arrayList;
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ArtistAdapterHelper", e17, "loadData failed.", new Object[0]);
            SnsMethodCalculate.markEndTimeMs("loadData", "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper");
            return null;
        }
    }

    @Override // com.tencent.mm.plugin.sns.ui.o
    public void c(List list) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i16;
        List list2 = list;
        String str6 = "publicNotify";
        String str7 = "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper";
        SnsMethodCalculate.markStartTimeMs("publicNotify", "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper");
        a0 a0Var = this.f161759f;
        if (a0Var != null) {
            String str8 = "com.tencent.mm.plugin.sns.ui.ArtistAdapter";
            String str9 = "com.tencent.mm.plugin.sns.ui.ArtistAdapter$1";
            if (list2 != null) {
                String str10 = "initFixType";
                SnsMethodCalculate.markStartTimeMs("initFixType", "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper");
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                map.clear();
                map2.clear();
                int size = list.size();
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                while (i17 < size) {
                    SnsMethodCalculate.markStartTimeMs("calNums", "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper");
                    SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper");
                    Object obj = list2.get(i17);
                    SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper");
                    String str11 = str6;
                    String str12 = ((q84) obj).f408101f;
                    String str13 = str10;
                    int i26 = i17 + 1;
                    if (i26 < size) {
                        SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper");
                        Object obj2 = list2.get(i26);
                        SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper");
                        if (str12.equals(((q84) obj2).f408101f)) {
                            int i27 = i17 + 2;
                            if (i27 < size) {
                                SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper");
                                Object obj3 = list2.get(i27);
                                SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper");
                                if (str12.equals(((q84) obj3).f408101f)) {
                                    SnsMethodCalculate.markEndTimeMs("calNums", "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper");
                                    i16 = 3;
                                    map.put(Integer.valueOf(i18), Integer.valueOf(i19));
                                    map2.put(Integer.valueOf(i18), Integer.valueOf(i16));
                                    i19 += i16;
                                    i17 += i16;
                                    i18++;
                                    str10 = str13;
                                    str6 = str11;
                                } else {
                                    SnsMethodCalculate.markEndTimeMs("calNums", "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper");
                                }
                            } else {
                                SnsMethodCalculate.markEndTimeMs("calNums", "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper");
                            }
                            i16 = 2;
                            map.put(Integer.valueOf(i18), Integer.valueOf(i19));
                            map2.put(Integer.valueOf(i18), Integer.valueOf(i16));
                            i19 += i16;
                            i17 += i16;
                            i18++;
                            str10 = str13;
                            str6 = str11;
                        } else {
                            SnsMethodCalculate.markEndTimeMs("calNums", "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper");
                        }
                    } else {
                        SnsMethodCalculate.markEndTimeMs("calNums", "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper");
                    }
                    i16 = 1;
                    map.put(Integer.valueOf(i18), Integer.valueOf(i19));
                    map2.put(Integer.valueOf(i18), Integer.valueOf(i16));
                    i19 += i16;
                    i17 += i16;
                    i18++;
                    str10 = str13;
                    str6 = str11;
                }
                str = str6;
                String str14 = str10;
                this.f161757d = i18 + 1;
                int size2 = list.size();
                int i28 = this.f161757d;
                wq4.ea eaVar = this.f161756c;
                String str15 = "onFinishFixPos";
                SnsMethodCalculate.markStartTimeMs("onFinishFixPos", "com.tencent.mm.plugin.sns.ui.ArtistAdapter$1");
                y yVar = ((q) a0Var).f160308a;
                yVar.getClass();
                String str16 = "setMediaList";
                SnsMethodCalculate.markStartTimeMs("setMediaList", "com.tencent.mm.plugin.sns.ui.ArtistAdapter");
                if (list.size() <= 0) {
                    SnsMethodCalculate.markEndTimeMs("setMediaList", "com.tencent.mm.plugin.sns.ui.ArtistAdapter");
                    str3 = "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper";
                    str4 = "com.tencent.mm.plugin.sns.ui.ArtistAdapter$1";
                    str5 = "onFinishFixPos";
                } else {
                    try {
                        wq4.ea eaVar2 = (wq4.ea) new wq4.ea().parseFrom(eaVar.toByteArray());
                        yVar.f161711q = eaVar2;
                        ((p0) yVar.f161709o).a(eaVar2);
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ArtistAdapter", e16, "", new Object[0]);
                    }
                    int size3 = list.size();
                    ArrayList arrayList = (ArrayList) yVar.f161702e;
                    arrayList.clear();
                    HashMap map3 = (HashMap) yVar.f161703f;
                    map3.clear();
                    HashMap map4 = (HashMap) yVar.f161704g;
                    map4.clear();
                    int i29 = 0;
                    while (i29 < size3) {
                        int i36 = size3;
                        q84 q84Var = (q84) list2.get(i29);
                        SnsMethodCalculate.markStartTimeMs("getMediaObj", "com.tencent.mm.modelsns.TimeLineHelper");
                        q84 q84VarG = tv0.y.g(q84Var.f408099d, q84Var.f408100e, q84Var.f408102g, q84Var.f408104i, q84Var.f408103h, q84Var.f408106m, q84Var.f408101f);
                        SnsMethodCalculate.markEndTimeMs("getMediaObj", "com.tencent.mm.modelsns.TimeLineHelper");
                        arrayList.add(q84VarG);
                        i29++;
                        list2 = list;
                        str7 = str7;
                        size3 = i36;
                        str9 = str9;
                        str15 = str15;
                        str8 = str8;
                        str16 = str16;
                        i28 = i28;
                        size2 = size2;
                    }
                    int i37 = size2;
                    str3 = str7;
                    int i38 = i28;
                    String str17 = str8;
                    String str18 = str9;
                    String str19 = str15;
                    String str20 = str16;
                    Iterator it = map.keySet().iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Integer) it.next()).intValue();
                        map3.put(Integer.valueOf(iIntValue), Integer.valueOf(((Integer) map.get(Integer.valueOf(iIntValue))).intValue()));
                    }
                    Iterator it5 = map2.keySet().iterator();
                    while (it5.hasNext()) {
                        int iIntValue2 = ((Integer) it5.next()).intValue();
                        map4.put(Integer.valueOf(iIntValue2), Integer.valueOf(((Integer) map2.get(Integer.valueOf(iIntValue2))).intValue()));
                    }
                    list.clear();
                    map.clear();
                    map2.clear();
                    yVar.f161706i = i37;
                    yVar.f161705h = i38;
                    yVar.notifyDataSetChanged();
                    SnsMethodCalculate.markEndTimeMs(str20, str17);
                    str4 = str18;
                    str5 = str19;
                }
                SnsMethodCalculate.markEndTimeMs(str5, str4);
                str2 = str3;
                SnsMethodCalculate.markEndTimeMs(str14, str2);
            } else {
                str = "publicNotify";
                str2 = "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper";
                SnsMethodCalculate.markStartTimeMs("onNothingGet", "com.tencent.mm.plugin.sns.ui.ArtistAdapter$1");
                y yVar2 = ((q) a0Var).f160308a;
                yVar2.getClass();
                SnsMethodCalculate.markStartTimeMs("nothingGet", "com.tencent.mm.plugin.sns.ui.ArtistAdapter");
                r rVar = yVar2.f161709o;
                if (rVar != null) {
                    SnsMethodCalculate.markStartTimeMs("onNothingBgGet", "com.tencent.mm.plugin.sns.ui.ArtistUI$5");
                    int i39 = ArtistUI.f156474s;
                    SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.ArtistUI");
                    ArtistUI artistUI = ((p0) rVar).f160160a;
                    artistUI.getClass();
                    SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.ArtistUI");
                    SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.ArtistUI");
                    com.tencent.mm.ui.widget.dialog.r3 r3Var = artistUI.f156479i;
                    SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.ArtistUI");
                    if (r3Var != null) {
                        ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).aa(4, true);
                    }
                    SnsMethodCalculate.markEndTimeMs("onNothingBgGet", "com.tencent.mm.plugin.sns.ui.ArtistUI$5");
                }
                SnsMethodCalculate.markEndTimeMs("nothingGet", "com.tencent.mm.plugin.sns.ui.ArtistAdapter");
                SnsMethodCalculate.markEndTimeMs("onNothingGet", "com.tencent.mm.plugin.sns.ui.ArtistAdapter$1");
            }
        } else {
            str = "publicNotify";
            str2 = "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper";
        }
        SnsMethodCalculate.markEndTimeMs(str, str2);
    }
}
