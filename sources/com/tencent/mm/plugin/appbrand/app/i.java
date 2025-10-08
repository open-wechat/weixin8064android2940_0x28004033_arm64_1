package com.tencent.mm.plugin.appbrand.app;

import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mm.plugin.appbrand.jsapi.cb;
import com.tencent.mm.plugin.appbrand.jsapi.db;
import com.tencent.mm.plugin.appbrand.jsapi.eb;

/* loaded from: classes8.dex */
public abstract class i {
    public static final com.tencent.mm.plugin.appbrand.jsapi.j0 a(int i16) {
        switch (i16) {
            case 63:
                return new r61.q();
            case 64:
                return new r61.p();
            case 251:
                return new com.tencent.mm.plugin.appbrand.jsapi.e8();
            case 406:
                return new db();
            case 407:
                return new cb();
            case 408:
                return new eb();
            case com.tencent.mm.plugin.appbrand.jsapi.appdownload.m0.CTRL_INDEX /* 442 */:
                return new com.tencent.mm.plugin.appbrand.jsapi.appdownload.m0();
            case 508:
                return new com.tencent.mm.plugin.appbrand.jsapi.profile.o();
            case com.tencent.mm.plugin.appbrand.jsapi.ua.CTRL_INDEX /* 678 */:
                return new com.tencent.mm.plugin.appbrand.jsapi.ua();
            case 711:
                return new com.tencent.mm.plugin.appbrand.jsapi.b6();
            case 763:
                return new com.tencent.mm.plugin.appbrand.jsapi.g5();
            case 764:
                return new com.tencent.mm.plugin.appbrand.jsapi.bizvideochannel.d();
            case com.tencent.mm.plugin.appbrand.jsapi.o8.CTRL_INDEX /* 865 */:
                return new com.tencent.mm.plugin.appbrand.jsapi.o8();
            case c51.a.CTRL_INDEX /* 867 */:
                return new c51.a();
            case com.tencent.mm.plugin.appbrand.jsapi.channels.r.CTRL_INDEX /* 968 */:
                return new com.tencent.mm.plugin.appbrand.jsapi.channels.r();
            case 969:
                return new com.tencent.mm.plugin.appbrand.jsapi.channels.d0();
            case 970:
                return new com.tencent.mm.plugin.appbrand.jsapi.channels.l();
            case 984:
                return new com.tencent.mm.plugin.appbrand.jsapi.channels.w();
            case 1001:
                return new com.tencent.mm.plugin.appbrand.jsapi.channels.z();
            case 1040:
                return new a51.d();
            case 1065:
                return new com.tencent.mm.plugin.appbrand.jsapi.channels.b0();
            case x31.b.CTRL_INDEX /* 1091 */:
                return new x31.b();
            case x31.j.CTRL_INDEX /* 1092 */:
                return new x31.j();
            case x31.g.CTRL_INDEX /* 1093 */:
                return new x31.g();
            case 1112:
                return new com.tencent.mm.plugin.appbrand.jsapi.channels.u();
            case x31.d.CTRL_INDEX /* 1180 */:
                return new x31.d();
            case TXLiteAVCode.WARNING_MICROPHONE_NOT_AUTHORIZED /* 1203 */:
                return new com.tencent.mm.plugin.appbrand.jsapi.profile.f();
            case 1331:
                return new com.tencent.mm.plugin.appbrand.jsapi.channels.e0();
            case 1339:
                return new com.tencent.mm.plugin.appbrand.jsapi.channels.x();
            case com.tencent.mm.plugin.appbrand.jsapi.advertise.b.CTRL_INDEX /* 1432 */:
                return new com.tencent.mm.plugin.appbrand.jsapi.advertise.b();
            case x31.c.CTRL_INDEX /* 1433 */:
                return new x31.c();
            case 65575:
                return new com.tencent.mm.plugin.appbrand.jsapi.advertise.a();
            case 66012:
                return new com.tencent.mm.plugin.appbrand.jsapi.advertise.f();
            case 66505:
                return new com.tencent.mm.plugin.appbrand.jsapi.channels.mbjsapi.h();
            case 66506:
                return new com.tencent.mm.plugin.appbrand.jsapi.channels.mbjsapi.f();
            case 66648:
                return new com.tencent.mm.plugin.appbrand.jsapi.channels.mbjsapi.g();
            default:
                return null;
        }
    }
}
