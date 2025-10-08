package com.tencent.mm.plugin.appbrand.jsapi.webrtc;

import com.tencent.mm.plugin.downloader.model.g1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class f0 implements g1 {

    /* renamed from: d */
    public final /* synthetic */ h0 f78893d;

    public f0(h0 h0Var) {
        this.f78893d = h0Var;
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void b(long j16, int i16, boolean z16) {
        h0 h0Var = this.f78893d;
        if (((ConcurrentHashMap) h0Var.f78904d).containsKey(Long.valueOf(j16))) {
            m2.e("MicroMsg.SRDownloadFile", "down fail, id:%d errCode:%d", Long.valueOf(j16), Integer.valueOf(i16));
            g0 g0Var = (g0) ((ConcurrentHashMap) h0Var.f78904d).get(Long.valueOf(j16));
            if (((ConcurrentHashMap) h0Var.f78905e).containsKey(g0Var.f78896a)) {
                ((ConcurrentHashMap) h0Var.f78905e).remove(g0Var.f78896a);
            }
            ((ConcurrentHashMap) h0Var.f78904d).remove(Long.valueOf(j16));
            a aVar = g0Var.f78898c;
            if (aVar != null) {
                ((q) aVar).a(1);
            }
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void f(long j16, String str, boolean z16) {
        h0 h0Var = this.f78893d;
        if (((ConcurrentHashMap) h0Var.f78904d).containsKey(Long.valueOf(j16))) {
            g0 g0Var = (g0) ((ConcurrentHashMap) h0Var.f78904d).get(Long.valueOf(j16));
            if (((ConcurrentHashMap) h0Var.f78905e).containsKey(g0Var.f78896a)) {
                ((ConcurrentHashMap) h0Var.f78905e).remove(g0Var.f78896a);
            }
            boolean zK0 = x8.K0(str);
            a aVar = g0Var.f78898c;
            if (zK0) {
                ((ConcurrentHashMap) h0Var.f78904d).remove(Long.valueOf(j16));
                if (aVar != null) {
                    ((q) aVar).a(1);
                    return;
                }
                return;
            }
            if (!g0Var.f78897b.equals(yj.k.b(str))) {
                m2.e("MicroMsg.SRDownloadFile", "MD5 error!", null);
                ((ConcurrentHashMap) h0Var.f78904d).remove(Long.valueOf(j16));
                if (aVar != null) {
                    ((q) aVar).a(2);
                    return;
                }
                return;
            }
            ((ConcurrentHashMap) h0Var.f78904d).remove(Long.valueOf(j16));
            String strF = vj0.b.f();
            m2.j("MicroMsg.SRDownloadFile", "download success, path:%s", str);
            z7 z7VarA = z7.a(strF);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                z2 z2VarO2 = a3.f199467a.o(z7VarA, z2VarO);
                if (z2VarO2.a()) {
                    z2VarO2.f199952a.t(z2VarO2.f199953b);
                }
            }
            try {
                if (w6.R(w6.i(str, false), strF) < 0) {
                    m2.e("MicroMsg.SRDownloadFile", "unzip error!", null);
                    if (aVar != null) {
                        ((q) aVar).a(3);
                        return;
                    }
                    return;
                }
                if (aVar != null) {
                    q qVar = (q) aVar;
                    qVar.getClass();
                    JsApiRequestSRFile$GetDownloadStatus jsApiRequestSRFile$GetDownloadStatus = new JsApiRequestSRFile$GetDownloadStatus(0);
                    com.tencent.mm.ipcinvoker.r rVar = qVar.f78924a;
                    if (rVar != null) {
                        rVar.a(jsApiRequestSRFile$GetDownloadStatus);
                    }
                }
                m2.e("MicroMsg.SRDownloadFile", "download Success", null);
            } catch (Exception e16) {
                if (aVar != null) {
                    ((q) aVar).a(4);
                }
                m2.n("MicroMsg.SRDownloadFile", e16, "", new Object[0]);
                m2.j("MicroMsg.SRDownloadFile", "download Fail, in exception", null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void l(long j16) {
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void n(long j16, String str, long j17, long j18) {
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void o(long j16, String str) {
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void p(long j16) {
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void q(long j16, String str) {
        m2.j("MicroMsg.SRDownloadFile", "onTaskStarted id:%s savedFilePath:%s", Long.valueOf(j16), str);
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void r(long j16) {
        h0 h0Var = this.f78893d;
        if (((ConcurrentHashMap) h0Var.f78904d).containsKey(Long.valueOf(j16))) {
            g0 g0Var = (g0) ((ConcurrentHashMap) h0Var.f78904d).get(Long.valueOf(j16));
            if (((ConcurrentHashMap) h0Var.f78905e).containsKey(g0Var.f78896a)) {
                ((ConcurrentHashMap) h0Var.f78905e).remove(g0Var.f78896a);
            }
            ((ConcurrentHashMap) h0Var.f78904d).remove(Long.valueOf(j16));
        }
    }
}
