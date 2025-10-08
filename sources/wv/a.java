package wv;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import hu0.c3;
import hu0.h1;

@cv4.b
/* loaded from: classes14.dex */
public class a extends bv4.w implements xv.w, xv.u {
    public int Ba(String str, dm.g gVar) {
        return c3.Ka().t(str, gVar);
    }

    public boolean Ca() {
        int i16;
        h1 h1VarKa = c3.Ka();
        synchronized (h1VarKa.f264946o) {
            i16 = h1VarKa.f264947p;
        }
        return i16 == 0;
    }

    public String aa() {
        c3.Ka().getClass();
        return CdnLogic.createAeskey();
    }

    public String da(String str) {
        return c3.Ka().d(str);
    }

    public String fa(String str) {
        c3.Ka().getClass();
        return CdnLogic.calcMP4IdentifyMD5(w6.i(str, false));
    }

    public void ga(xv.v vVar) {
        h1 h1VarKa = c3.Ka();
        h1VarKa.f264954w = vVar;
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(h1VarKa.hashCode());
        objArr[1] = Integer.valueOf(vVar != null ? vVar.hashCode() : 0);
        m2.j("MicroMsg.CdnTransportEngine", "setMMPlayerDownloaderCallback hash[%d] onlineVideoCallback[%d]", objArr);
    }

    public void ma(dm.e eVar) {
        h1 h1VarKa = c3.Ka();
        h1VarKa.f264955x = eVar;
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(h1VarKa.hashCode());
        objArr[1] = Integer.valueOf(eVar != null ? eVar.hashCode() : 0);
        m2.j("MicroMsg.CdnTransportEngine", "mmPlayerPreloadCallback hash[%d] cdnTransCallback[%d]", objArr);
    }

    public void sa(xv.v vVar) {
        h1 h1VarKa = c3.Ka();
        h1VarKa.f264952u = vVar;
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(h1VarKa.hashCode());
        objArr[1] = Integer.valueOf(vVar != null ? vVar.hashCode() : 0);
        m2.j("MicroMsg.CdnTransportEngine", "set tp player cdn callback hash[%d] onlineVideoCallback[%d]", objArr);
    }

    public void ya(dm.e eVar) {
        h1 h1VarKa = c3.Ka();
        h1VarKa.f264939e = eVar;
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(h1VarKa.hashCode());
        objArr[1] = Integer.valueOf(eVar != null ? eVar.hashCode() : 0);
        m2.j("MicroMsg.CdnTransportEngine", "set tp player cdn callback hash[%d] cdnTransCallback[%d]", objArr);
    }
}
