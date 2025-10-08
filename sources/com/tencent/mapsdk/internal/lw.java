package com.tencent.mapsdk.internal;

import com.tencent.map.lib.models.DownloadPriority;
import java.io.Closeable;
import java.io.InputStream;
import java.util.Hashtable;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* loaded from: classes11.dex */
public final class lw {

    /* renamed from: b, reason: collision with root package name */
    public ExecutorService f31818b;

    /* renamed from: c, reason: collision with root package name */
    ExecutorService f31819c;

    /* renamed from: e, reason: collision with root package name */
    private lu f31821e;

    /* renamed from: a, reason: collision with root package name */
    public final Map<String, a> f31817a = new Hashtable();

    /* renamed from: d, reason: collision with root package name */
    final Set<lv> f31820d = new CopyOnWriteArraySet();

    /* renamed from: com.tencent.mapsdk.internal.lw$3, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f31830a;

        static {
            int[] iArr = new int[lx.values().length];
            f31830a = iArr;
            try {
                iArr[lx.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31830a[lx.CANCEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31830a[lx.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f31830a[lx.RUNNING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f31830a[lx.FINISH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public Runnable f31831a;

        /* renamed from: b, reason: collision with root package name */
        Future f31832b;

        /* renamed from: c, reason: collision with root package name */
        lu f31833c;

        /* renamed from: d, reason: collision with root package name */
        lx f31834d;

        private a() {
        }

        public /* synthetic */ a(byte b16) {
            this();
        }

        public final boolean a() {
            return this.f31834d == lx.CANCEL;
        }

        public final synchronized void b() {
            if (this.f31834d == lx.START) {
                this.f31834d = lx.RUNNING;
            }
        }

        public final synchronized void c() {
            if (this.f31834d == null) {
                return;
            }
            Future future = this.f31832b;
            if (future != null) {
                future.cancel(true);
            }
            lu luVar = this.f31833c;
            if (luVar != null) {
                luVar.a();
            }
            this.f31834d = lx.CANCEL;
        }

        public final synchronized void d() {
            lx lxVar = this.f31834d;
            if (lxVar != null && lxVar != lx.RUNNING) {
                c();
            }
        }

        public final synchronized void e() {
            lx lxVar = this.f31834d;
            if (lxVar == lx.RUNNING || lxVar == lx.FINISH) {
                this.f31834d = lx.FINISH;
            }
        }

        public final synchronized void f() {
            lx lxVar = this.f31834d;
            if (lxVar != lx.FINISH && lxVar != lx.CANCEL) {
                this.f31834d = lx.ERROR;
            }
        }

        public final String toString() {
            StringBuffer stringBuffer = new StringBuffer("RequestBody{runnable=");
            stringBuffer.append(this.f31831a);
            stringBuffer.append(", requestFuture=");
            stringBuffer.append(this.f31832b);
            stringBuffer.append(", executor=");
            stringBuffer.append(this.f31833c);
            stringBuffer.append(", status=");
            stringBuffer.append(this.f31834d);
            stringBuffer.append('}');
            return stringBuffer.toString();
        }

