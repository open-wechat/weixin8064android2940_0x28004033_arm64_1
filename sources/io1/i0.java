package io1;

import android.os.CancellationSignal;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes10.dex */
public final class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f271528d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f271529e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicLong f271530f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AtomicLong f271531g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AtomicLong f271532h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f271533i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f271534m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f271535n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f271536o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f271537p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f271538q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ AtomicLong f271539r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ AtomicLong f271540s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ ExecutorService f271541t;

    public i0(List list, CancellationSignal cancellationSignal, AtomicLong atomicLong, AtomicLong atomicLong2, AtomicLong atomicLong3, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2, kotlin.jvm.internal.h0 h0Var3, kotlin.jvm.internal.h0 h0Var4, AtomicInteger atomicInteger, int i16, AtomicLong atomicLong4, AtomicLong atomicLong5, ExecutorService executorService) {
        this.f271528d = list;
        this.f271529e = cancellationSignal;
        this.f271530f = atomicLong;
        this.f271531g = atomicLong2;
        this.f271532h = atomicLong3;
        this.f271533i = h0Var;
        this.f271534m = h0Var2;
        this.f271535n = h0Var3;
        this.f271536o = h0Var4;
        this.f271537p = atomicInteger;
        this.f271538q = i16;
        this.f271539r = atomicLong4;
        this.f271540s = atomicLong5;
        this.f271541t = executorService;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:113|(6:242|114|(7:116|117|266|118|119|240|120)(1:126)|127|(1:129)(1:130)|131)|(2:133|(1:135)(11:136|(1:142)|(1:144)(7:145|(7:258|147|148|149|169|182|183)|160|158|181|182|183)|264|152|153|260|154|155|244|156))(2:137|(1:139))|140|(0)|(0)(0)|264|152|153|260|154|155|244|156) */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0418, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x041c, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0442, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x037f A[Catch: all -> 0x0420, TryCatch #0 {all -> 0x0420, blocks: (B:120:0x030a, B:127:0x032c, B:131:0x033d, B:133:0x035b, B:142:0x037f, B:144:0x0385, B:145:0x03bd, B:137:0x036f, B:130:0x0337), top: B:240:0x030a }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0385 A[Catch: all -> 0x0420, TryCatch #0 {all -> 0x0420, blocks: (B:120:0x030a, B:127:0x032c, B:131:0x033d, B:133:0x035b, B:142:0x037f, B:144:0x0385, B:145:0x03bd, B:137:0x036f, B:130:0x0337), top: B:240:0x030a }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03bd A[Catch: all -> 0x0420, TRY_LEAVE, TryCatch #0 {all -> 0x0420, blocks: (B:120:0x030a, B:127:0x032c, B:131:0x033d, B:133:0x035b, B:142:0x037f, B:144:0x0385, B:145:0x03bd, B:137:0x036f, B:130:0x0337), top: B:240:0x030a }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x063c A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 1612
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io1.i0.run():void");
    }
}
