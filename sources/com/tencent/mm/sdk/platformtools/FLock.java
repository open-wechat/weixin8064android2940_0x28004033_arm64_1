package com.tencent.mm.sdk.platformtools;

import java.io.IOException;
import java.util.Set;

/* loaded from: classes9.dex */
public class FLock {

    /* renamed from: a */
    public final com.tencent.mm.vfs.r6 f181921a;

    /* renamed from: b */
    public volatile int f181922b;

    static {
        try {
            Set set = eo.d0.f222277a;
            eo.b0.f222274a.b("wechatcommon");
        } catch (Throwable th6) {
            m2.n("MicroMsg.FLock", th6, "fail to load so.", new Object[0]);
        }
    }

    public FLock(String str, boolean z16) {
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(str));
        this.f181921a = null;
        this.f181922b = -1;
        if (r6Var.m()) {
            if (!r6Var.x()) {
                throw new IllegalArgumentException("target is not a file.");
            }
        } else {
            if (!z16) {
                throw new IllegalArgumentException("target is not exists or create failed.");
            }
            try {
                r6Var.k();
            } catch (IOException e16) {
                throw new IllegalStateException(e16);
            }
        }
        this.f181921a = r6Var;
    }

    private static native void nativeFree(int i16);

    private static native int nativeInit(String str);

    private static native int nativeLockRead(int i16, boolean z16);

    private static native int nativeLockWrite(int i16, boolean z16);

    private static native int nativeUnlock(int i16);

    public final synchronized int a() {
        if (!this.f181921a.m()) {
            try {
                this.f181921a.k();
            } catch (IOException unused) {
            }
            this.f181922b = -1;
        }
        if (this.f181922b == -1) {
            this.f181922b = nativeInit(this.f181921a.o());
        }
        return this.f181922b;
    }

    public synchronized void b() {
        int iA = a();
        while (true) {
            int iNativeLockRead = nativeLockRead(iA, true);
            if (iNativeLockRead != 4) {
                if (iNativeLockRead == 9) {
                    throw new IllegalStateException("bad file descriptor.");
                }
                if (iNativeLockRead != 11) {
                    if (iNativeLockRead == 22) {
                        throw new IllegalStateException("bad operation.");
                    }
                    if (iNativeLockRead == 46) {
                        throw new IllegalStateException("kernel lock spaces ran out.");
                    }
                }
            }
            try {
                Thread.sleep(0L);
            } catch (InterruptedException unused) {
            }
        }
    }

    public synchronized void c() {
        int iA = a();
        while (true) {
            int iNativeLockWrite = nativeLockWrite(iA, true);
            if (iNativeLockWrite != 4) {
                if (iNativeLockWrite == 9) {
                    throw new IllegalStateException("bad file descriptor.");
                }
                if (iNativeLockWrite != 11) {
                    if (iNativeLockWrite == 22) {
                        throw new IllegalStateException("bad operation.");
                    }
                    if (iNativeLockWrite == 46) {
                        throw new IllegalStateException("kernel lock spaces ran out.");
                    }
                }
            }
            try {
                Thread.sleep(0L);
            } catch (InterruptedException unused) {
            }
        }
    }

    public synchronized boolean d() {
        int iNativeLockWrite;
        int iA = a();
        while (true) {
            iNativeLockWrite = nativeLockWrite(iA, false);
            if (iNativeLockWrite != 4) {
                break;
            }
            try {
                Thread.sleep(0L);
            } catch (InterruptedException unused) {
            }
        }
        if (iNativeLockWrite == 9) {
            throw new IllegalStateException("bad file descriptor.");
        }
        if (iNativeLockWrite == 11) {
            return false;
        }
        if (iNativeLockWrite == 22) {
            throw new IllegalStateException("bad operation.");
        }
        if (iNativeLockWrite != 46) {
            return true;
        }
        throw new IllegalStateException("kernel lock spaces ran out.");
    }

    public synchronized void e() {
        if (this.f181922b == -1) {
            return;
        }
        try {
            int iNativeUnlock = nativeUnlock(this.f181922b);
            if (iNativeUnlock == 0) {
                synchronized (this) {
                    if (this.f181922b != -1) {
                        nativeFree(this.f181922b);
                        this.f181922b = -1;
                    }
                }
                return;
            }
            if (iNativeUnlock == 9) {
                throw new IllegalArgumentException(this.f181922b + " is not a valid fd.");
            }
            if (iNativeUnlock == 22) {
                throw new IllegalStateException("bad operation.");
            }
            throw new IllegalStateException("other err: " + iNativeUnlock);
        } catch (Throwable th6) {
            synchronized (this) {
                if (this.f181922b != -1) {
                    nativeFree(this.f181922b);
                    this.f181922b = -1;
                }
                throw th6;
            }
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
        e();
    }
}
