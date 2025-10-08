package com.tencent.mm.modelbase;

import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import oicq.wlogin_sdk.request.WUserSigInfo;
import oicq.wlogin_sdk.sharemem.WloginSigInfo;
import oicq.wlogin_sdk.tools.util;
import tq4.lf;

/* loaded from: classes11.dex */
public class q3 {

    /* renamed from: a, reason: collision with root package name */
    public final oicq.wlogin_sdk.request.c f66656a;

    /* renamed from: b, reason: collision with root package name */
    public long f66657b = 0;

    public q3() {
        this.f66656a = null;
        try {
            boolean z16 = x8.f182599a;
            System.currentTimeMillis();
            if (util.m(com.tencent.mm.sdk.platformtools.a3.f181960a).length == 0) {
                util.s(com.tencent.mm.sdk.platformtools.a3.f181960a, vn.w0.k().getBytes());
            }
            this.f66656a = new oicq.wlogin_sdk.request.c(com.tencent.mm.sdk.platformtools.a3.f181960a, lf.f366626g);
            util.f320195a = 1;
            util.f320196b = new p3(this);
            System.currentTimeMillis();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WtloginMgr", e16, "Failed initializing WtloginMgr.", new Object[0]);
        }
    }

    public void a(long j16) {
        long j17 = this.f66657b;
        if (j16 != j17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WtloginMgr", "dkwt clearUserWtInfo Error uin ReqUin:%d RespUin:%d", Long.valueOf(j17), Long.valueOf(j16));
            return;
        }
        try {
            this.f66656a.b(j16);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WtloginMgr", "dkwt clearUserWtInfo e:%s", e16.getMessage());
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WtloginMgr", "exception:%s", c4.c(e16));
        }
    }

    public byte[] b(long j16) {
        WUserSigInfo wUserSigInfo;
        long j17 = this.f66657b;
        if (j16 != j17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WtloginMgr", "dkwt getA2KeyByRespBuf Error uin ReqUin:%d RespUin:%d", Long.valueOf(j17), Long.valueOf(j16));
            return new byte[0];
        }
        try {
            WloginSigInfo wloginSigInfoA = this.f66656a.f320148a.a(j16, 522017402L);
            if (wloginSigInfoA == null) {
                wUserSigInfo = null;
            } else {
                WUserSigInfo wUserSigInfo2 = new WUserSigInfo();
                wUserSigInfo2.get_clone(wloginSigInfoA);
                wUserSigInfo = wUserSigInfo2;
            }
            return wUserSigInfo == null ? new byte[0] : wUserSigInfo._A2;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WtloginMgr", "dkwt getA2KeyByRespBuf e:%s", e16.getMessage());
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WtloginMgr", "exception:%s", c4.c(e16));
            return new byte[0];
        }
    }

    public byte[] c(long j16, String str) {
        long j17 = this.f66657b;
        if (j16 != j17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WtloginMgr", "dkwt getReqLoginBufbyVerifyImg Error uin ReqUin:%d RespUin:%d", Long.valueOf(j17), Long.valueOf(j16));
            return new byte[0];
        }
        try {
            return this.f66656a.a(j16, x8.K0(str) ? "****".getBytes() : str.getBytes());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WtloginMgr", "dkwt getReqLoginBufbyVerifyImg e:%s", e16.getMessage());
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WtloginMgr", "exception:%s", c4.c(e16));
            return new byte[0];
        }
    }

    public byte[] d(long j16, String str, boolean z16) {
        boolean z17 = yy0.o1.f440449a;
        boolean z18 = yy0.o1.f440449a;
        if (yy0.o1.f440467q == 10006) {
            int i16 = yy0.o1.f440468r;
            if (i16 == 1) {
                yy0.o1.f440468r = 0;
                return new byte[0];
            }
            if (i16 == 2) {
                return new byte[0];
            }
        }
        if (!z16) {
            try {
                if (rg0.j1.a()) {
                    if ((qy1.d.g().i("clicfg_wtlogin_buf_expr", 0, true, true) == 0) && !rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_MANUAL_AUTH_AS_QQ_ACCOUNT_BOOLEAN_SYNC, true)) {
                        return new byte[0];
                    }
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WtloginMgr", "dkwt getReqLoginBuf e:%s", e16.getMessage());
                boolean z19 = x8.f182599a;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WtloginMgr", "exception:%s", c4.c(e16));
                return new byte[0];
            }
        }
        this.f66657b = j16;
        byte[] bArrE = z16 ? null : this.f66656a.e(j16, 522017402L, 8256, oicq.wlogin_sdk.request.b.USER_WITH_A1, "");
        x8.M0(bArrE);
        return !x8.M0(bArrE) ? bArrE : this.f66656a.e(j16, 522017402L, 8256, oicq.wlogin_sdk.request.b.USER_WITH_MD5, new String(x8.h(str), KindaConfigCacheStg.SAVE_CHARSET));
    }

    public byte[] e(long j16) {
        long j17 = this.f66657b;
        if (j16 != j17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WtloginMgr", "dkwt getVerifyImg Error uin ReqUin:%d RespUin:%d", Long.valueOf(j17), Long.valueOf(j16));
            return new byte[0];
        }
        try {
            return this.f66656a.d(j16);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WtloginMgr", "dkwt getVerifyImg e:%s", e16.getMessage());
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WtloginMgr", "exception:%s", c4.c(e16));
            return new byte[0];
        }
    }

    public boolean f(long j16, byte[] bArr) {
        long j17 = this.f66657b;
        if (j16 != j17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WtloginMgr", "dkwt parseRespLoginBuf Error uin ReqUin:%d RespUin:%d", Long.valueOf(j17), Long.valueOf(j16));
            return false;
        }
        if (x8.M0(bArr)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WtloginMgr", "dkwt parseRespLoginBuf respBuf is null.", null);
            return false;
        }
        try {
            int iF = this.f66656a.f(bArr);
            int length = bArr.length;
            return iF == 0;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WtloginMgr", "dkwt parseRespLoginBuf e:%s", e16.getMessage());
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WtloginMgr", "exception:%s", c4.c(e16));
            return false;
        }
    }
}
