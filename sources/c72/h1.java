package c72;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public final class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f20067d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f20068e;

    public h1(p1 p1Var, LinkedList linkedList) {
        this.f20067d = p1Var;
        this.f20068e = linkedList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0069, code lost:
    
        if (r10 < 0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006b, code lost:
    
        r3 = r8.f408220d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006d, code lost:
    
        monitor-enter(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006e, code lost:
    
        r4 = (wq4.ve0) r8.f408220d.remove(r10);
        r5 = r2.f20130b;
        r8 = new java.lang.StringBuilder();
        r8.append("delete text sticker item,index:");
        r8.append(r10);
        r8.append(",content:");
        kotlin.jvm.internal.o.d(r4);
        r8.append(ah0.b0.g(r4));
        r8.append(' ');
        com.tencent.mm.sdk.platformtools.m2.j(r5, r8.toString(), null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009e, code lost:
    
        monitor-exit(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009f, code lost:
    
        r4 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a5, code lost:
    
        r7 = r8.f408221e;
        kotlin.jvm.internal.o.f(r7, "picItemRestoreDataList");
        r7 = r7.iterator();
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b5, code lost:
    
        if (r7.hasNext() == false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b7, code lost:
    
        r12 = r7.next();
        r13 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bd, code lost:
    
        if (r11 < 0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00bf, code lost:
    
        r12 = ((wq4.se0) r12).f409834p;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c3, code lost:
    
        if (r12 == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c5, code lost:
    
        r12 = r12.f406681d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c8, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00cd, code lost:
    
        if (kotlin.jvm.internal.o.b(r12, r3) == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00cf, code lost:
    
        r10 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d1, code lost:
    
        r11 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00d3, code lost:
    
        ph5.c0.p();
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d6, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d7, code lost:
    
        if (r10 < 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d9, code lost:
    
        r3 = r8.f408221e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00db, code lost:
    
        monitor-enter(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00dc, code lost:
    
        r5 = (wq4.se0) r8.f408221e.remove(r10);
        r7 = r2.f20130b;
        r8 = new java.lang.StringBuilder();
        r8.append("delete picture sticker item,index:");
        r8.append(r10);
        r8.append(",content:");
        kotlin.jvm.internal.o.d(r5);
        r8.append(ah0.b0.g(r5));
        r8.append(' ');
        com.tencent.mm.sdk.platformtools.m2.j(r7, r8.toString(), null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x010c, code lost:
    
        monitor-exit(r3);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 355
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: c72.h1.run():void");
    }
}
