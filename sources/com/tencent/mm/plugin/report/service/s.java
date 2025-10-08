package com.tencent.mm.plugin.report.service;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mars.Mars;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.Iterator;
import rg0.k2;

/* loaded from: classes11.dex */
public class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Intent f148974d;

    /* renamed from: e */
    public final /* synthetic */ KVCommCrossProcessReceiver f148975e;

    public s(KVCommCrossProcessReceiver kVCommCrossProcessReceiver, Intent intent) {
        this.f148975e = kVCommCrossProcessReceiver;
        this.f148974d = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        BroadCastData broadCastData;
        m2.j("MicroMsg.KVCommCrossProcessReceiver", "summeranrt true report runnable run tid:%d", Long.valueOf(Thread.currentThread().getId()));
        Intent intent = this.f148974d;
        q3 q3Var = KVCommCrossProcessReceiver.f148792a;
        KVCommCrossProcessReceiver kVCommCrossProcessReceiver = this.f148975e;
        kVCommCrossProcessReceiver.getClass();
        try {
            int iG = c2.g(intent, "type", 0);
            if (iG == 1) {
                Bundle bundleExtra = intent.getBundleExtra("INTENT_IDKEYGROUP");
                if (bundleExtra != null && (broadCastData = (BroadCastData) bundleExtra.getParcelable("BUNDLE_IDKEYGROUP")) != null) {
                    ArrayList arrayList = broadCastData.f148787f;
                    ArrayList arrayList2 = broadCastData.f148786e;
                    ArrayList arrayList3 = broadCastData.f148785d;
                    m2.j("MicroMsg.KVCommCrossProcessReceiver", "KVBroadCast onReceive kvdata lenght: %d, idkey data lenght:%d,group lenght:%d", Integer.valueOf(arrayList3.size()), Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        GroupIDKeyDataInfo groupIDKeyDataInfo = (GroupIDKeyDataInfo) it.next();
                        if (groupIDKeyDataInfo != null) {
                            x.a(groupIDKeyDataInfo.f148789d, groupIDKeyDataInfo.f148790e, groupIDKeyDataInfo.f148791f);
                        }
                    }
                    Iterator it5 = arrayList2.iterator();
                    while (it5.hasNext()) {
                        StIDKeyDataInfo stIDKeyDataInfo = (StIDKeyDataInfo) it5.next();
                        if (stIDKeyDataInfo != null) {
                            x.b(stIDKeyDataInfo.f148810d, stIDKeyDataInfo.f148811e, stIDKeyDataInfo.f148812f, stIDKeyDataInfo.f148813g);
                        }
                    }
                    Iterator it6 = arrayList3.iterator();
                    while (it6.hasNext()) {
                        KVReportDataInfo kVReportDataInfo = (KVReportDataInfo) it6.next();
                        if (kVReportDataInfo != null) {
                            x.h(kVReportDataInfo.f148799d, kVReportDataInfo.f148800e, kVReportDataInfo.f148801f, kVReportDataInfo.f148802g, kVReportDataInfo.f148803h, kVReportDataInfo.f148804i);
                        }
                    }
                }
            } else if (iG == 2) {
                m2.j("MicroMsg.KVCommCrossProcessReceiver", "KVBroadCast onReceive TYPE_ONCRASHOREXCEPTION", null);
                Mars.onSingalCrash(0);
            }
            if (k2.d(a3.f181960a)) {
                new q3().postDelayed(new u(kVCommCrossProcessReceiver), 5000L);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.KVCommCrossProcessReceiver", e16, "", new Object[0]);
        }
    }
}
