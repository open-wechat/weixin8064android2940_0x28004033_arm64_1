package com.tencent.mm.ui.tools;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes6.dex */
public class a8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bundle f197028d;

    /* renamed from: e */
    public final /* synthetic */ g8 f197029e;

    /* renamed from: f */
    public final /* synthetic */ long f197030f;

    /* renamed from: g */
    public final /* synthetic */ ShareImgUI f197031g;

    public a8(ShareImgUI shareImgUI, Bundle bundle, g8 g8Var, long j16) {
        this.f197031g = shareImgUI;
        this.f197028d = bundle;
        this.f197029e = g8Var;
        this.f197030f = j16;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        char c16;
        ArrayList arrayList;
        ArrayList parcelableArrayList = this.f197028d.getParcelableArrayList("android.intent.extra.STREAM");
        g8 g8Var = this.f197029e;
        ShareImgUI shareImgUI = this.f197031g;
        if (parcelableArrayList == null || parcelableArrayList.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareImgUI", "getParcelableArrayList failed", null);
            ShareImgUI.P6(shareImgUI, g8Var, null);
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(parcelableArrayList.size());
        boolean[] zArr = {false};
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        Iterator it = parcelableArrayList.iterator();
        while (it.hasNext()) {
            Parcelable parcelable = (Parcelable) it.next();
            String string = parcelable != null ? parcelable.toString() : "null";
            ot4.d.b(new z7(this, concurrentLinkedQueue, parcelable, zArr, countDownLatch), "getMultiSendFilePathListItem" + string);
        }
        try {
            countDownLatch.await();
            arrayList = null;
            c16 = 0;
        } catch (InterruptedException e16) {
            c16 = 0;
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ShareImgUI", e16, "hy: timeout when getmulti", new Object[0]);
            arrayList = null;
            ShareImgUI.P6(shareImgUI, g8Var, null);
        }
        ArrayList arrayList2 = new ArrayList(concurrentLinkedQueue);
        if (zArr[c16]) {
            ShareImgUI.P6(shareImgUI, g8Var, arrayList);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "hy: getMultiSendFilePathList done. using: %d ms", Long.valueOf(System.currentTimeMillis() - this.f197030f));
            ShareImgUI.P6(shareImgUI, g8Var, arrayList2.size() > 0 ? arrayList2 : null);
        }
    }
}
