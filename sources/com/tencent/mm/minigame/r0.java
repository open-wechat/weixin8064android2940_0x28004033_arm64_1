package com.tencent.mm.minigame;

import android.os.Looper;
import android.os.Process;
import android.util.Log;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.o2;
import com.tencent.shadow.core.common.Logger;

/* loaded from: classes11.dex */
public class r0 implements Logger {

    /* renamed from: a */
    public final String f65077a;

    /* renamed from: b */
    public final /* synthetic */ s0 f65078b;

    public r0(s0 s0Var, String str) {
        this.f65078b = s0Var;
        this.f65077a = str;
    }

    public final void a(int i16, String str, Throwable th6) {
        o2 o2Var;
        String strValueOf = String.valueOf(this.f65077a);
        if (!s0.f65081d.get()) {
            synchronized (this.f65078b.f65083b) {
                this.f65078b.f65083b.add(new q0(i16, strValueOf, str, th6));
            }
            return;
        }
        if (i16 == 1) {
            if (th6 == null) {
                m2.e(strValueOf, str, null);
                return;
            } else {
                m2.n(strValueOf, th6, str, new Object[0]);
                return;
            }
        }
        if (i16 == 2) {
            if (th6 == null) {
                m2.s(strValueOf, str, null);
                return;
            } else {
                m2.p(strValueOf, th6, str, new Object[0]);
                return;
            }
        }
        if (i16 == 3) {
            if (th6 == null) {
                m2.j(strValueOf, str, null);
                return;
            } else {
                m2.q(strValueOf, th6, str, new Object[0]);
                return;
            }
        }
        if ((i16 == 4 || i16 == 5) && th6 != null && (o2Var = m2.f182329b) != null && o2Var.getLogLevel(0L) <= 4) {
            m2.f182329b.logD(0L, strValueOf, "", "", Process.myTid(), Process.myPid(), Thread.currentThread().getId(), Looper.getMainLooper().getThread().getId(), (str == null ? "" : str) + "  " + Log.getStackTraceString(th6));
        }
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void debug(String str) {
        a(4, str, null);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void error(String str) {
        a(1, str, null);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void flush() {
        m2.c();
    }

    @Override // com.tencent.shadow.core.common.Logger
    public String getName() {
        return this.f65077a;
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void info(String str) {
        a(3, str, null);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public boolean isDebugEnabled() {
        return true;
    }

    @Override // com.tencent.shadow.core.common.Logger
    public boolean isErrorEnabled() {
        return true;
    }

    @Override // com.tencent.shadow.core.common.Logger
    public boolean isInfoEnabled() {
        return true;
    }

    @Override // com.tencent.shadow.core.common.Logger
    public boolean isTraceEnabled() {
        return true;
    }

    @Override // com.tencent.shadow.core.common.Logger
    public boolean isWarnEnabled() {
        return true;
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void trace(String str) {
        a(5, str, null);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void warn(String str) {
        a(2, str, null);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void debug(String str, Object obj) {
        a(4, String.format(str, obj), null);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void error(String str, Object obj) {
        a(1, String.format(str, obj), null);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void info(String str, Object obj) {
        a(3, String.format(str, obj), null);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void trace(String str, Object obj) {
        a(5, String.format(str, obj), null);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void warn(String str, Object obj) {
        a(2, String.format(str, obj), null);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void debug(String str, Object obj, Object obj2) {
        a(4, String.format(str, obj, obj2), null);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void error(String str, Object obj, Object obj2) {
        a(1, String.format(str, obj, obj2), null);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void info(String str, Object obj, Object obj2) {
        a(3, String.format(str, obj, obj2), null);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void trace(String str, Object obj, Object obj2) {
        a(5, String.format(str, obj, obj2), null);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void warn(String str, Object obj, Object obj2) {
        a(2, String.format(str, obj, obj2), null);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void debug(String str, Object... objArr) {
        a(4, String.format(str, objArr), null);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void error(String str, Object... objArr) {
        a(1, String.format(str, objArr), null);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void info(String str, Object... objArr) {
        a(3, String.format(str, objArr), null);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void trace(String str, Object... objArr) {
        a(5, String.format(str, objArr), null);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void warn(String str, Object... objArr) {
        a(2, String.format(str, objArr), null);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void debug(String str, Throwable th6) {
        a(4, str, th6);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void error(String str, Throwable th6) {
        a(1, str, th6);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void info(String str, Throwable th6) {
        a(3, str, th6);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void trace(String str, Throwable th6) {
        a(5, str, th6);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void warn(String str, Throwable th6) {
        a(2, str, th6);
    }
}
