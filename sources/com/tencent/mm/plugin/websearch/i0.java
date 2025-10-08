package com.tencent.mm.plugin.websearch;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import mh4.e3;
import mh4.x1;
import wq4.c74;
import wq4.z64;
import yb0.g3;

/* loaded from: classes9.dex */
public class i0 implements mh4.d1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r0 f171546a;

    public i0(r0 r0Var) {
        this.f171546a = r0Var;
    }

    @Override // mh4.d1
    public void a(x1 x1Var) throws UnsupportedEncodingException {
        mh4.t1 t1Var;
        byte[] byteArray;
        int i16;
        m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "handleCallback %s", x1Var);
        if (x1Var == null) {
            return;
        }
        int iIntValue = ((Integer) x1Var.f305320d).intValue();
        q0 q0Var = (q0) x1Var.f305321e;
        if (q0Var == null || (t1Var = q0Var.f171589c) == null) {
            m2.e("MicroMsg.WebSearch.FTSWebViewLogic", "onSceneEnd netResult invalid", null);
            return;
        }
        int i17 = q0Var.f171588b;
        int i18 = q0Var.f171587a;
        if (i18 != 0 || i17 != 0) {
            m2.e("MicroMsg.WebSearch.FTSWebViewLogic", "onSceneEnd errType %d,errCode %d", Integer.valueOf(i18), Integer.valueOf(i17));
            return;
        }
        mh4.c cVar = new mh4.c();
        cVar.f305032a = t1Var.f305296h;
        c74 c74Var = t1Var.f305294f;
        cVar.f305035d = c74Var.f396210e;
        cVar.f305034c = c74Var.f396209d;
        cVar.f305036e = System.currentTimeMillis() / 1000;
        cVar.f305037f = t1Var.f305294f.f396211f;
        cVar.f305033b = t1Var.f305295g;
        String strA = mh4.c.a(lh3.l.a(), cVar.f305032a, cVar.f305033b, true);
        m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "NetSceneWebSearchGuide cgi data %s getCacheFileName:%s, bizCacheObj.lastCacheSecond:%d", cVar.f305034c, strA, Long.valueOf(cVar.f305036e));
        if (!x8.K0(cVar.f305034c)) {
            int i19 = cVar.f305032a;
            if (i19 == 103) {
                m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "Processing hot search data for scene: %d, requestId: %s", Integer.valueOf(i19), t1Var.f305298m);
                try {
                    ki4.s.f290460a.b(cVar.f305034c);
                    m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "Hot search data processed successfully", null);
                } catch (Exception e16) {
                    m2.e("MicroMsg.WebSearch.FTSWebViewLogic", "Failed to process hot search data", e16);
                }
            } else {
                Object obj = x1Var.f305322f;
                if (obj instanceof Integer) {
                    int iIntValue2 = ((Integer) obj).intValue();
                    ((cj4.e) ((g3) bv4.n0.c(g3.class))).Fa(iIntValue2, 0, cVar.f305034c, 0, t1Var.f305298m);
                    m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "onTeachSearchDataReady2, %d", Integer.valueOf(iIntValue2));
                }
                ((cj4.e) ((g3) bv4.n0.c(g3.class))).Fa(iIntValue, 0, cVar.f305034c, 0, t1Var.f305298m);
                m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "onTeachSearchDataReady, %d, %s", Integer.valueOf(iIntValue), cVar.f305034c);
            }
        }
        this.f171546a.f171594g.put(strA, cVar);
        if (cVar.f305035d == 0) {
            String strA2 = lh3.l.a();
            int i26 = cVar.f305032a;
            int i27 = cVar.f305033b;
            m2.j("MicroMsg.WebSearch.BizCacheObj", "delete biz cache %d %d", Integer.valueOf(i26), Integer.valueOf(i27));
            r6 r6Var = new r6(strA2, mh4.c.a(strA2, i26, i27, true));
            if (r6Var.m()) {
                r6Var.l();
            }
            r6 r6Var2 = new r6(strA2, mh4.c.a(strA2, i26, i27, false));
            if (r6Var2.m()) {
                r6Var2.l();
            }
        } else {
            String strA3 = lh3.l.a();
            z64 z64Var = new z64();
            z64Var.f415765d = cVar.f305032a;
            z64Var.f415766e = cVar.f305034c;
            z64Var.f415767f = cVar.f305035d;
            z64Var.f415768g = cVar.f305036e;
            z64Var.f415769h = cVar.f305037f;
            z64Var.f415770i = cVar.f305033b;
            try {
                byteArray = z64Var.toByteArray();
            } catch (IOException unused) {
                byteArray = null;
            }
            if (byteArray != null) {
                r6 r6Var3 = new r6(strA3, mh4.c.a(strA3, cVar.f305032a, cVar.f305033b, true));
                if (!r6Var3.r().m()) {
                    r6Var3.r().H();
                }
                if (r6Var3.m()) {
                    r6Var3.l();
                }
                w6.T(r6Var3.o(), byteArray, 0, byteArray.length);
                m2.j("MicroMsg.WebSearch.BizCacheObj", "save bizCacheFile %s %d", r6Var3.o(), Integer.valueOf(byteArray.length));
            } else {
                m2.j("MicroMsg.WebSearch.BizCacheObj", "save bizCacheFile fail", null);
            }
        }
        int i28 = cVar.f305032a;
        if (i28 == 20 && (i16 = cVar.f305033b) == 0) {
            e3.b(i28, 1, cVar.f305037f, i16, 2, cVar.b(), 1);
        } else {
            e3.b(i28, 1, cVar.f305037f, cVar.f305033b, 1, "", 0);
        }
    }
}
