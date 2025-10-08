package com.tencent.mm.ui.contact;

import com.tencent.mm.autogen.mmdata.rpt.RemarkTagOperateLogStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class t5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f194243d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ModRemarkNameUI f194244e;

    public t5(ModRemarkNameUI modRemarkNameUI, long j16) {
        this.f194244e = modRemarkNameUI;
        this.f194243d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        List list;
        RemarkTagOperateLogStruct remarkTagOperateLogStruct = new RemarkTagOperateLogStruct();
        ModRemarkNameUI modRemarkNameUI = this.f194244e;
        List list2 = modRemarkNameUI.W;
        remarkTagOperateLogStruct.f57046d = remarkTagOperateLogStruct.b("friendUsername", modRemarkNameUI.f193547i, true);
        long j16 = 0;
        remarkTagOperateLogStruct.f57047e = modRemarkNameUI.Y ? 1L : 0L;
        ArrayList arrayList = (ArrayList) list2;
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            if (modRemarkNameUI.f193548l1.contains((String) it.next())) {
                i16++;
            }
        }
        remarkTagOperateLogStruct.f57049g = i16;
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            if (modRemarkNameUI.f193554p1.contains((String) it5.next())) {
                j16++;
            }
        }
        remarkTagOperateLogStruct.f57051i = j16;
        Iterator it6 = arrayList.iterator();
        int i17 = 0;
        while (it6.hasNext()) {
            if (modRemarkNameUI.f193558r1.contains((String) it6.next())) {
                i17++;
            }
        }
        remarkTagOperateLogStruct.f57050h = i17;
        Iterator it7 = arrayList.iterator();
        int i18 = 0;
        while (it7.hasNext()) {
            if (modRemarkNameUI.f193556q1.contains((String) it7.next())) {
                i18++;
            }
        }
        remarkTagOperateLogStruct.f57048f = i18;
        remarkTagOperateLogStruct.f57055m = System.currentTimeMillis() - modRemarkNameUI.Z;
        remarkTagOperateLogStruct.f57056n = modRemarkNameUI.f193553p0;
        long j17 = this.f194243d;
        remarkTagOperateLogStruct.f57057o = j17;
        remarkTagOperateLogStruct.f57052j = modRemarkNameUI.f193565x0;
        int intExtra = modRemarkNameUI.getIntent().getIntExtra("key_label_click_source", 0);
        if (intExtra != 0) {
            remarkTagOperateLogStruct.f57060r = 22L;
        }
        Iterator it8 = arrayList.iterator();
        int i19 = 0;
        while (true) {
            boolean zHasNext = it8.hasNext();
            list = modRemarkNameUI.V;
            if (!zHasNext) {
                break;
            }
            if (!((ArrayList) list).contains((String) it8.next())) {
                i19++;
            }
        }
        Iterator it9 = ((ArrayList) list).iterator();
        int i26 = 0;
        while (it9.hasNext()) {
            if (!arrayList.contains((String) it9.next())) {
                i26++;
            }
        }
        long j18 = j16;
        remarkTagOperateLogStruct.f57058p = 3L;
        String strTrim = modRemarkNameUI.f193543e.getText().toString().trim();
        if (strTrim == null) {
            strTrim = "";
        }
        if (yy0.t1.b(modRemarkNameUI.f193557r)) {
            if (!modRemarkNameUI.f193559s) {
                modRemarkNameUI.R = 3;
            } else if (yy0.t1.b(modRemarkNameUI.f193552p)) {
                if (strTrim.equals(modRemarkNameUI.f193552p)) {
                    modRemarkNameUI.R = 3;
                } else {
                    modRemarkNameUI.R = 2;
                }
            } else if (modRemarkNameUI.f193552p.equals(strTrim)) {
                modRemarkNameUI.R = 1;
            } else if (com.tencent.mm.sdk.platformtools.x8.K0(strTrim)) {
                modRemarkNameUI.R = 3;
            } else {
                modRemarkNameUI.R = 2;
            }
        } else if (modRemarkNameUI.f193557r.equals(strTrim)) {
            modRemarkNameUI.R = 3;
        } else {
            modRemarkNameUI.R = 2;
        }
        remarkTagOperateLogStruct.f57059q = modRemarkNameUI.R;
        remarkTagOperateLogStruct.f57054l = i19;
        remarkTagOperateLogStruct.f57053k = i26;
        remarkTagOperateLogStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ModRemarkName", "22865 setAddedLabelCnt = " + i19 + ",setRemovedLabelCnt = " + i26 + ",source = " + intExtra + ",oriLabelCnt = " + modRemarkNameUI.f193565x0 + ",opResult = " + j17 + ",totalLabelCnt = " + modRemarkNameUI.f193553p0 + ",selectNewLabelCnt = " + i18 + ",addRemarkType = " + modRemarkNameUI.R + ",scene= 3,selectAddLabelCnt = " + i17 + ",newLebalCountBySearch = " + i16 + ",searchAddLabelCnt = " + j18, null);
    }
}
