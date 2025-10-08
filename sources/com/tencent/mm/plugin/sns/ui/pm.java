package com.tencent.mm.plugin.sns.ui;

import android.database.Cursor;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes4.dex */
public class pm extends o {

    /* renamed from: c, reason: collision with root package name */
    public final String f160228c;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f160230e;

    /* renamed from: j, reason: collision with root package name */
    public final om f160235j;

    /* renamed from: l, reason: collision with root package name */
    public pw3.k f160237l;

    /* renamed from: d, reason: collision with root package name */
    public List f160229d = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public int f160231f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f160232g = 0;

    /* renamed from: h, reason: collision with root package name */
    public String f160233h = "";

    /* renamed from: i, reason: collision with root package name */
    public boolean f160234i = false;

    /* renamed from: k, reason: collision with root package name */
    public final Comparator f160236k = new nm(this);

    public pm(om omVar, String str, boolean z16) {
        this.f160228c = "";
        this.f160230e = false;
        this.f160235j = omVar;
        this.f160228c = str;
        this.f160230e = z16;
    }

    @Override // com.tencent.mm.plugin.sns.ui.o
    public List b() {
        Cursor cursorV2;
        SnsMethodCalculate.markStartTimeMs("loadData", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
        String str = this.f160233h;
        boolean z16 = this.f160234i;
        int i16 = com.tencent.mm.plugin.sns.model.s5.f154916d;
        SnsMethodCalculate.markStartTimeMs("getSnsListByUserName", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        String str2 = this.f160228c;
        boolean z17 = this.f160230e;
        if (z16) {
            com.tencent.mm.plugin.sns.storage.a2 a2VarIc = com.tencent.mm.plugin.sns.model.l4.ic();
            a2VarIc.getClass();
            SnsMethodCalculate.markStartTimeMs("getCursorByUserNameNotBuff", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            cursorV2 = a2VarIc.v2(false, str2, 10, z17, str, 0, 0);
            SnsMethodCalculate.markEndTimeMs("getCursorByUserNameNotBuff", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        } else {
            com.tencent.mm.plugin.sns.storage.a2 a2VarIc2 = com.tencent.mm.plugin.sns.model.l4.ic();
            a2VarIc2.getClass();
            SnsMethodCalculate.markStartTimeMs("getCursorByUserNameNotBuff", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            cursorV2 = a2VarIc2.v2(false, str2, 0, z17, str, 0, 0);
            SnsMethodCalculate.markEndTimeMs("getCursorByUserNameNotBuff", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        }
        ArrayList arrayList = new ArrayList();
        if (cursorV2.getCount() != 0 && cursorV2.moveToFirst()) {
            do {
                SnsInfo snsInfo = new SnsInfo();
                snsInfo.convertFrom(cursorV2);
                arrayList.add(snsInfo);
            } while (cursorV2.moveToNext());
        }
        cursorV2.close();
        SnsMethodCalculate.markEndTimeMs("getSnsListByUserName", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        this.f160235j.a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSelfHelper", "loadData thread: %d count: %d", Long.valueOf(Thread.currentThread().getId()), Integer.valueOf(arrayList.size()));
        SnsMethodCalculate.markEndTimeMs("loadData", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
        return arrayList;
    }

    @Override // com.tencent.mm.plugin.sns.ui.o
    public void c(List list) {
        SnsMethodCalculate.markStartTimeMs("publicNotify", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
        om omVar = this.f160235j;
        if (omVar != null) {
            if (list != null) {
                d(true, list);
            }
            omVar.c(true);
        }
        SnsMethodCalculate.markEndTimeMs("publicNotify", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(boolean r22, java.util.List r23) {
        /*
            Method dump skipped, instructions count: 555
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.pm.d(boolean, java.util.List):void");
    }

    public final void e() {
        SnsMethodCalculate.markStartTimeMs("refreshInMemery", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
        d(false, this.f160229d);
        SnsMethodCalculate.markEndTimeMs("refreshInMemery", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
    }

    public void f() {
        SnsMethodCalculate.markStartTimeMs("sortInMemery", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
        Collections.sort(this.f160229d, this.f160236k);
        SnsMethodCalculate.markEndTimeMs("sortInMemery", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
    }
}