        public final synchronized void a(ExecutorService executorService) {
            if (this.f31834d == null && this.f31831a != null && executorService != null && !ht.a(executorService)) {
                this.f31834d = lx.START;
                this.f31832b = executorService.submit(this.f31831a);
            }
        }
    }

    private Runnable c(String str) {
        a aVar = this.f31817a.get(str);
        if (aVar != null) {
            return aVar.f31831a;
        }
        return null;
    }

    private void a(ExecutorService executorService) {
        this.f31818b = executorService;
    }

    public final void b(lv lvVar) {
        this.f31820d.remove(lvVar);
    }

    private synchronized void b() {
        this.f31821e = null;
        ExecutorService executorService = this.f31818b;
        if (executorService != null) {
            executorService.shutdownNow();
            this.f31818b = null;
        }
        ExecutorService executorService2 = this.f31819c;
        if (executorService2 != null) {
            executorService2.shutdownNow();
            this.f31819c = null;
        }
        this.f31820d.clear();
    }

    public final void a(lv lvVar) {
        if (lvVar != null) {
            this.f31820d.remove(lvVar);
            this.f31820d.add(lvVar);
        }
    }

    public final synchronized void a() {
        b();
    }

    public final synchronized void a(String str, lu luVar) {
        a(str, luVar, DownloadPriority.NONE.getValue());
    }

    public final synchronized void a(final String str, final lu luVar, final int i16) {
        if (luVar == null) {
            return;
        }
        ExecutorService executorService = this.f31818b;
        if (executorService == null || ht.a(executorService)) {
            this.f31818b = ht.c();
        }
        try {
            if (!ht.a(this.f31818b)) {
                a aVar = new a((byte) 0);
                this.f31817a.put(str, aVar);
                aVar.f31831a = new Runnable() { // from class: com.tencent.mapsdk.internal.lw.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        a aVar2;
                        byte[] bArrF;
                        lw lwVar = lw.this;
                        String str2 = str;
                        lu luVar2 = luVar;
                        int i17 = i16;
                        try {
                            try {
                                if (DownloadPriority.get(i17) != DownloadPriority.NONE) {
                                    Thread.currentThread().setPriority(DownloadPriority.getThreadPriority(i17));
                                }
                                aVar2 = lwVar.f31817a.get(str2);
                            } catch (Exception unused) {
                                aVar2 = null;
                            }
                            try {
                                if (aVar2 == null) {
                                    lwVar.a(str2, (byte[]) null, lx.ERROR);
                                    return;
                                }
                                if (aVar2.a()) {
                                    lwVar.a(str2, (byte[]) null, lx.CANCEL);
                                    return;
                                }
                                InputStream inputStreamE = luVar2.e(str2);
                                lwVar.a(str2, (byte[]) null, aVar2.f31834d);
                                aVar2.b();
                                lx lxVar = aVar2.f31834d;
                                if (inputStreamE != null) {
                                    bArrF = new byte[102400];
                                    while (bArrF.length != 0) {
                                        bArrF = kt.a(inputStreamE);
                                        if (bArrF == null) {
                                            throw new IllegalStateException("\u4e0b\u8f7d\u8fc7\u7a0b\u8bfb\u53d6\u5931\u8d25");
                                        }
                                        lwVar.a(str2, bArrF, lxVar);
                                        if (aVar2.a()) {
                                            lwVar.a(str2, (byte[]) null, lx.CANCEL);
                                            return;
                                        }
                                    }
                                    kt.a((Closeable) inputStreamE);
                                } else {
                                    bArrF = luVar2.f(str2);
                                    if (bArrF != null && bArrF.length == 0) {
                                        bArrF = null;
                                    }
                                }
                                if (aVar2.a()) {
                                    lwVar.a(str2, (byte[]) null, lx.CANCEL);
                                } else {
                                    aVar2.e();
                                    lwVar.a(str2, bArrF, aVar2.f31834d);
                                }
                            } catch (Exception unused2) {
                                if (aVar2 != null) {
                                    aVar2.f();
                                }
                                lwVar.a(str2, (byte[]) null, aVar2 != null ? aVar2.f31834d : lx.ERROR);
                            }
                        } finally {
                            luVar2.b();
                        }
                    }
                };
                aVar.f31833c = luVar;
                aVar.a(this.f31818b);
            }
        } catch (IllegalMonitorStateException unused) {
        }
    }

    public final synchronized void b(String str) {
        a aVarRemove = this.f31817a.remove(str);
        if (aVarRemove != null) {
            aVarRemove.c();
        }
    }

    private void b(String str, lu luVar, int i16) {
        a aVar;
        byte[] bArrF;
        try {
            try {
                if (DownloadPriority.get(i16) != DownloadPriority.NONE) {
                    Thread.currentThread().setPriority(DownloadPriority.getThreadPriority(i16));
                }
                aVar = this.f31817a.get(str);
            } finally {
                luVar.b();
            }
        } catch (Exception unused) {
            aVar = null;
        }
        try {
            if (aVar == null) {
                a(str, (byte[]) null, lx.ERROR);
                return;
            }
            if (aVar.a()) {
                a(str, (byte[]) null, lx.CANCEL);
                return;
            }
            InputStream inputStreamE = luVar.e(str);
            a(str, (byte[]) null, aVar.f31834d);
            aVar.b();
            lx lxVar = aVar.f31834d;
            if (inputStreamE != null) {
                bArrF = new byte[102400];
                while (bArrF.length != 0) {
                    bArrF = kt.a(inputStreamE);
                    if (bArrF != null) {
                        a(str, bArrF, lxVar);
                        if (aVar.a()) {
                            a(str, (byte[]) null, lx.CANCEL);
                            return;
                        }
                    } else {
                        throw new IllegalStateException("\u4e0b\u8f7d\u8fc7\u7a0b\u8bfb\u53d6\u5931\u8d25");
                    }
                }
                kt.a((Closeable) inputStreamE);
            } else {
                bArrF = luVar.f(str);
                if (bArrF != null && bArrF.length == 0) {
                    bArrF = null;
                }
            }
            if (aVar.a()) {
                a(str, (byte[]) null, lx.CANCEL);
            } else {
                aVar.e();
                a(str, bArrF, aVar.f31834d);
            }
        } catch (Exception unused2) {
            if (aVar != null) {
                aVar.f();
            }
            a(str, (byte[]) null, aVar != null ? aVar.f31834d : lx.ERROR);
        }
    }

    public final synchronized void a(String str) {
        a aVarRemove = this.f31817a.remove(str);
        if (aVarRemove != null) {
            aVarRemove.d();
        }
    }

    public final void a(final String str, final byte[] bArr, final lx lxVar) {
        if (this.f31820d.isEmpty() || lxVar == null) {
            return;
        }
        ExecutorService executorService = this.f31819c;
        if (executorService == null || ht.a(executorService)) {
            this.f31819c = ht.b();
        }
        if (this.f31819c.isShutdown()) {
            return;
        }
        this.f31819c.execute(new Runnable() { // from class: com.tencent.mapsdk.internal.lw.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    for (lv lvVar : lw.this.f31820d) {
                        if (!lw.this.f31819c.isShutdown() && !lw.this.f31819c.isTerminated()) {
                            lvVar.a(str, lxVar);
                            int i16 = AnonymousClass3.f31830a[lxVar.ordinal()];
                            if (i16 == 1) {
                                lvVar.a(str);
                            } else if (i16 == 2) {
                                lvVar.b(str);
                                lvVar.a(str, bArr);
                            } else if (i16 == 3 || i16 == 4) {
                                if (bArr == null) {
                                    lvVar.d(str);
                                }
                                lvVar.a(str, bArr);
                            } else if (i16 == 5) {
                                if (bArr == null) {
                                    lvVar.d(str);
                                }
                                lvVar.a(str, bArr);
                                lvVar.c(str);
                            }
                        }
                        return;
                    }
                } catch (Exception unused) {
                }
            }
        });
    }

    private static /* synthetic */ void a(lw lwVar, String str, lu luVar, int i16) {
        a aVar;
        byte[] bArrF;
        try {
            try {
                if (DownloadPriority.get(i16) != DownloadPriority.NONE) {
                    Thread.currentThread().setPriority(DownloadPriority.getThreadPriority(i16));
                }
                aVar = lwVar.f31817a.get(str);
            } finally {
                luVar.b();
            }
        } catch (Exception unused) {
            aVar = null;
        }
        try {
            if (aVar == null) {
                lwVar.a(str, (byte[]) null, lx.ERROR);
                return;
            }
            if (aVar.a()) {
                lwVar.a(str, (byte[]) null, lx.CANCEL);
                return;
            }
            InputStream inputStreamE = luVar.e(str);
            lwVar.a(str, (byte[]) null, aVar.f31834d);
            aVar.b();
            lx lxVar = aVar.f31834d;
            if (inputStreamE != null) {
                bArrF = new byte[102400];
                while (bArrF.length != 0) {
                    bArrF = kt.a(inputStreamE);
                    if (bArrF != null) {
                        lwVar.a(str, bArrF, lxVar);
                        if (aVar.a()) {
                            lwVar.a(str, (byte[]) null, lx.CANCEL);
                            return;
                        }
                    } else {
                        throw new IllegalStateException("\u4e0b\u8f7d\u8fc7\u7a0b\u8bfb\u53d6\u5931\u8d25");
                    }
                }
                kt.a((Closeable) inputStreamE);
            } else {
                bArrF = luVar.f(str);
                if (bArrF != null && bArrF.length == 0) {
                    bArrF = null;
                }
            }
            if (aVar.a()) {
                lwVar.a(str, (byte[]) null, lx.CANCEL);
            } else {
                aVar.e();
                lwVar.a(str, bArrF, aVar.f31834d);
            }
        } catch (Exception unused2) {
            if (aVar != null) {
                aVar.f();
            }
            lwVar.a(str, (byte[]) null, aVar != null ? aVar.f31834d : lx.ERROR);
        }
    }
}
