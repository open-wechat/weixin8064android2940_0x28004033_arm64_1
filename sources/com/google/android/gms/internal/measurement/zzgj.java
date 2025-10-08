package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.Preconditions;
import com.tencent.wcdb.core.Database;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* loaded from: classes11.dex */
final class zzgj<V> extends FutureTask<V> implements Comparable<zzgj> {
    private final String zzaly;
    private final /* synthetic */ zzgg zzalz;
    private final long zzama;
    final boolean zzamb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgj(zzgg zzggVar, Runnable runnable, boolean z16, String str) {
        super(runnable, null);
        this.zzalz = zzggVar;
        Preconditions.checkNotNull(str);
        long andIncrement = zzgg.zzalx.getAndIncrement();
        this.zzama = andIncrement;
        this.zzaly = str;
        this.zzamb = false;
        if (andIncrement == Database.DictDefaultMatchValue) {
            zzggVar.zzge().zzim().log("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(zzgj zzgjVar) {
        zzgj zzgjVar2 = zzgjVar;
        boolean z16 = this.zzamb;
        if (z16 != zzgjVar2.zzamb) {
            return z16 ? -1 : 1;
        }
        long j16 = this.zzama;
        long j17 = zzgjVar2.zzama;
        if (j16 < j17) {
            return -1;
        }
        if (j16 > j17) {
            return 1;
        }
        this.zzalz.zzge().zzin().zzg("Two tasks share the same index. index", Long.valueOf(this.zzama));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th6) {
        this.zzalz.zzge().zzim().zzg(this.zzaly, th6);
        if (th6 instanceof zzgh) {
            Thread.getDefaultUncaughtExceptionHandler().uncaughtException(Thread.currentThread(), th6);
        }
        super.setException(th6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgj(zzgg zzggVar, Callable<V> callable, boolean z16, String str) {
        super(callable);
        this.zzalz = zzggVar;
        Preconditions.checkNotNull(str);
        long andIncrement = zzgg.zzalx.getAndIncrement();
        this.zzama = andIncrement;
        this.zzaly = str;
        this.zzamb = z16;
        if (andIncrement == Database.DictDefaultMatchValue) {
            zzggVar.zzge().zzim().log("Tasks index overflow");
        }
    }
}
