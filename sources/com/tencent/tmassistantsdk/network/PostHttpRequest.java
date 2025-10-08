package com.tencent.tmassistantsdk.network;

import com.qq.taf.jce.JceStruct;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.tmassistantsdk.util.TMLog;
import org.apache.http.client.methods.HttpPost;
import rd5.t0;

/* loaded from: classes11.dex */
public abstract class PostHttpRequest {
    static final String REQUEST_SERVER_URL = "http://" + w9.a(R.string.fy6) + "/";
    static final String TAG = "BaseHttpRequest";
    HttpPost mHttpPost = null;

    /* renamed from: com.tencent.tmassistantsdk.network.PostHttpRequest$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ JceStruct val$sendRequest;

        public AnonymousClass1(JceStruct jceStruct) {
            jceStruct = jceStruct;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:147:0x011c  */
        /* JADX WARN: Type inference failed for: r4v4, types: [org.apache.http.client.methods.HttpPost] */
        /* JADX WARN: Type inference failed for: r5v2, types: [org.apache.http.HttpEntity, org.apache.http.entity.ByteArrayEntity] */
        /* JADX WARN: Type inference failed for: r5v3 */
        /* JADX WARN: Type inference failed for: r5v8, types: [org.apache.http.client.HttpClient] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 292
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.tmassistantsdk.network.PostHttpRequest.AnonymousClass1.run():void");
        }
    }

    public synchronized void cancleRequest() {
        HttpPost httpPost = this.mHttpPost;
        if (httpPost != null && !httpPost.isAborted()) {
            TMLog.i(TAG, "BaseHttpRequest:" + this + " cancleRequest");
            try {
                try {
                    this.mHttpPost.abort();
                } catch (Exception e16) {
                    m2.n(TAG, e16, "", new Object[0]);
                }
            } finally {
                this.mHttpPost = null;
            }
        }
    }

    public abstract void onFinished(JceStruct jceStruct, JceStruct jceStruct2, int i16);

    public synchronized boolean sendRequest(JceStruct jceStruct) {
        if (jceStruct == null) {
            return false;
        }
        if (this.mHttpPost != null) {
            return false;
        }
        ((t0) t0.f344539d).p(new Runnable() { // from class: com.tencent.tmassistantsdk.network.PostHttpRequest.1
            final /* synthetic */ JceStruct val$sendRequest;

            public AnonymousClass1(JceStruct jceStruct2) {
                jceStruct = jceStruct2;
            }

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                /*
                    Method dump skipped, instructions count: 292
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.tmassistantsdk.network.PostHttpRequest.AnonymousClass1.run():void");
            }
        });
        return false;
    }
}
