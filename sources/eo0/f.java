package eo0;

import com.tencent.maas.speech.MJAsyncSpeechSubmitResponseInfo;
import com.tencent.maas.speech.MJILinkAppRequest;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.concurrent.locks.ReentrantLock;
import os0.s2;
import zj0.s0;

/* loaded from: classes12.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j f222378d;

    /* renamed from: e */
    public final /* synthetic */ MJAsyncSpeechSubmitResponseInfo f222379e;

    /* renamed from: f */
    public final /* synthetic */ Object f222380f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f222381g;

    public f(j jVar, MJAsyncSpeechSubmitResponseInfo mJAsyncSpeechSubmitResponseInfo, Object obj, di5.l lVar) {
        this.f222378d = jVar;
        this.f222379e = mJAsyncSpeechSubmitResponseInfo;
        this.f222380f = obj;
        this.f222381g = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MJAsyncSpeechSubmitResponseInfo mJAsyncSpeechSubmitResponseInfo = this.f222379e;
        Object obj = this.f222380f;
        di5.l lVar = this.f222381g;
        j jVar = this.f222378d;
        ReentrantLock reentrantLock = jVar.f222393c;
        reentrantLock.lock();
        try {
            if (jVar.f222397g.containsKey(obj)) {
                String str = mJAsyncSpeechSubmitResponseInfo.f29983a;
                ByteBuffer byteBuffer = mJAsyncSpeechSubmitResponseInfo.f29986d;
                MJILinkAppRequest mJILinkAppRequest = new MJILinkAppRequest();
                HashSet hashSet = mJILinkAppRequest.f29999h;
                hashSet.add("commandID");
                mJILinkAppRequest.f29992a = 4481;
                hashSet.add("URL");
                mJILinkAppRequest.f29994c = "/ilink/ilinkapp/tts/query_asynctts";
                hashSet.add("timeoutMillis");
                mJILinkAppRequest.f29993b = 10000;
                hashSet.add("retryCount");
                mJILinkAppRequest.f29995d = 0;
                hashSet.add("limitFlow");
                mJILinkAppRequest.f29996e = false;
                hashSet.add("limitFrequency");
                mJILinkAppRequest.f29997f = false;
                com.tencent.maas.speech.a aVar = com.tencent.maas.speech.a.LongLink;
                hashSet.add(DownloadInfo.NETTYPE);
                mJILinkAppRequest.f29998g = aVar;
                s0 s0Var = jVar.f222391a;
                kotlin.jvm.internal.o.d(str);
                kotlin.jvm.internal.o.d(byteBuffer);
                ((s2) s0Var).a(str, mJILinkAppRequest, "", byteBuffer, new b(lVar, jVar, mJAsyncSpeechSubmitResponseInfo, obj));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
