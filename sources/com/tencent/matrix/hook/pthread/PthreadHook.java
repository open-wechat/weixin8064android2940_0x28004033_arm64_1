package com.tencent.matrix.hook.pthread;

import android.text.TextUtils;
import eh.b;
import ih.a;
import java.util.HashSet;
import java.util.Set;
import vi.j;

/* loaded from: classes11.dex */
public class PthreadHook extends b {

    /* renamed from: h, reason: collision with root package name */
    public static final PthreadHook f34090h = new PthreadHook();

    /* renamed from: b, reason: collision with root package name */
    public final Set f34091b = new HashSet();

    /* renamed from: c, reason: collision with root package name */
    public boolean f34092c = false;

    /* renamed from: d, reason: collision with root package name */
    public boolean f34093d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f34094e = false;

    /* renamed from: f, reason: collision with root package name */
    public a f34095f = null;

    /* renamed from: g, reason: collision with root package name */
    public boolean f34096g = false;

    private native void addHookThreadNameNative(String[] strArr);

    private native void dumpNative(String str);

    private native void enableLoggerNative(boolean z16);

    private native void enableQuickenNative(boolean z16);

    private native void enableTracePthreadReleaseNative(boolean z16);

    private native void enableTraceRenameNative(boolean z16);

    private native void installHooksNative(boolean z16);

    private native void setThreadStackShrinkEnabledNative(boolean z16);

    private native boolean setThreadStackShrinkIgnoredCreatorSoPatternsNative(String[] strArr);

    private native void setThreadTraceEnabledNative(boolean z16);

    @Override // eh.b
    public String a() {
        return "matrix-pthreadhook";
    }

    @Override // eh.b
    public boolean b() {
        addHookThreadNameNative((String[]) ((HashSet) this.f34091b).toArray(new String[0]));
        enableQuickenNative(this.f34092c);
        enableTraceRenameNative(this.f34092c);
        enableLoggerNative(false);
        enableTracePthreadReleaseNative(false);
        a aVar = this.f34095f;
        if (aVar != null) {
            if (setThreadStackShrinkIgnoredCreatorSoPatternsNative((String[]) ((HashSet) this.f34095f.f270014b).toArray(new String[((HashSet) aVar.f270014b).size()]))) {
                setThreadStackShrinkEnabledNative(this.f34095f.f270013a);
            } else {
                j.b("Matrix.Pthread", "setThreadStackShrinkIgnoredCreatorSoPatternsNative return false, do not enable ThreadStackShrinker.", new Object[0]);
                setThreadStackShrinkEnabledNative(false);
            }
        } else {
            setThreadStackShrinkIgnoredCreatorSoPatternsNative(null);
            setThreadStackShrinkEnabledNative(false);
        }
        setThreadTraceEnabledNative(this.f34094e);
        this.f34093d = true;
        return true;
    }

    @Override // eh.b
    public boolean c(boolean z16) {
        a aVar;
        if ((this.f34094e || ((aVar = this.f34095f) != null && aVar.f270013a)) && !this.f34096g) {
            j.c("Matrix.Pthread", "#onHook, installHooksNative: debug=" + z16, new Object[0]);
            installHooksNative(z16);
            this.f34096g = true;
        }
        return true;
    }

    public void d(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("path NOT valid: " + str);
        }
        if (this.f221298a == eh.a.COMMIT_SUCCESS) {
            dumpNative(str);
        }
    }

    public PthreadHook e(boolean z16) {
        this.f34092c = z16;
        if (this.f34093d) {
            enableQuickenNative(z16);
        }
        return this;
    }

    public PthreadHook f(boolean z16) {
        if (this.f34093d) {
            enableTraceRenameNative(z16);
        }
        return this;
    }
}
