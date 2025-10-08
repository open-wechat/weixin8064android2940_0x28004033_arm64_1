package eo0;

import com.tencent.maas.speech.MJILinkAppRequest;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.nio.ByteBuffer;
import os0.s2;
import zj0.s0;

/* loaded from: classes12.dex */
public final class x implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a0 f222443d;

    /* renamed from: e */
    public final /* synthetic */ String f222444e;

    /* renamed from: f */
    public final /* synthetic */ long f222445f;

    /* renamed from: g */
    public final /* synthetic */ float f222446g;

    /* renamed from: h */
    public final /* synthetic */ ByteBuffer f222447h;

    /* renamed from: i */
    public final /* synthetic */ di5.l f222448i;

    public x(a0 a0Var, String str, long j16, float f16, ByteBuffer byteBuffer, di5.l lVar) {
        this.f222443d = a0Var;
        this.f222444e = str;
        this.f222445f = j16;
        this.f222446g = f16;
        this.f222447h = byteBuffer;
        this.f222448i = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a0 a0Var = this.f222443d;
        String submitTaskID = this.f222444e;
        long j16 = this.f222445f;
        float f16 = this.f222446g;
        ByteBuffer contextBuff = this.f222447h;
        di5.l lVar = this.f222448i;
        a0Var.getClass();
        MJILinkAppRequest mJILinkAppRequest = new MJILinkAppRequest();
        mJILinkAppRequest.f29999h.add("commandID");
        mJILinkAppRequest.f29992a = 4502;
        mJILinkAppRequest.f29999h.add("URL");
        mJILinkAppRequest.f29994c = "/ilink/ilinkapp/maas/materials/list";
        mJILinkAppRequest.f29999h.add("timeoutMillis");
        mJILinkAppRequest.f29993b = 10000;
        mJILinkAppRequest.f29999h.add("retryCount");
        mJILinkAppRequest.f29995d = 0;
        mJILinkAppRequest.f29999h.add("limitFlow");
        mJILinkAppRequest.f29996e = false;
        mJILinkAppRequest.f29999h.add("limitFrequency");
        mJILinkAppRequest.f29997f = false;
        com.tencent.maas.speech.a aVar = com.tencent.maas.speech.a.LongLink;
        mJILinkAppRequest.f29999h.add(DownloadInfo.NETTYPE);
        mJILinkAppRequest.f29998g = aVar;
        s0 s0Var = a0Var.f222356a;
        t tVar = new t(lVar, a0Var, submitTaskID, j16, f16);
        s2 s2Var = (s2) s0Var;
        s2Var.getClass();
        kotlin.jvm.internal.o.g(submitTaskID, "submitTaskID");
        kotlin.jvm.internal.o.g(contextBuff, "contextBuff");
        synchronized (s2Var) {
            if (s2Var.f322031b) {
                return;
            }
            s2Var.f322030a.c(submitTaskID, mJILinkAppRequest, "queryasyncvrlftransv2", contextBuff, tVar);
        }
    }
}
