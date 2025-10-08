package ag1;

import java.util.LinkedList;

/* loaded from: classes14.dex */
public class t implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f3086d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f3087e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f3088f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s f3089g;

    public t(s sVar, LinkedList linkedList, boolean z16, long j16) {
        this.f3089g = sVar;
        this.f3086d = linkedList;
        this.f3087e = z16;
        this.f3088f = j16;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "backupPackThread";
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0275, code lost:
    
        r8 = r40;
        r9 = true;
        r3.close();
        r22 = r22 + java.lang.System.currentTimeMillis();
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0285, code lost:
    
        if (r8.size() != 0) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0287, code lost:
    
        r10.f3069k.f336702g.add(r39);
        r0 = r10.f3069k;
        r0.f336704i += r39.f336727f;
        r0.f336703h += r39.f336726e;
        r30 = r30 - java.lang.System.currentTimeMillis();
        r10.c(new ag1.s$$b(r37, r38));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BackupPackAndSend", "backupPackSessionMsg finish Cursor Session[%d], convName[%s], msgCnt[%d], time[%d], [%d,%d,%d]", java.lang.Integer.valueOf(r36), r38.f444551a, java.lang.Integer.valueOf(r13), java.lang.Long.valueOf(java.lang.System.currentTimeMillis() - r20), java.lang.Long.valueOf(r22), java.lang.Long.valueOf(r32), java.lang.Long.valueOf(r30 + java.lang.System.currentTimeMillis()));
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x02e5, code lost:
    
        r4 = r37;
        r5 = r38;
        r7 = r39;
        r6 = r11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0302 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0308 A[LOOP:1: B:19:0x00c4->B:70:0x0308, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x039a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 1305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ag1.t.run():void");
    }
}
