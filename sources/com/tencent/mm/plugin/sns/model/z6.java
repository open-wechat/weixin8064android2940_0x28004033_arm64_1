package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.autogen.mmdata.rpt.TimelineMissReadJumpBtnExposureStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public class z6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jx3.u f155063d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f155064e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ jx3.u f155065f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f155066g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f155067h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f155068i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f155069m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ b7 f155070n;

    public z6(b7 b7Var, jx3.u uVar, List list, jx3.u uVar2, long j16, String str, int i16, long j17) {
        this.f155070n = b7Var;
        this.f155063d = uVar;
        this.f155064e = list;
        this.f155065f = uVar2;
        this.f155066g = j16;
        this.f155067h = str;
        this.f155068i = i16;
        this.f155069m = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        b7 b7Var;
        int i16;
        LinkedList linkedList;
        int i17;
        long j16;
        String str = "run";
        String str2 = "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager$6";
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager$6");
        jx3.u uVar = this.f155063d;
        if (uVar != null) {
            TimelineMissReadJumpBtnExposureStruct timelineMissReadJumpBtnExposureStructF = com.tencent.mm.plugin.sns.statistics.l0.f155111l0.F();
            LinkedList linkedList2 = uVar.f284566g;
            LinkedList linkedList3 = new LinkedList(linkedList2);
            linkedList3.removeAll(uVar.f284563d);
            LinkedList linkedList4 = new LinkedList();
            LinkedList linkedList5 = new LinkedList();
            int i18 = 0;
            int i19 = 0;
            while (true) {
                int size = linkedList2.size();
                b7Var = this.f155070n;
                if (i18 >= size) {
                    break;
                }
                b7.b(b7Var);
                if (i18 < i19 * 50) {
                    List list = (List) linkedList4.peekLast();
                    if (list != null) {
                        list.add((Long) linkedList2.get(i18));
                    }
                } else {
                    i19++;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add((Long) linkedList2.get(i18));
                    linkedList4.add(arrayList);
                }
                i18++;
            }
            int i26 = 0;
            for (int i27 = 0; i27 < linkedList3.size(); i27++) {
                b7.b(b7Var);
                if (i27 < i26 * 50) {
                    List list2 = (List) linkedList5.peekLast();
                    if (list2 != null) {
                        list2.add((Long) linkedList3.get(i27));
                    }
                } else {
                    i26++;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add((Long) linkedList3.get(i27));
                    linkedList5.add(arrayList2);
                }
            }
            int iMax = Math.max(linkedList5.size(), linkedList4.size());
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i28 = 0;
            while (i28 < iMax) {
                StringBuffer stringBuffer = new StringBuffer();
                StringBuffer stringBuffer2 = new StringBuffer();
                if (i28 < linkedList4.size()) {
                    List list3 = (List) linkedList4.get(i28);
                    int size2 = list3.size();
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        stringBuffer.append(pw3.x0.s0(((Long) it.next()).longValue()));
                        stringBuffer.append("|");
                    }
                    i16 = size2;
                } else {
                    i16 = 0;
                }
                if (i28 < linkedList5.size()) {
                    List list4 = (List) linkedList5.get(i28);
                    int size3 = list4.size();
                    Iterator it5 = list4.iterator();
                    while (it5.hasNext()) {
                        stringBuffer2.append(pw3.x0.s0(((Long) it5.next()).longValue()));
                        stringBuffer2.append("|");
                        linkedList4 = linkedList4;
                    }
                    linkedList = linkedList4;
                    i17 = size3;
                } else {
                    linkedList = linkedList4;
                    i17 = 0;
                }
                Iterator it6 = this.f155064e.iterator();
                String str3 = str;
                LinkedList linkedList6 = linkedList5;
                int i29 = 0;
                int i36 = 0;
                while (it6.hasNext()) {
                    Iterator it7 = it6;
                    jx3.u uVar2 = (jx3.u) it6.next();
                    String str4 = str2;
                    int i37 = iMax;
                    SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
                    boolean zH = b7Var.h(uVar2);
                    SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
                    if (!zH) {
                        i36++;
                    } else if (!x8.L0(uVar2.f284563d)) {
                        i29++;
                    }
                    str2 = str4;
                    it6 = it7;
                    iMax = i37;
                }
                String str5 = str2;
                int i38 = iMax;
                jx3.u uVar3 = this.f155065f;
                if (uVar3 != null) {
                    LinkedList linkedList7 = uVar3.f284566g;
                    if (x8.L0(linkedList7)) {
                        j16 = jCurrentTimeMillis;
                    } else {
                        j16 = jCurrentTimeMillis;
                        timelineMissReadJumpBtnExposureStructF.f58366t = linkedList7.size() - uVar3.f284568i;
                        timelineMissReadJumpBtnExposureStructF.f58365s = linkedList7.size();
                    }
                    LinkedList linkedList8 = uVar3.f284563d;
                    if (!x8.L0(linkedList8)) {
                        timelineMissReadJumpBtnExposureStructF.f58368v = ((Long) linkedList7.peek()).longValue();
                        StringBuffer stringBuffer3 = new StringBuffer();
                        Iterator it8 = linkedList8.iterator();
                        while (it8.hasNext()) {
                            stringBuffer3.append(pw3.x0.s0(((Long) it8.next()).longValue()));
                            stringBuffer3.append("|");
                        }
                        timelineMissReadJumpBtnExposureStructF.f58367u = timelineMissReadJumpBtnExposureStructF.b("JumpBreakLayerFeeds", stringBuffer3.toString(), true);
                    }
                    if (!x8.L0(uVar3.f284570n) && !x8.L0(uVar3.f284571o)) {
                        StringBuffer stringBuffer4 = new StringBuffer();
                        Iterator it9 = uVar3.f284570n.iterator();
                        while (it9.hasNext()) {
                            stringBuffer4.append((String) it9.next());
                            stringBuffer4.append("#");
                        }
                        timelineMissReadJumpBtnExposureStructF.f58369w = timelineMissReadJumpBtnExposureStructF.b("AvatarList", stringBuffer4.toString(), true);
                        StringBuffer stringBuffer5 = new StringBuffer();
                        Iterator it10 = uVar3.f284571o.iterator();
                        while (it10.hasNext()) {
                            stringBuffer5.append(pw3.x0.s0(((Long) it10.next()).longValue()));
                            stringBuffer5.append("#");
                        }
                        timelineMissReadJumpBtnExposureStructF.f58370x = timelineMissReadJumpBtnExposureStructF.b("IdList", stringBuffer5.toString(), true);
                    }
                } else {
                    j16 = jCurrentTimeMillis;
                }
                timelineMissReadJumpBtnExposureStructF.f58364r = this.f155066g;
                timelineMissReadJumpBtnExposureStructF.f58350d = timelineMissReadJumpBtnExposureStructF.b("SessionId", this.f155067h, true);
                timelineMissReadJumpBtnExposureStructF.f58351e = timelineMissReadJumpBtnExposureStructF.b("NewFeeds", stringBuffer.toString(), true);
                timelineMissReadJumpBtnExposureStructF.f58352f = i16;
                timelineMissReadJumpBtnExposureStructF.f58353g = timelineMissReadJumpBtnExposureStructF.b("ExposureNewFeeds", stringBuffer2.toString(), true);
                timelineMissReadJumpBtnExposureStructF.f58354h = i17;
                timelineMissReadJumpBtnExposureStructF.f58355i = i29;
                timelineMissReadJumpBtnExposureStructF.f58356j = i36;
                timelineMissReadJumpBtnExposureStructF.f58357k = this.f155068i;
                timelineMissReadJumpBtnExposureStructF.f58362p = this.f155069m;
                long j17 = j16;
                timelineMissReadJumpBtnExposureStructF.f58359m = j17;
                timelineMissReadJumpBtnExposureStructF.f58360n = i28;
                timelineMissReadJumpBtnExposureStructF.f58361o = i38;
                timelineMissReadJumpBtnExposureStructF.k();
                i28++;
                jCurrentTimeMillis = j17;
                iMax = i38;
                linkedList5 = linkedList6;
                str = str3;
                str2 = str5;
                linkedList4 = linkedList;
            }
            String str6 = str;
            com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
            l0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("resetTimelineMissReadExposure", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            l0Var.M = new TimelineMissReadJumpBtnExposureStruct();
            SnsMethodCalculate.markEndTimeMs("resetTimelineMissReadExposure", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            str = str6;
            str2 = str2;
        }
        SnsMethodCalculate.markEndTimeMs(str, str2);
    }
}
