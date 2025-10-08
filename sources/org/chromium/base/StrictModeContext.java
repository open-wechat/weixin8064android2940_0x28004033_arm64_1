package org.chromium.base;

import android.os.Build;
import android.os.StrictMode;
import java.io.Closeable;

/* loaded from: classes11.dex */
public final class StrictModeContext implements Closeable {
    private final StrictMode.ThreadPolicy mThreadPolicy;
    private final StrictMode.VmPolicy mVmPolicy;

    private StrictModeContext(StrictMode.ThreadPolicy threadPolicy, StrictMode.VmPolicy vmPolicy) {
        TraceEvent.startAsync("StrictModeContext", hashCode());
        this.mThreadPolicy = threadPolicy;
        this.mVmPolicy = vmPolicy;
    }

    public static StrictModeContext allowAllThreadPolicies() {
        TraceEvent traceEventScoped = TraceEvent.scoped("StrictModeContext.allowAllThreadPolicies");
        try {
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            StrictMode.setThreadPolicy(StrictMode.ThreadPolicy.LAX);
            StrictModeContext strictModeContext = new StrictModeContext(threadPolicy);
            if (traceEventScoped != null) {
                traceEventScoped.close();
            }
            return strictModeContext;
        } catch (Throwable th6) {
            if (traceEventScoped != null) {
                try {
                    traceEventScoped.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }

    public static StrictModeContext allowAllVmPolicies() {
        TraceEvent traceEventScoped = TraceEvent.scoped("StrictModeContext.allowAllVmPolicies");
        try {
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
            StrictModeContext strictModeContext = new StrictModeContext(vmPolicy);
            if (traceEventScoped != null) {
                traceEventScoped.close();
            }
            return strictModeContext;
        } catch (Throwable th6) {
            if (traceEventScoped != null) {
                try {
                    traceEventScoped.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }

    public static StrictModeContext allowDiskReads() {
        TraceEvent traceEventScoped = TraceEvent.scoped("StrictModeContext.allowDiskReads");
        try {
            StrictModeContext strictModeContext = new StrictModeContext(StrictMode.allowThreadDiskReads());
            if (traceEventScoped != null) {
                traceEventScoped.close();
            }
            return strictModeContext;
        } catch (Throwable th6) {
            if (traceEventScoped != null) {
                try {
                    traceEventScoped.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }

    public static StrictModeContext allowDiskWrites() {
        TraceEvent traceEventScoped = TraceEvent.scoped("StrictModeContext.allowDiskWrites");
        try {
            StrictModeContext strictModeContext = new StrictModeContext(StrictMode.allowThreadDiskWrites());
            if (traceEventScoped != null) {
                traceEventScoped.close();
            }
            return strictModeContext;
        } catch (Throwable th6) {
            if (traceEventScoped != null) {
                try {
                    traceEventScoped.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }

    public static StrictModeContext allowSlowCalls() {
        TraceEvent traceEventScoped = TraceEvent.scoped("StrictModeContext.allowSlowCalls");
        try {
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitCustomSlowCalls().build());
            StrictModeContext strictModeContext = new StrictModeContext(threadPolicy);
            if (traceEventScoped != null) {
                traceEventScoped.close();
            }
            return strictModeContext;
        } catch (Throwable th6) {
            if (traceEventScoped != null) {
                try {
                    traceEventScoped.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }

    public static StrictModeContext allowUnbufferedIo() {
        TraceEvent traceEventScoped = TraceEvent.scoped("StrictModeContext.allowUnbufferedIo");
        try {
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            if (Build.VERSION.SDK_INT >= 26) {
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
            }
            StrictModeContext strictModeContext = new StrictModeContext(threadPolicy);
            if (traceEventScoped != null) {
                traceEventScoped.close();
            }
            return strictModeContext;
        } catch (Throwable th6) {
            if (traceEventScoped != null) {
                try {
                    traceEventScoped.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        StrictMode.ThreadPolicy threadPolicy = this.mThreadPolicy;
        if (threadPolicy != null) {
            StrictMode.setThreadPolicy(threadPolicy);
        }
        StrictMode.VmPolicy vmPolicy = this.mVmPolicy;
        if (vmPolicy != null) {
            StrictMode.setVmPolicy(vmPolicy);
        }
        TraceEvent.finishAsync("StrictModeContext", hashCode());
    }

    private StrictModeContext(StrictMode.ThreadPolicy threadPolicy) {
        this(threadPolicy, null);
    }

    private StrictModeContext(StrictMode.VmPolicy vmPolicy) {
        this(null, vmPolicy);
    }
}
