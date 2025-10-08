package eo0;

import android.os.Handler;
import android.os.Looper;
import com.tencent.maas.speech.MJAsyncSpeechSubmitResponseInfo;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import os0.s2;
import ph5.n0;
import zj0.s0;

/* loaded from: classes12.dex */
public final class j implements ko0.f {

    /* renamed from: a, reason: collision with root package name */
    public final s0 f222391a;

    /* renamed from: b, reason: collision with root package name */
    public final a f222392b;

    /* renamed from: c, reason: collision with root package name */
    public final ReentrantLock f222393c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f222394d;

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f222395e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f222396f;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f222397g;

    public j(s0 internalService, a listener) {
        kotlin.jvm.internal.o.g(internalService, "internalService");
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f222391a = internalService;
        this.f222392b = listener;
        this.f222393c = new ReentrantLock();
        this.f222394d = new Handler(Looper.getMainLooper());
        this.f222395e = new ConcurrentHashMap();
        this.f222396f = new HashMap();
        this.f222397g = new HashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // ko0.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(ko0.c r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: eo0.j.a(ko0.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ko0.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(java.lang.String r12, ko0.e r13, kotlin.coroutines.Continuation r14) throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r11 = this;
            boolean r12 = r14 instanceof eo0.c
            if (r12 == 0) goto L13
            r12 = r14
            eo0.c r12 = (eo0.c) r12
            int r0 = r12.f222370m
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r12.f222370m = r0
            goto L18
        L13:
            eo0.c r12 = new eo0.c
            r12.<init>(r11, r14)
        L18:
            java.lang.Object r14 = r12.f222368h
            uh5.a r0 = uh5.a.f373049d
            int r1 = r12.f222370m
            r2 = 1
            if (r1 == 0) goto L40
            if (r1 != r2) goto L38
            java.lang.Object r13 = r12.f222367g
            com.tencent.maas.speech.MJAsyncSpeechSubmitResponseInfo r13 = (com.tencent.maas.speech.MJAsyncSpeechSubmitResponseInfo) r13
            java.lang.Object r13 = r12.f222366f
            ko0.q r13 = (ko0.q) r13
            java.lang.Object r13 = r12.f222365e
            ko0.e r13 = (ko0.e) r13
            java.lang.Object r12 = r12.f222364d
            eo0.j r12 = (eo0.j) r12
            kotlin.ResultKt.throwOnFailure(r14)
            goto Lb6
        L38:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L40:
            kotlin.ResultKt.throwOnFailure(r14)
            ko0.s r14 = r13.f291763b
            r1 = r14
            ko0.q r1 = (ko0.q) r1
            java.lang.String r1 = r1.f291807b
            ko0.q r14 = (ko0.q) r14
            com.tencent.maas.speech.MJAsyncSpeechSubmitResponseInfo r4 = r14.f291809d
            if (r4 != 0) goto L5b
            r12 = 0
            java.lang.String r13 = "MJTTSTaskExecutor"
            java.lang.String r14 = "queryGroupResult: response == null"
            com.tencent.mm.sdk.platformtools.m2.e(r13, r14, r12)
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            return r12
        L5b:
            java.lang.String r1 = r14.f291806a
            java.lang.String r3 = r14.f291807b
            java.nio.ByteBuffer r10 = r11.e(r1, r3)
            if (r10 == 0) goto L79
            r10.rewind()
            java.lang.Object r6 = r14.f291810e
            java.lang.String r7 = r14.f291806a
            java.lang.String r8 = r14.f291807b
            java.lang.String r9 = r14.f291808c
            eo0.a r12 = r11.f222392b
            r5 = r12
            ho0.r r5 = (ho0.r) r5
            r5.a(r6, r7, r8, r9, r10)
            goto Lbc
        L79:
            r12.f222364d = r11
            r12.f222365e = r13
            r12.f222366f = r14
            r12.f222367g = r4
            r12.f222370m = r2
            th5.n r2 = new th5.n
            kotlin.coroutines.Continuation r12 = uh5.f.b(r12)
            r2.<init>(r12)
            ko0.s r12 = r13.f291763b
            ko0.q r12 = (ko0.q) r12
            java.lang.Object r5 = r12.f291810e
            int r12 = r1.length()
            float r12 = (float) r12
            r13 = 1092616192(0x41200000, float:10.0)
            float r12 = r12 / r13
            r13 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            if (r1 <= 0) goto La1
            r12 = r13
        La1:
            r13 = 1000(0x3e8, float:1.401E-42)
            float r13 = (float) r13
            float r13 = r13 * r12
            long r6 = (long) r13
            eo0.d r8 = new eo0.d
            r8.<init>(r11, r14, r2)
            r3 = r11
            r3.d(r4, r5, r6, r8)
            java.lang.Object r14 = r2.a()
            if (r14 != r0) goto Lb6
            return r0
        Lb6:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r2 = r14.booleanValue()
        Lbc:
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r2)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: eo0.j.b(java.lang.String, ko0.e, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void c(Object obj) {
        if (obj == null) {
            return;
        }
        ReentrantLock reentrantLock = this.f222393c;
        reentrantLock.lock();
        try {
            Integer num = (Integer) this.f222396f.remove(obj);
            if (num != null) {
                s0 s0Var = this.f222391a;
                int iIntValue = num.intValue();
                s2 s2Var = (s2) s0Var;
                synchronized (s2Var) {
                    if (!s2Var.f322031b) {
                        s2Var.f322030a.b(iIntValue);
                    }
                }
            }
            Runnable runnable = (Runnable) this.f222397g.remove(obj);
            if (runnable != null) {
                this.f222394d.removeCallbacksAndMessages(runnable);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // ko0.f
    public void cancel() {
        ReentrantLock reentrantLock = this.f222393c;
        reentrantLock.lock();
        HashMap map = this.f222396f;
        try {
            Set setKeySet = map.keySet();
            kotlin.jvm.internal.o.f(setKeySet, "<get-keys>(...)");
            Iterator it = n0.Q0(setKeySet).iterator();
            while (it.hasNext()) {
                c(it.next());
            }
            map.clear();
            this.f222394d.removeCallbacksAndMessages(null);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void d(MJAsyncSpeechSubmitResponseInfo mJAsyncSpeechSubmitResponseInfo, Object obj, long j16, di5.l lVar) {
        ReentrantLock reentrantLock = this.f222393c;
        reentrantLock.lock();
        try {
            f fVar = new f(this, mJAsyncSpeechSubmitResponseInfo, obj, lVar);
            this.f222397g.put(obj, fVar);
            this.f222394d.postDelayed(fVar, j16);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final ByteBuffer e(String str, String str2) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String str3 = str + str2;
        ConcurrentHashMap concurrentHashMap = this.f222395e;
        ByteBuffer byteBuffer = (ByteBuffer) concurrentHashMap.get(str3);
        if (byteBuffer == null) {
            r6 r6Var = new r6(go0.l.a("silk", str3));
            if (!r6Var.m() || r6Var.z() == 0) {
                byteBuffer = null;
            } else {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) r6Var.z());
                InputStream inputStreamD = w6.D(r6Var);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i16 = inputStreamD.read(bArr);
                        if (i16 == -1) {
                            break;
                        }
                        byteBufferAllocate.put(bArr, 0, i16);
                    }
                    ai5.b.a(inputStreamD, null);
                    byteBuffer = byteBufferAllocate;
                } finally {
                }
            }
        }
        if (byteBuffer != null) {
            concurrentHashMap.put(str3, byteBuffer);
        }
        return byteBuffer;
    }
}
