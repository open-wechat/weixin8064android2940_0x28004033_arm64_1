package com.tencent.mm.ui.contact;

import com.tencent.mm.autogen.mmdata.rpt.RemarkTagOperateLogStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class m2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f194076d;

    /* renamed from: e */
    public final /* synthetic */ ContactRemarkInfoModUI f194077e;

    public m2(ContactRemarkInfoModUI contactRemarkInfoModUI, long j16) {
        this.f194077e = contactRemarkInfoModUI;
        this.f194076d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        RemarkTagOperateLogStruct remarkTagOperateLogStruct = new RemarkTagOperateLogStruct();
        ContactRemarkInfoModUI contactRemarkInfoModUI = this.f194077e;
        List list = contactRemarkInfoModUI.Z;
        remarkTagOperateLogStruct.f57046d = remarkTagOperateLogStruct.b("friendUsername", contactRemarkInfoModUI.f193459u, true);
        long j16 = 0;
        remarkTagOperateLogStruct.f57047e = 0L;
        ArrayList arrayList = (ArrayList) list;
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            if (contactRemarkInfoModUI.f193456s1.contains((String) it.next())) {
                i16++;
            }
        }
        remarkTagOperateLogStruct.f57049g = i16;
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            if (contactRemarkInfoModUI.f193458t1.contains((String) it5.next())) {
                j16++;
            }
        }
        remarkTagOperateLogStruct.f57051i = j16;
        Iterator it6 = arrayList.iterator();
        int i17 = 0;
        while (it6.hasNext()) {
            if (contactRemarkInfoModUI.f193462v1.contains((String) it6.next())) {
                i17++;
            }
        }
        remarkTagOperateLogStruct.f57050h = i17;
        Iterator it7 = arrayList.iterator();
        int i18 = 0;
        while (it7.hasNext()) {
            if (contactRemarkInfoModUI.f193460u1.contains((String) it7.next())) {
                i18++;
            }
        }
        remarkTagOperateLogStruct.f57048f = i18;
        remarkTagOperateLogStruct.f57055m = System.currentTimeMillis() - contactRemarkInfoModUI.f193469y0;
        remarkTagOperateLogStruct.f57056n = contactRemarkInfoModUI.f193444l1;
        long j17 = this.f194076d;
        remarkTagOperateLogStruct.f57057o = j17;
        remarkTagOperateLogStruct.f57052j = contactRemarkInfoModUI.f193450p1;
        int intExtra = contactRemarkInfoModUI.getIntent().getIntExtra("key_label_click_source", 0);
        int i19 = i16;
        if (intExtra > 0) {
            remarkTagOperateLogStruct.f57060r = 22L;
        }
        Iterator it8 = arrayList.iterator();
        int i26 = 0;
        while (it8.hasNext()) {
            if (!contactRemarkInfoModUI.Y.contains((String) it8.next())) {
                i26++;
            }
        }
        Iterator it9 = contactRemarkInfoModUI.Y.iterator();
        int i27 = 0;
        while (it9.hasNext()) {
            if (!arrayList.contains((String) it9.next())) {
                i27++;
            }
        }
        long j18 = j16;
        remarkTagOperateLogStruct.f57058p = 1L;
        String strTrim = contactRemarkInfoModUI.f193439e.getText().toString().trim();
        if (strTrim == null) {
            strTrim = "";
        }
        if (yy0.t1.b(contactRemarkInfoModUI.C)) {
            if (!contactRemarkInfoModUI.L) {
                contactRemarkInfoModUI.f193452q1 = 3;
            } else if (yy0.t1.b(contactRemarkInfoModUI.B)) {
                if (strTrim.equals(contactRemarkInfoModUI.B)) {
                    contactRemarkInfoModUI.f193452q1 = 3;
                } else {
                    contactRemarkInfoModUI.f193452q1 = 2;
                }
            } else if (contactRemarkInfoModUI.B.equals(strTrim)) {
                contactRemarkInfoModUI.f193452q1 = 1;
            } else if (com.tencent.mm.sdk.platformtools.x8.K0(strTrim)) {
                contactRemarkInfoModUI.f193452q1 = 3;
            } else {
                contactRemarkInfoModUI.f193452q1 = 2;
            }
        } else if (contactRemarkInfoModUI.C.equals(strTrim)) {
            contactRemarkInfoModUI.f193452q1 = 3;
        } else {
            contactRemarkInfoModUI.f193452q1 = 2;
        }
        remarkTagOperateLogStruct.f57059q = contactRemarkInfoModUI.f193452q1;
        remarkTagOperateLogStruct.f57054l = i26;
        remarkTagOperateLogStruct.f57053k = i27;
        remarkTagOperateLogStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ContactRemarkInfoModUI", "22865 setAddedLabelCnt = " + i26 + ",setRemovedLabelCnt = " + i27 + ",source = " + intExtra + ",oriLabelCnt = " + contactRemarkInfoModUI.f193450p1 + ",opResult = " + j17 + ",totalLabelCnt = " + contactRemarkInfoModUI.f193444l1 + ",selectNewLabelCnt = " + i18 + ",selectAddLabelCnt = " + i17 + ",addRemarkType = " + contactRemarkInfoModUI.f193452q1 + ",scene= 1,newLebalCountBySearch = " + i19 + ",searchAddLabelCnt = " + j18, null);
    }
}
