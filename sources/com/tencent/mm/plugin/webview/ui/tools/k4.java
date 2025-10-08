package com.tencent.mm.plugin.webview.ui.tools;

import java.util.LinkedList;

/* loaded from: classes.dex */
public class k4 implements com.tencent.mm.plugin.downloader.model.g1 {
    public final ns1.c a(long j16) {
        ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
        os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j16);
        ns1.c cVar = new ns1.c();
        cVar.a(aVarC);
        return cVar;
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void b(long j16, int i16, boolean z16) {
        if (((LinkedList) WebViewDownloadUI.K).contains(Long.valueOf(j16))) {
            hx.t1 t1Var = (hx.t1) bv4.n0.c(hx.t1.class);
            ns1.c cVarA = a(j16);
            ((gx.r1) t1Var).getClass();
            ns1.b.c(8, cVarA);
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void f(long j16, String str, boolean z16) {
        if (((LinkedList) WebViewDownloadUI.K).contains(Long.valueOf(j16))) {
            hx.t1 t1Var = (hx.t1) bv4.n0.c(hx.t1.class);
            ns1.c cVarA = a(j16);
            ((gx.r1) t1Var).getClass();
            ns1.b.c(3, cVarA);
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
        if (((LinkedList) WebViewDownloadUI.K).contains(Long.valueOf(j16))) {
            hx.t1 t1Var = (hx.t1) bv4.n0.c(hx.t1.class);
            ns1.c cVarA = a(j16);
            ((gx.r1) t1Var).getClass();
            ns1.b.c(7, cVarA);
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void p(long j16) {
        if (((LinkedList) WebViewDownloadUI.K).contains(Long.valueOf(j16))) {
            hx.t1 t1Var = (hx.t1) bv4.n0.c(hx.t1.class);
            ns1.c cVarA = a(j16);
            ((gx.r1) t1Var).getClass();
            ns1.b.c(6, cVarA);
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void q(long j16, String str) {
        if (((LinkedList) WebViewDownloadUI.K).contains(Long.valueOf(j16))) {
            hx.t1 t1Var = (hx.t1) bv4.n0.c(hx.t1.class);
            ns1.c cVarA = a(j16);
            ((gx.r1) t1Var).getClass();
            ns1.b.c(1, cVarA);
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void r(long j16) {
        if (((LinkedList) WebViewDownloadUI.K).contains(Long.valueOf(j16))) {
            hx.t1 t1Var = (hx.t1) bv4.n0.c(hx.t1.class);
            ns1.c cVarA = a(j16);
            ((gx.r1) t1Var).getClass();
            ns1.b.c(2, cVarA);
        }
    }
}
