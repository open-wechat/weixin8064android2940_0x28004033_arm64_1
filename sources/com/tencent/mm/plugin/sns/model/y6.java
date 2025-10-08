package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.autogen.mmdata.rpt.TimelineMissReadJumpBtnClickActionStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public class y6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jx3.u f155034d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jx3.t f155035e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f155036f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f155037g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f155038h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b7 f155039i;

    public y6(b7 b7Var, jx3.u uVar, jx3.t tVar, long j16, String str, int i16) {
        this.f155039i = b7Var;
        this.f155034d = uVar;
        this.f155035e = tVar;
        this.f155036f = j16;
        this.f155037g = str;
        this.f155038h = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int size;
        LinkedList linkedList;
        int size2;
        jx3.u uVar;
        String str;
        String str2;
        LinkedList linkedList2;
        String str3 = "run";
        String str4 = "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager$5";
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager$5");
        SnsMethodCalculate.markStartTimeMs("access$1400", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        b7 b7Var = this.f155039i;
        jx3.u uVar2 = this.f155034d;
        boolean zI = b7Var.i(uVar2);
        SnsMethodCalculate.markEndTimeMs("access$1400", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        if (zI) {
            LinkedList linkedList3 = new LinkedList(uVar2.f284566g);
            LinkedList linkedList4 = uVar2.f284563d;
            linkedList3.removeAll(linkedList4);
            LinkedList linkedList5 = new LinkedList();
            LinkedList linkedList6 = new LinkedList();
            int i16 = 0;
            for (int i17 = 0; i17 < linkedList4.size(); i17++) {
                b7.b(b7Var);
                if (i17 < i16 * 50) {
                    List list = (List) linkedList5.peekLast();
                    if (list != null) {
                        list.add((Long) linkedList4.get(i17));
                    }
                } else {
                    i16++;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add((Long) linkedList4.get(i17));
                    linkedList5.add(arrayList);
                }
            }
            int i18 = 0;
            for (int i19 = 0; i19 < linkedList3.size(); i19++) {
                b7.b(b7Var);
                if (i19 < i18 * 50) {
                    List list2 = (List) linkedList6.peekLast();
                    if (list2 != null) {
                        list2.add((Long) linkedList3.get(i19));
                    }
                } else {
                    i18++;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add((Long) linkedList3.get(i19));
                    linkedList6.add(arrayList2);
                }
            }
            int iMax = Math.max(linkedList6.size(), linkedList5.size());
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i26 = 0;
            while (i26 < iMax) {
                StringBuffer stringBuffer = new StringBuffer();
                StringBuffer stringBuffer2 = new StringBuffer();
                if (i26 < linkedList5.size()) {
                    List list3 = (List) linkedList5.get(i26);
                    size = list3.size();
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        stringBuffer.append(pw3.x0.s0(((Long) it.next()).longValue()));
                        stringBuffer.append("|");
                    }
                } else {
                    size = 0;
                }
                if (i26 < linkedList6.size()) {
                    List list4 = (List) linkedList6.get(i26);
                    size2 = list4.size();
                    Iterator it5 = list4.iterator();
                    while (it5.hasNext()) {
                        stringBuffer2.append(pw3.x0.s0(((Long) it5.next()).longValue()));
                        stringBuffer2.append("|");
                        linkedList5 = linkedList5;
                    }
                    linkedList = linkedList5;
                } else {
                    linkedList = linkedList5;
                    size2 = 0;
                }
                jx3.t tVar = this.f155035e;
                int size3 = tVar.f284560d.size() - 1;
                while (true) {
                    if (size3 < 0) {
                        uVar = null;
                        break;
                    }
                    uVar = (jx3.u) tVar.f284560d.get(size3);
                    jx3.t tVar2 = tVar;
                    if (uVar != null && !x8.L0(uVar.f284563d)) {
                        break;
                    }
                    size3--;
                    tVar = tVar2;
                }
                if (uVar != null) {
                    linkedList2 = linkedList6;
                    long j16 = uVar.f284564e;
                    str = str3;
                    str2 = str4;
                    int i27 = j16 == uVar2.f284564e ? 1 : 2;
                    TimelineMissReadJumpBtnClickActionStruct timelineMissReadJumpBtnClickActionStruct = new TimelineMissReadJumpBtnClickActionStruct();
                    timelineMissReadJumpBtnClickActionStruct.f58338e = this.f155036f;
                    timelineMissReadJumpBtnClickActionStruct.f58339f = ((Long) uVar2.f284566g.peek()).longValue();
                    timelineMissReadJumpBtnClickActionStruct.f58337d = timelineMissReadJumpBtnClickActionStruct.b("SessionId", this.f155037g, true);
                    timelineMissReadJumpBtnClickActionStruct.f58340g = i27;
                    timelineMissReadJumpBtnClickActionStruct.f58341h = this.f155038h;
                    timelineMissReadJumpBtnClickActionStruct.f58342i = timelineMissReadJumpBtnClickActionStruct.b("JumpBreakLayerFeeds", stringBuffer.toString(), true);
                    timelineMissReadJumpBtnClickActionStruct.f58343j = size;
                    timelineMissReadJumpBtnClickActionStruct.f58344k = timelineMissReadJumpBtnClickActionStruct.b("JumpBreakLayerExposureFeeds", stringBuffer2.toString(), true);
                    timelineMissReadJumpBtnClickActionStruct.f58345l = size2;
                    timelineMissReadJumpBtnClickActionStruct.f58346m = x8.H1(uVar2.f284564e);
                    timelineMissReadJumpBtnClickActionStruct.f58347n = jCurrentTimeMillis;
                    timelineMissReadJumpBtnClickActionStruct.f58348o = i26;
                    timelineMissReadJumpBtnClickActionStruct.f58349p = iMax;
                    timelineMissReadJumpBtnClickActionStruct.k();
                    i26++;
                    str3 = str;
                    str4 = str2;
                    linkedList5 = linkedList;
                    linkedList6 = linkedList2;
                } else {
                    str = str3;
                    str2 = str4;
                    linkedList2 = linkedList6;
                }
                TimelineMissReadJumpBtnClickActionStruct timelineMissReadJumpBtnClickActionStruct2 = new TimelineMissReadJumpBtnClickActionStruct();
                timelineMissReadJumpBtnClickActionStruct2.f58338e = this.f155036f;
                timelineMissReadJumpBtnClickActionStruct2.f58339f = ((Long) uVar2.f284566g.peek()).longValue();
                timelineMissReadJumpBtnClickActionStruct2.f58337d = timelineMissReadJumpBtnClickActionStruct2.b("SessionId", this.f155037g, true);
                timelineMissReadJumpBtnClickActionStruct2.f58340g = i27;
                timelineMissReadJumpBtnClickActionStruct2.f58341h = this.f155038h;
                timelineMissReadJumpBtnClickActionStruct2.f58342i = timelineMissReadJumpBtnClickActionStruct2.b("JumpBreakLayerFeeds", stringBuffer.toString(), true);
                timelineMissReadJumpBtnClickActionStruct2.f58343j = size;
                timelineMissReadJumpBtnClickActionStruct2.f58344k = timelineMissReadJumpBtnClickActionStruct2.b("JumpBreakLayerExposureFeeds", stringBuffer2.toString(), true);
                timelineMissReadJumpBtnClickActionStruct2.f58345l = size2;
                timelineMissReadJumpBtnClickActionStruct2.f58346m = x8.H1(uVar2.f284564e);
                timelineMissReadJumpBtnClickActionStruct2.f58347n = jCurrentTimeMillis;
                timelineMissReadJumpBtnClickActionStruct2.f58348o = i26;
                timelineMissReadJumpBtnClickActionStruct2.f58349p = iMax;
                timelineMissReadJumpBtnClickActionStruct2.k();
                i26++;
                str3 = str;
                str4 = str2;
                linkedList5 = linkedList;
                linkedList6 = linkedList2;
            }
        }
        SnsMethodCalculate.markEndTimeMs(str3, str4);
    }
}
