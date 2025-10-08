package com.tencent.mm.plugin.sns.ui;

import android.database.Cursor;
import android.os.Vibrator;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import wq4.r50;

/* loaded from: classes4.dex */
public class rm extends o {

    /* renamed from: c, reason: collision with root package name */
    public final boolean f160465c;

    /* renamed from: g, reason: collision with root package name */
    public pw3.k f160469g;

    /* renamed from: i, reason: collision with root package name */
    public final om f160471i;

    /* renamed from: d, reason: collision with root package name */
    public List f160466d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public int f160467e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f160468f = 0;

    /* renamed from: h, reason: collision with root package name */
    public boolean f160470h = false;

    /* renamed from: j, reason: collision with root package name */
    public final Comparator f160472j = new qm(this);

    public rm(om omVar, String str, boolean z16) {
        this.f160465c = false;
        this.f160471i = omVar;
        this.f160465c = z16;
    }

    @Override // com.tencent.mm.plugin.sns.ui.o
    public List b() {
        SnsMethodCalculate.markStartTimeMs("loadData", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
        String strS0 = pw3.x0.s0(com.tencent.mm.plugin.sns.model.s5.f154913a);
        String strS02 = pw3.x0.s0(com.tencent.mm.plugin.sns.model.s5.f154914b);
        SnsMethodCalculate.markStartTimeMs("getUserSearchList", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        Cursor cursorD2 = com.tencent.mm.plugin.sns.model.l4.ic().D2(strS0, strS02);
        ArrayList arrayList = new ArrayList();
        if (cursorD2.getCount() != 0 && cursorD2.moveToFirst()) {
            do {
                SnsInfo snsInfo = new SnsInfo();
                snsInfo.convertFrom(cursorD2);
                arrayList.add(snsInfo);
            } while (cursorD2.moveToNext());
        }
        cursorD2.close();
        SnsMethodCalculate.markEndTimeMs("getUserSearchList", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        this.f160471i.a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSelfAdapterSearchHelper", "loadData thread: %d count: %d", Long.valueOf(Thread.currentThread().getId()), Integer.valueOf(arrayList.size()));
        SnsMethodCalculate.markEndTimeMs("loadData", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
        return arrayList;
    }

    @Override // com.tencent.mm.plugin.sns.ui.o
    public void c(List list) {
        SnsMethodCalculate.markStartTimeMs("publicNotify", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
        om omVar = this.f160471i;
        if (omVar != null) {
            if (list != null) {
                d(this.f160470h, list);
            }
            omVar.c(true);
        }
        SnsMethodCalculate.markEndTimeMs("publicNotify", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
    }

    public final void d(boolean z16, List list) {
        String str;
        HashMap map;
        int i16;
        int i17;
        int i18;
        String str2 = "initFixType";
        SnsMethodCalculate.markStartTimeMs("initFixType", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
        this.f160469g = new pw3.k();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        System.currentTimeMillis();
        SnsMethodCalculate.markStartTimeMs("addSelf", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
        boolean z17 = this.f160465c;
        if (z16 && z17) {
            SnsInfo snsInfo = new SnsInfo(0L);
            snsInfo.field_snsId = 0L;
            snsInfo.localid = -1;
            snsInfo.setCreateTime((int) (System.currentTimeMillis() / 1000));
            list.add(0, snsInfo);
        }
        SnsMethodCalculate.markEndTimeMs("addSelf", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
        int size = list.size();
        int i19 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        while (i19 < size) {
            SnsMethodCalculate.markStartTimeMs("calNums", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
            this.f160469g.b();
            int i29 = i19 + 1;
            if (i29 < size) {
                SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
                Object obj = list.get(i29);
                SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
                SnsInfo snsInfo2 = (SnsInfo) obj;
                str = str2;
                map = map4;
                this.f160469g.f331511b = snsInfo2.getHead();
                TimeLineObject timeLine = snsInfo2.getTimeLine();
                i16 = i28;
                this.f160469g.f331514e = timeLine.ContentDesc;
                com.tencent.mm.plugin.sns.model.s5.i(snsInfo2.getLocalPrivate(), z17);
                this.f160469g.f331512c = snsInfo2.getTypeFlag();
                r50 r50Var = timeLine.ContentObj;
                if (r50Var != null) {
                    this.f160469g.f331513d = r50Var.f408750h.size();
                } else {
                    this.f160469g.f331513d = 0;
                }
            } else {
                str = str2;
                map = map4;
                i16 = i28;
            }
            int i36 = i19 + 2;
            if (i36 < size) {
                SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
                Object obj2 = list.get(i36);
                SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
                SnsInfo snsInfo3 = (SnsInfo) obj2;
                this.f160469g.f331519j = snsInfo3.getHead();
                TimeLineObject timeLine2 = snsInfo3.getTimeLine();
                this.f160469g.f331515f = timeLine2.ContentDesc;
                com.tencent.mm.plugin.sns.model.s5.i(snsInfo3.getLocalPrivate(), z17);
                this.f160469g.f331520k = snsInfo3.getTypeFlag();
                r50 r50Var2 = timeLine2.ContentObj;
                if (r50Var2 != null) {
                    this.f160469g.f331521l = r50Var2.f408750h.size();
                } else {
                    this.f160469g.f331521l = 0;
                }
            }
            SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
            Object obj3 = list.get(i19);
            SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
            SnsInfo snsInfo4 = (SnsInfo) obj3;
            this.f160469g.f331510a = snsInfo4.getHead();
            TimeLineObject timeLine3 = snsInfo4.getTimeLine();
            pw3.k kVar = this.f160469g;
            kVar.f331516g = timeLine3.ContentDesc;
            kVar.f331517h = snsInfo4.getTypeFlag();
            pw3.k kVar2 = this.f160469g;
            com.tencent.mm.plugin.sns.model.s5.i(snsInfo4.getLocalPrivate(), z17);
            kVar2.getClass();
            r50 r50Var3 = timeLine3.ContentObj;
            if (r50Var3 != null) {
                this.f160469g.f331518i = r50Var3.f408750h.size();
            } else {
                this.f160469g.f331518i = 0;
            }
            if (this.f160469g.d()) {
                SnsMethodCalculate.markEndTimeMs("calNums", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
                i17 = 1;
            } else if (this.f160469g.e()) {
                SnsMethodCalculate.markEndTimeMs("calNums", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
                i17 = 2;
            } else {
                SnsMethodCalculate.markEndTimeMs("calNums", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
                i17 = 3;
            }
            map2.put(Integer.valueOf(i26), Integer.valueOf(i27));
            map3.put(Integer.valueOf(i26), Integer.valueOf(i17));
            i27 += i17;
            HashMap map5 = map;
            map5.put(Integer.valueOf(i26), Integer.valueOf(i16));
            SnsMethodCalculate.markStartTimeMs("calImage", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
            if (z17 && i19 == 0) {
                SnsMethodCalculate.markEndTimeMs("calImage", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
                i18 = 0;
            } else {
                int i37 = (i17 < 1 || !SnsInfo.isPhotoType(this.f160469g.f331517h)) ? 0 : 1;
                if (i17 >= 2 && SnsInfo.isPhotoType(this.f160469g.f331512c)) {
                    i37++;
                }
                if (i17 >= 3 && SnsInfo.isPhotoType(this.f160469g.f331520k)) {
                    i37++;
                }
                SnsMethodCalculate.markEndTimeMs("calImage", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
                i18 = i37;
            }
            i28 = i16 + i18;
            i19 += i17;
            i26++;
            map4 = map5;
            str2 = str;
        }
        this.f160467e = i26;
        this.f160468f = list.size();
        this.f160466d = list;
        Vibrator vibrator = pw3.x0.f331597a;
        SnsMethodCalculate.markStartTimeMs("calTime", "com.tencent.mm.plugin.sns.data.SnsUtil");
        System.currentTimeMillis();
        SnsMethodCalculate.markEndTimeMs("calTime", "com.tencent.mm.plugin.sns.data.SnsUtil");
        this.f160471i.b(this.f160466d, map2, map3, map4, this.f160468f, this.f160467e);
        SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
    }
}
