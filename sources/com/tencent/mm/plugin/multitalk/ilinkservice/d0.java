package com.tencent.mm.plugin.multitalk.ilinkservice;

import android.os.Looper;
import android.os.Process;
import android.util.SparseArray;
import com.tencent.mars.xlog.Xlog;
import com.tencent.wxmm.IConfCallBack;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedDeque;

/* loaded from: classes13.dex */
public class d0 implements IConfCallBack {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f140740a;

    public d0(f0 f0Var) {
        this.f140740a = f0Var;
    }

    @Override // com.tencent.wxmm.IConfCallBack
    public byte[] callBackFromConf(int i16, int i17, byte[] bArr) {
        byte[] bArrC;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNativeCallbackMgr", "hy: triggered native callback: %d, %d", Integer.valueOf(i16), Integer.valueOf(i17));
        f0 f0Var = this.f140740a;
        synchronized (f0Var) {
            HashSet hashSet = (HashSet) f0Var.f140773b.get(i16);
            if (hashSet == null || hashSet.size() <= 0) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Multitalk.ILinkNativeCallbackMgr", "hy: nobody's listening to event %d, what a pity!", Integer.valueOf(i16));
                bArrC = new byte[1];
            } else {
                ArrayList arrayList = new ArrayList(1);
                bArrC = new byte[1];
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    e0 e0Var = (e0) it.next();
                    if (e0Var != null) {
                        Object objA = e0Var.a(i17, e0Var.b(bArr));
                        if (objA != null) {
                            bArrC = e0Var.c(objA);
                        }
                        if (!e0Var.d()) {
                            arrayList.add(e0Var);
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkNativeCallbackMgr", "hy: event %d item or buffer is null! weired", Integer.valueOf(i16));
                    }
                }
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    hashSet.remove((e0) it5.next());
                }
            }
        }
        return bArrC;
    }

    @Override // com.tencent.wxmm.IConfCallBack
    public void callbackVideoFrame(int i16, ByteBuffer byteBuffer, int i17, int i18, int i19) {
        ByteBuffer byteBufferAllocateDirect;
        boolean z16;
        int i26;
        WeakReference weakReference;
        v4 v4Var = this.f140740a.f140774c;
        if (v4Var != null) {
            u73.j jVar = (u73.j) v4Var;
            f83.b bVar = jVar.f370773a.f370776b;
            int i27 = ((i17 * i18) * 3) / 2;
            SparseArray sparseArray = bVar.f227329e;
            ConcurrentLinkedDeque concurrentLinkedDeque = (ConcurrentLinkedDeque) sparseArray.get(i27);
            do {
                byteBufferAllocateDirect = (concurrentLinkedDeque == null || (weakReference = (WeakReference) concurrentLinkedDeque.poll()) == null) ? null : (ByteBuffer) weakReference.get();
                if ((concurrentLinkedDeque != null ? concurrentLinkedDeque.size() : 0) <= 0) {
                    break;
                }
            } while (byteBufferAllocateDirect == null);
            int i28 = bVar.f227330f;
            bVar.f227330f = i28 + 1;
            if (i28 % 200 == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MTR.BufferManager", "clear cache", null);
                sparseArray.clear();
            }
            if (byteBufferAllocateDirect == null) {
                if (bVar.f227331g > 70) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MTR.BufferManager", "cur buffer size " + bVar.f227331g, null);
                }
                byteBufferAllocateDirect = ByteBuffer.allocateDirect(i27);
            }
            f83.a aVar = new f83.a(bVar, null, byteBufferAllocateDirect, 1, null);
            if (System.currentTimeMillis() - aVar.f227324d <= 200) {
                z16 = aVar.f227325e;
            } else {
                aVar.a();
                z16 = false;
            }
            ByteBuffer byteBuffer2 = z16 ? aVar.f227322b : null;
            if (byteBuffer2 != null) {
                synchronized (byteBuffer2) {
                    byteBuffer2.clear();
                    byteBuffer.clear().limit(byteBuffer2.capacity());
                    byteBuffer2.put(byteBuffer);
                }
                u73.n nVar = jVar.f370773a;
                boolean z17 = (i19 & 128) == 128;
                u73.b bVar2 = nVar.f370775a;
                String strD = i4.INSTANCE.f140822f.d(i16);
                if (strD == null) {
                    strD = "";
                }
                String str = strD;
                if (!z17) {
                    i26 = -1;
                } else if ((i19 & 256) == 0) {
                    int i29 = (i19 & 512) == 0 ? 1 : 2;
                    if ((i19 & 1024) != 0) {
                        i29 += 2;
                    }
                    i26 = i29;
                } else {
                    i26 = 1;
                }
                ((com.tencent.mm.plugin.multitalk.model.w1) bVar2).a(new u73.c(str, aVar, i17, i18, z17, i26));
            }
        }
    }

    @Override // com.tencent.wxmm.IConfCallBack
    public void callbackWriteLog(int i16, String str, String str2, int i17, String str3, String str4, int i18) {
        com.tencent.mm.sdk.platformtools.o2 o2Var = com.tencent.mm.sdk.platformtools.m2.f182329b;
        if (i16 >= (o2Var != null ? o2Var.getLogLevel(0L) : 0)) {
            Xlog.logWrite2(i16, "CloudVoIPNative:" + str, str2, str3, Process.myTid(), Process.myPid(), Thread.currentThread().getId(), Looper.getMainLooper().getThread().getId(), str4);
        }
    }
}
