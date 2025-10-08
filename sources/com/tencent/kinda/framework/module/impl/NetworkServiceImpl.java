package com.tencent.kinda.framework.module.impl;

import com.tencent.kinda.gen.KCgi;
import com.tencent.kinda.gen.KNetworkMockManager;
import com.tencent.kinda.gen.KNetworkService;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.network.o;
import com.tencent.mm.network.s;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import rg0.j1;
import tq4.lf;
import vn.q;
import vn.w0;
import wq4.jd;

/* loaded from: classes10.dex */
public class NetworkServiceImpl implements KNetworkService {
    private static final String TAG = "MicroMsg.WXPNetworkServiceImpl";

    private byte[] getBaseRequestOnError(int i16) {
        try {
            byte[] bArr = {0, 1};
            jd jdVar = new jd();
            jdVar.f402286g = lf.f366626g;
            jdVar.f402285f = new g(bArr, 0, 2);
            jdVar.f402287h = new g(bArr, 0, 2);
            jdVar.f402288i = i16;
            jdVar.f402283d = new g(bArr, 0, 2);
            jdVar.f402284e = j1.b().h();
            return jdVar.toByteArray();
        } catch (IOException e16) {
            m2.n(TAG, e16, "", new Object[0]);
            return new byte[0];
        }
    }

    @Override // com.tencent.kinda.gen.KNetworkService
    public byte[] getBaseRequest(int i16) {
        jd jdVar = new jd();
        byte[] baseRequestOnError = getBaseRequestOnError(i16);
        s1 s1Var = j1.n().f345592b;
        if (s1Var == null) {
            m2.n(TAG, new Throwable(), "kernel().network().getNetSceneQueue() return null!!", new Object[0]);
            return baseRequestOnError;
        }
        s sVar = s1Var.f66669d;
        if (sVar == null) {
            m2.n(TAG, new Throwable(), "netSceneQueue.getDispatcher() return null!!", new Object[0]);
            return baseRequestOnError;
        }
        o oVarB = sVar.B();
        if (oVarB == null) {
            m2.n(TAG, new Throwable(), "dispatcher.getAccInfo() return null!!", new Object[0]);
            return baseRequestOnError;
        }
        jdVar.f402286g = lf.f366626g;
        jdVar.f402288i = i16;
        jdVar.f402284e = oVarB.getUin();
        j1.b().h();
        oVarB.getUin();
        oVarB.getUsername();
        oVarB.o();
        oVarB.isLogin();
        g gVarB = g.b(w0.k().getBytes());
        jdVar.f402285f = gVarB;
        if (gVarB.f181696a.length >= 16) {
            gVarB.f(16);
            jdVar.f402285f = gVarB;
        }
        g gVarB2 = g.b(q.f384892a.getBytes());
        jdVar.f402287h = gVarB2;
        if (gVarB2.f181696a.length >= 132) {
            gVarB2.f(132);
            jdVar.f402287h = gVarB2;
        }
        try {
            jdVar.f402283d = g.a(new String("\u0000"), rv.f32703b);
        } catch (Exception e16) {
            m2.e(TAG, e16.getLocalizedMessage(), null);
        }
        try {
            byte[] byteArray = jdVar.toByteArray();
            int length = byteArray.length;
            return byteArray;
        } catch (IOException e17) {
            m2.n(TAG, e17, "", new Object[0]);
            e17.getMessage();
            return baseRequestOnError;
        }
    }

    @Override // com.tencent.kinda.gen.KNetworkService
    public void invoke(KCgi kCgi, KNetworkMockManager kNetworkMockManager) {
        Thread.currentThread();
        Thread.currentThread().getId();
        j1.n().f345592b.g(new WXPNetSceneBase(kCgi.getCgiId(), kCgi.getCgiId(), kCgi.getCgiUrl(), kCgi.getChannelType(), kCgi.getTimeout(), kCgi.getRetryCount(), kCgi.getRequestData(), kCgi, kNetworkMockManager));
        kCgi.getCgiUrl();
    }
}
