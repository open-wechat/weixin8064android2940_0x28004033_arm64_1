package com.tencent.mm.ui.tools;

import android.os.Parcelable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes6.dex */
public class z7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ConcurrentLinkedQueue f197564d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Parcelable f197565e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean[] f197566f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f197567g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a8 f197568h;

    public z7(a8 a8Var, ConcurrentLinkedQueue concurrentLinkedQueue, Parcelable parcelable, boolean[] zArr, CountDownLatch countDownLatch) {
        this.f197568h = a8Var;
        this.f197564d = concurrentLinkedQueue;
        this.f197565e = parcelable;
        this.f197566f = zArr;
        this.f197567g = countDownLatch;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0182 A[Catch: Exception -> 0x01e1, all -> 0x021b, TRY_ENTER, TryCatch #1 {all -> 0x021b, blocks: (B:48:0x0151, B:50:0x0157, B:52:0x0160, B:57:0x0182, B:59:0x018a, B:61:0x0194, B:66:0x01ae, B:68:0x01bc, B:83:0x01e7), top: B:110:0x0140 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ae A[Catch: Exception -> 0x01e1, all -> 0x021b, TRY_ENTER, TryCatch #1 {all -> 0x021b, blocks: (B:48:0x0151, B:50:0x0157, B:52:0x0160, B:57:0x0182, B:59:0x018a, B:61:0x0194, B:66:0x01ae, B:68:0x01bc, B:83:0x01e7), top: B:110:0x0140 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01d4 A[PHI: r9
  0x01d4: PHI (r9v8 java.lang.String) = (r9v5 java.lang.String), (r9v7 java.lang.String), (r9v9 java.lang.String) binds: [B:64:0x01ab, B:55:0x017f, B:71:0x01d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01f6 A[PHI: r7
  0x01f6: PHI (r7v18 android.database.Cursor) = (r7v19 android.database.Cursor), (r7v21 android.database.Cursor) binds: [B:86:0x01f4, B:75:0x01de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0201  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 594
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.tools.z7.run():void");
    }
}
