package com.tencent.unit_rc.ur.p001static;

import com.tencent.unit_rc.Executor;
import com.tencent.unit_rc.UnitRCLog;
import di5.a;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u0005\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/unit_rc/ur/static/ThreadUtilsJavaStatic;", "", "Lkotlin/Function0;", "Loh5/f0;", "runnable", "asyncRunDefault", "<init>", "()V", "unit_rc_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes11.dex */
public final class ThreadUtilsJavaStatic {
    public static final ThreadUtilsJavaStatic INSTANCE = new ThreadUtilsJavaStatic();

    private ThreadUtilsJavaStatic() {
    }

    public static final void asyncRunDefault(final a aVar) {
        if (aVar == null) {
            UnitRCLog.error("asyncRunDefault, runnable is null");
        } else {
            Executor.INSTANCE.get().execute(new Runnable() { // from class: df5.a$$a
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.invoke();
                }
            });
        }
    }
}
