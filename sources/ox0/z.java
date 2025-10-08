package ox0;

import android.database.Cursor;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.c8;
import wq4.hz6;
import wq4.pp4;
import wq4.ua3;
import wq4.va3;

/* loaded from: classes4.dex */
public class z extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, o60.u {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f322995d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f322996e;

    /* renamed from: f */
    public final String f322997f;

    /* renamed from: g */
    public final String f322998g;

    /* renamed from: h */
    public final LinkedList f322999h;

    /* renamed from: i */
    public final int f323000i;

    public z(String str, String str2, LinkedList linkedList, int i16) {
        LinkedList linkedList2 = new LinkedList();
        this.f322999h = linkedList2;
        this.f323000i = 0;
        if (x8.K0(str) || !str.equals("wework")) {
            m2.s("MicroMsg.Openim.NetSceneGetOpenIMResource", "NetSceneGetOpenIMResource normal %s stack %s", str, c4.b(true));
        } else {
            m2.e("MicroMsg.Openim.NetSceneGetOpenIMResource", "NetSceneGetOpenIMResource error %s stack %s", str, c4.b(true));
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ua3();
        lVar.f66575b = new va3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getopenimresource";
        lVar.f66577d = 453;
        this.f322996e = lVar.a();
        this.f322997f = str;
        this.f322998g = str2;
        this.f323000i = i16;
        linkedList2.addAll(linkedList);
        int size = 10 - linkedList2.size();
        if (size > 0) {
            wx0.l lVarYa = ((lx0.l) bv4.n0.c(lx0.l.class)).ya();
            lVarYa.getClass();
            LinkedList linkedList3 = new LinkedList();
            Cursor cursorA = lVarYa.f417838d.a(" select wordingId from OpenIMWordingInfo where language='" + str2 + "' order by updateTime limit " + size, null, 2);
            if (cursorA.moveToFirst()) {
                do {
                    String string = cursorA.getString(0);
                    if (!x8.K0(string)) {
                        linkedList3.add(string);
                    }
                } while (cursorA.moveToNext());
            }
            linkedList3.size();
            cursorA.close();
            linkedList2.addAll(linkedList3);
        }
        ua3 ua3Var = (ua3) this.f322996e.f66620a.f66594a;
        ua3Var.f411440e = str;
        ua3Var.f411439d = str2;
        ua3Var.f411441f = this.f322999h;
        ua3Var.f411442g = i16;
        m2.j("MicroMsg.Openim.NetSceneGetOpenIMResource", "init NetSceneGetOpenIMResource appid:%s, lang:%s, subType: %s, initWordingIDs:%s, wordidList:%s", str, str2, Integer.valueOf(i16), K(linkedList), K(this.f322999h));
    }

    public final String K(LinkedList linkedList) {
        String str = "size:" + linkedList.size() + "[";
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            str = str + ((String) it.next()) + ",";
        }
        return str + "]";
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f322995d = u0Var;
        return dispatch(sVar, this.f322996e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 453;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        Integer numValueOf = Integer.valueOf(i17);
        Integer numValueOf2 = Integer.valueOf(i18);
        String str2 = this.f322997f;
        String str3 = this.f322998g;
        m2.j("MicroMsg.Openim.NetSceneGetOpenIMResource", "onGYNetEnd : errType : %d, errCode : %d, errMsg : %s, appid:%s, lang:%s", numValueOf, numValueOf2, str, str2, str3);
        if (i17 != 0 || i18 != 0) {
            this.f322995d.onSceneEnd(i17, i18, str, this);
            return;
        }
        va3 va3Var = (va3) this.f322996e.f66621b.f66604a;
        wq4.j1 j1Var = va3Var.f412377e;
        m2.j("MicroMsg.Openim.NetSceneGetOpenIMResource", "onGYNetEnd acct_type_resource  url:%d, word:%d", Integer.valueOf(j1Var.f402027f.size()), Integer.valueOf(j1Var.f402026e.size()));
        wx0.a aVar = new wx0.a();
        aVar.field_acctTypeId = j1Var.f402025d;
        aVar.field_language = str3;
        ((lx0.l) bv4.n0.c(lx0.l.class)).aa().get(aVar, "acctTypeId", FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE);
        aVar.field_accTypeRec = j1Var;
        ((lx0.l) bv4.n0.c(lx0.l.class)).aa().replace(aVar);
        c8 c8Var = va3Var.f412376d;
        Integer numValueOf3 = Integer.valueOf(c8Var.f396218d);
        LinkedList linkedList = c8Var.f396220f;
        Integer numValueOf4 = Integer.valueOf(linkedList.size());
        Integer numValueOf5 = Integer.valueOf(c8Var.f396219e.size());
        int i19 = this.f323000i;
        m2.j("MicroMsg.Openim.NetSceneGetOpenIMResource", "onGYNetEnd appid_resource funcFlag:%d, url:%d, word:%d, subType: %s", numValueOf3, numValueOf4, numValueOf5, Integer.valueOf(i19));
        wx0.c cVar = new wx0.c();
        cVar.field_appid = str2;
        cVar.field_language = str3;
        cVar.field_subType = i19;
        ((lx0.l) bv4.n0.c(lx0.l.class)).da().get(cVar, "appid", FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, "subType");
        cVar.field_appRec = c8Var;
        cVar.field_acctTypeId = j1Var.f402025d;
        ((lx0.l) bv4.n0.c(lx0.l.class)).da().replace(cVar);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            pp4 pp4Var = (pp4) it.next();
            if ("openim_desc_icon".equals(pp4Var.f407555d)) {
                ((i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Ma(pp4Var.f407556e);
            }
        }
        LinkedList linkedList2 = va3Var.f412378f;
        m2.j("MicroMsg.Openim.NetSceneGetOpenIMResource", "onGYNetEnd wording_id_resource   word:%d", Integer.valueOf(linkedList2.size()));
        Iterator it5 = linkedList2.iterator();
        while (it5.hasNext()) {
            hz6 hz6Var = (hz6) it5.next();
            wx0.k kVar = new wx0.k();
            kVar.field_appid = str2;
            kVar.field_wordingId = hz6Var.f401189d;
            kVar.field_language = str3;
            ((lx0.l) bv4.n0.c(lx0.l.class)).ya().get(kVar, "appid", "wordingId", FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE);
            String str4 = hz6Var.f401190e;
            kVar.field_wording = str4;
            kVar.field_pinyin = hz6Var.f401191f;
            kVar.field_quanpin = hz6Var.f401192g;
            m2.j("MicroMsg.Openim.NetSceneGetOpenIMResource", "onGYNetEnd update wordingId: %s, lang: %s, wording: %s, appId: %s", kVar.field_wordingId, kVar.field_language, str4, kVar.field_appid);
            ((lx0.l) bv4.n0.c(lx0.l.class)).ya().replace(kVar);
        }
        this.f322995d.onSceneEnd(i17, i18, str, this);
    }
}
