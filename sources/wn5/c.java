package wn5;

import com.tencent.wcdb.core.Database;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes14.dex */
public final class c extends AtomicLong implements rn5.n {

    /* renamed from: d */
    public boolean f394031d;

    /* renamed from: e */
    public volatile boolean f394032e;

    /* renamed from: f */
    public Throwable f394033f;

    /* renamed from: g */
    public final b f394034g;

    public c(b bVar) {
        this.f394034g = bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x002a, code lost:
    
        r1 = r14.f394033f;
        r2 = r10.f374512m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x002e, code lost:
    
        if (r1 == null) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0030, code lost:
    
        r2.onError(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0034, code lost:
    
        r2.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0037, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0096, code lost:
    
        r14.f394031d = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0099, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:?, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:139:0x003f A[Catch: all -> 0x00b8, TRY_ENTER, TryCatch #4 {all -> 0x00b8, blocks: (B:122:0x0012, B:144:0x0053, B:128:0x001f, B:139:0x003f, B:142:0x004e, B:181:0x00a6), top: B:205:0x0012 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a() {
        /*
            Method dump skipped, instructions count: 202
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wn5.c.a():void");
    }

    public void b(Throwable th6) {
        if (this.f394032e) {
            return;
        }
        this.f394033f = th6;
        this.f394032e = true;
        a();
    }

    @Override // rn5.n
    public void d(long j16) {
        boolean z16;
        if (j16 == 0) {
            return;
        }
        while (true) {
            long j17 = get();
            boolean z17 = true;
            z16 = j17 == 0;
            long j18 = Database.DictDefaultMatchValue;
            if (j17 == Database.DictDefaultMatchValue) {
                break;
            }
            if (j16 == Database.DictDefaultMatchValue) {
                j18 = j16;
            } else {
                if (j17 <= Database.DictDefaultMatchValue - j16) {
                    j18 = j17 + j16;
                }
                z17 = z16;
            }
            if (compareAndSet(j17, j18)) {
                z16 = z17;
                break;
            }
        }
        if (z16) {
            a();
        }
    }
}
