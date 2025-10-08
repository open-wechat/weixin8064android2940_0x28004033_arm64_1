package com.tencent.wechat.aff.brand_service;

import com.tencent.mm.autogen.events.BrandEcsTmplMsgChangeEvent;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import cv.n2;
import gu.j0;
import gu.r0;
import gu.v0;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import rd5.t0;

/* loaded from: classes12.dex */
class ZIDL_eRuvSxNiK {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f202661a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f202662b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f202663c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f202664d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f202665e = new ConcurrentHashMap();

    /* renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f202666f = new ConcurrentHashMap();

    static {
        new AtomicLong(0L);
    }

    private void ZIDL_AI(int i16) {
        this.f202661a.size();
        for (Map.Entry entry : this.f202661a.entrySet()) {
            ((ku.a) ((v) entry.getValue())).getClass();
            ku.h hVar = ku.h.f294039a;
            m2.j("MicroMsg.BrandEcsFlutterDigestHelper", "subscribeEvent: onDataChangeEvent", null);
            ku.h.f294041c.getClass();
            ((t0) t0.f344539d).h(new v0(i16), "BizFlutterDigestHelper");
        }
    }

    private void ZIDL_CI(boolean z16) {
        this.f202662b.size();
        for (Map.Entry entry : this.f202662b.entrySet()) {
            ((ku.c) ((z) entry.getValue())).getClass();
            ku.h hVar = ku.h.f294039a;
            m2.j("MicroMsg.BrandEcsFlutterDigestHelper", "subscribeEvent: onInitDoneEvent", null);
            ku.h.f294041c.getClass();
            m2.j("MicroMsg.BrandServiceNativeNotifyBridgeReceiver", "onInitDoneEvent dbInitDone=" + z16, null);
            n2.f206288g = z16;
            if (z16) {
                n2.f206287f = true;
                n2.f206290i = true;
                if (n2.f206291j) {
                    n2.f206291j = false;
                    new BrandEcsTmplMsgChangeEvent().e();
                }
            }
            if (z16) {
                if (r0.f256042x == null) {
                    m2.j("MicroMsg.BrandServiceMainCellExposeHelper", "do delayed expose nothing happened", null);
                } else {
                    m2.j("MicroMsg.BrandServiceMainCellExposeHelper", "do delayed expose delayedExposePos " + r0.f256041w + " delayedExposeDesc " + r0.f256040v, null);
                    ((t0) t0.f344539d).p(j0.f255949d);
                }
            }
        }
    }

    private void ZIDL_EI(int i16, int i17, int i18) {
        ConcurrentHashMap concurrentHashMap = this.f202663c;
        concurrentHashMap.size();
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            ((ku.d) ((y) entry.getValue())).getClass();
            ku.h hVar = ku.h.f294039a;
            m2.j("MicroMsg.BrandEcsFlutterDigestHelper", "subscribeEvent: onIDKeyEvent", null);
            ku.h.f294041c.getClass();
            ql3.f.INSTANCE.t(i16, i17, i18);
        }
    }

    private void ZIDL_GI(int i16, String str) {
        ConcurrentHashMap concurrentHashMap = this.f202664d;
        concurrentHashMap.size();
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            ((ku.e) ((a0) entry.getValue())).getClass();
            ku.h hVar = ku.h.f294039a;
            m2.j("MicroMsg.BrandEcsFlutterDigestHelper", "subscribeEvent: onKVEvent", null);
            ku.h.f294041c.getClass();
            g0.INSTANCE.kvStat(i16, str);
        }
    }

    private void ZIDL_II(long j16) {
        ConcurrentHashMap concurrentHashMap = this.f202665e;
        concurrentHashMap.size();
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            ((ku.f) ((x) entry.getValue())).getClass();
            ku.h hVar = ku.h.f294039a;
            m2.j("MicroMsg.BrandEcsFlutterDigestHelper", "subscribeEvent: onFirstScreenResortStartEvent", null);
            ku.h.f294041c.getClass();
            m2.j("MicroMsg.BrandServiceNativeNotifyBridgeReceiver", "onFirstScreenResortStartEvent taskId=0", null);
        }
    }

    private void ZIDL_JI(long j16) {
        ConcurrentHashMap concurrentHashMap = this.f202666f;
        concurrentHashMap.size();
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            ((ku.g) ((w) entry.getValue())).getClass();
            ku.h hVar = ku.h.f294039a;
            m2.j("MicroMsg.BrandEcsFlutterDigestHelper", "subscribeEvent: onFirstScreenResortEndEvent", null);
            ku.h.f294041c.getClass();
            m2.j("MicroMsg.BrandServiceNativeNotifyBridgeReceiver", "onFirstScreenResortEndEvent release ProcLife taskId=0", null);
        }
    }

    public native void ZIDL_B(long j16, int i16);

    public native void ZIDL_D(long j16, boolean z16);

    public native void ZIDL_F(long j16, int i16, int i17, int i18);

    public native void ZIDL_H(long j16, int i16, String str);

    public native void ZIDL_K(long j16, long j17);

    public native void ZIDL_L(long j16, long j17);

    public native void ZIDL_eRuvSxNiC(Object obj, String str, String str2);
}
