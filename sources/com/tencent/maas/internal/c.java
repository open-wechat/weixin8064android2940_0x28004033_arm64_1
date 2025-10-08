package com.tencent.maas.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.maas.internal.NativeCallbackManager;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes12.dex */
public class c extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NativeCallbackManager f29662a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(NativeCallbackManager nativeCallbackManager, Looper looper) {
        super(looper);
        this.f29662a = nativeCallbackManager;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        a aVar;
        if (message.what == 1000001) {
            int i16 = message.arg1;
            NativeCallbackManager nativeCallbackManager = this.f29662a;
            ReentrantReadWriteLock.ReadLock lock = nativeCallbackManager.mCallbackMapLock.readLock();
            lock.lock();
            try {
                aVar = (a) nativeCallbackManager.mCallbackMap.get(i16);
                lock.unlock();
            } catch (Exception unused) {
                lock.unlock();
                aVar = null;
            } catch (Throwable th6) {
                lock.unlock();
                throw th6;
            }
            if (aVar == null) {
                return;
            }
            aVar.invoke((NativeCallbackManager.CallbackArgs) message.obj);
            if (aVar.callOnce) {
                ReentrantReadWriteLock.WriteLock writeLock = nativeCallbackManager.mCallbackMapLock.writeLock();
                writeLock.lock();
                try {
                    nativeCallbackManager.mCallbackMap.remove(i16);
                    int i17 = nativeCallbackManager.mProgressCallbackMap.get(i16, -1);
                    if (i17 != -1) {
                        nativeCallbackManager.mCallbackMap.remove(i17);
                    }
                } catch (Exception unused2) {
                } catch (Throwable th7) {
                    writeLock.unlock();
                    throw th7;
                }
                writeLock.unlock();
            }
        }
    }
}
