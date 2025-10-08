package mp4;

import com.tencent.live.TXLivePluginDef;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import hu0.c3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import nt0.w1;
import ow.f;
import ow.g;
import ow.h;
import wq4.cx;
import wq4.dx;
import wq4.nd;
import wq4.od;

/* loaded from: classes7.dex */
public class a extends n1 implements l0 {

    /* renamed from: d */
    public final f f306156d;

    /* renamed from: e */
    public u0 f306157e;

    /* renamed from: f */
    public final o f306158f;

    public a(List list, f fVar) {
        l lVar = new l();
        lVar.f66574a = new nd();
        lVar.f66575b = new od();
        lVar.f66576c = "/cgi-bin/micromsg-bin/batchcheckbigfileupload";
        lVar.f66577d = 3939;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f306158f = oVarA;
        nd ndVar = (nd) oVarA.f66620a.f66594a;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            g gVar = (g) it.next();
            cx cxVar = new cx();
            String str = gVar.f322706f;
            String str2 = gVar.f322707g;
            if (x8.K0(gVar.f322702b) || x8.K0(gVar.f322701a)) {
                c3.Ka().getClass();
                cxVar.f396844g = CdnLogic.createAeskey();
                cxVar.f396845h = c3.Ka().d(str);
                cxVar.f396848n = w6.r(str);
                cxVar.f396847m = w6.o(str);
                cxVar.f396843f = w6.l(str);
            } else {
                cxVar.f396844g = gVar.f322702b;
                cxVar.f396845h = gVar.f322701a;
                cxVar.f396848n = gVar.f322703c;
                cxVar.f396847m = gVar.f322704d;
                cxVar.f396843f = gVar.f322705e;
            }
            cxVar.f396846i = 7;
            cxVar.f396842e = str2;
            cxVar.f396841d = w1.s();
            m2.j("MicroMsg.NetSceneBatchCheckBigFileUpload", "summerbig NetSceneBatchCheckBigFileUpload, aesKey[%s] md5[%s] FileName[%s] FileSize[%d] FileExt[%s] talker[%s], fromUserName[%s], stack[%s]", cxVar.f396844g, cxVar.f396845h, cxVar.f396848n, Long.valueOf(cxVar.f396843f), cxVar.f396847m, cxVar.f396842e, cxVar.f396841d, new c4());
            ndVar.f405594e.add(cxVar);
        }
        ndVar.f405593d = ndVar.f405594e.size();
        this.f306156d = fVar;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f306157e = u0Var;
        return dispatch(sVar, this.f306158f, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3939;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        f fVar = this.f306156d;
        if (i17 != 0 || i18 != 0) {
            m2.e("MicroMsg.NetSceneBatchCheckBigFileUpload", "summerbig onGYNetEnd errType = " + i17 + ", errCode = " + i18, null);
            this.f306157e.onSceneEnd(i17, i18, str, this);
            if (fVar != null) {
                if (x8.K0(str)) {
                    str = a3.f181960a.getString(R.string.b6v);
                }
                if (i18 == 0) {
                    i18 = TXLivePluginDef.ErrorCode.CODE_PARAMNOTFOUND;
                }
                fVar.a(i18, str, null);
                return;
            }
            return;
        }
        o oVar = (o) v0Var;
        nd ndVar = (nd) oVar.f66620a.f66594a;
        od odVar = (od) oVar.f66621b.f66604a;
        int i19 = odVar.getBaseResponse().f403044d;
        if (i19 != 0) {
            String str2 = odVar.getBaseResponse().f403045e.f406577d;
            m2.e("MicroMsg.NetSceneBatchCheckBigFileUpload", "summerbig outer resp.getBaseResponse().Ret: " + i19 + ", errMsg:" + str2, null);
            this.f306157e.onSceneEnd(i17, i19, str2, this);
            if (fVar != null) {
                fVar.a(i19, str2, null);
                return;
            }
            return;
        }
        int i26 = ndVar.f405593d;
        int i27 = odVar.f406489d;
        LinkedList linkedList = odVar.f406490e;
        if (i26 == i27) {
            LinkedList linkedList2 = ndVar.f405594e;
            if (linkedList2.size() == linkedList.size() && odVar.f406489d == linkedList.size()) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    dx dxVar = (dx) it.next();
                    int i28 = dxVar.getBaseResponse().f403044d;
                    String str3 = dxVar.getBaseResponse().f403045e.f406577d;
                    if (i28 != 0) {
                        m2.e("MicroMsg.NetSceneBatchCheckBigFileUpload", "summerbig inner resp.getBaseResponse().Ret: " + dxVar + ", errMsg:" + str3, null);
                        Map mapC = da.c(str3, "e", null);
                        String string = mapC == null ? a3.f181960a.getString(R.string.b6u) : (String) mapC.get(".e.Content");
                        this.f306157e.onSceneEnd(i17, i28, string, this);
                        if (fVar != null) {
                            fVar.a(i28, string, null);
                            return;
                        }
                        return;
                    }
                }
                this.f306157e.onSceneEnd(i17, i18, str, this);
                if (fVar != null) {
                    List listSynchronizedList = Collections.synchronizedList(new ArrayList());
                    for (int i29 = 0; i29 < odVar.f406489d; i29++) {
                        h hVar = new h();
                        String str4 = ((cx) linkedList2.get(i29)).f396845h;
                        long j16 = ((cx) linkedList2.get(i29)).f396843f;
                        String str5 = ((cx) linkedList2.get(i29)).f396844g;
                        String str6 = ((dx) linkedList.get(i29)).f397714d;
                        String str7 = ((dx) linkedList.get(i29)).f397716f;
                        String str8 = ((dx) linkedList.get(i29)).f397717g;
                        int i36 = ((dx) linkedList.get(i29)).f397715e;
                        listSynchronizedList.add(hVar);
                    }
                    fVar.a(0, "", listSynchronizedList);
                    return;
                }
                return;
            }
        }
        m2.e("MicroMsg.NetSceneBatchCheckBigFileUpload", "summerbig  req.count: " + ndVar.f405593d + " not equals resp.Count:" + odVar.f406489d + ", resp.List.size() = " + linkedList.size(), null);
        this.f306157e.onSceneEnd(i17, -1000, "req-count mismatch resp-count", this);
        if (fVar != null) {
            fVar.a(-1000, a3.f181960a.getString(R.string.b6t), null);
        }
    }
}
