package pq3;

import com.tencent.mm.autogen.events.ExtGetSnsDataEvent;
import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.vfs.w6;
import dl.h8;
import java.util.LinkedList;
import java.util.List;
import wq4.q84;
import wq4.r50;

/* loaded from: classes4.dex */
public class q extends com.tencent.mm.sdk.event.n {
    public q() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        String str;
        String str2;
        String str3;
        String str4;
        r50 r50Var;
        int i16;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ExtGetSnsDataEventListener");
        ExtGetSnsDataEvent extGetSnsDataEvent = (ExtGetSnsDataEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ExtGetSnsDataEventListener");
        z = false;
        z = false;
        z = false;
        boolean z16 = false;
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ExtGetSnsDataEventListener", "ExtGetSnsDataEvent arrived before account was ready, ignore it.", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ExtGetSnsDataEventListener");
        } else if (!(extGetSnsDataEvent instanceof ExtGetSnsDataEvent)) {
            com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.ExtGetSnsDataEventListener", "mismatched event", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ExtGetSnsDataEventListener");
        } else if (extGetSnsDataEvent.f51544g.f212912a == null) {
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ExtGetSnsDataEventListener");
        } else {
            SnsInfo snsInfo = new SnsInfo();
            snsInfo.convertFrom(extGetSnsDataEvent.f51544g.f212912a);
            if (snsInfo.localid <= 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ExtGetSnsDataEventListener", "sns == null || sns.getLocalid()<=0", null);
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ExtGetSnsDataEventListener");
            } else {
                TimeLineObject timeLine = snsInfo.getTimeLine();
                h8 h8Var = extGetSnsDataEvent.f51545h;
                h8Var.f213005e = 0;
                h8Var.f213009i = 0;
                h8Var.f213010j = 0;
                h8Var.f213007g = new LinkedList();
                h8Var.f213008h = new LinkedList();
                r50 r50Var2 = timeLine.ContentObj;
                if (r50Var2 != null) {
                    int i17 = r50Var2.f408747e;
                    h8Var.f213005e = i17;
                    if (!SnsInfo.isPhotoType(i17) && (i16 = (r50Var = timeLine.ContentObj).f408747e) != 7 && i16 != 8) {
                        ((LinkedList) h8Var.f213007g).add(r50Var.f408749g);
                    } else if (timeLine.ContentObj.f408750h != null) {
                        for (int i18 = 0; i18 < timeLine.ContentObj.f408750h.size(); i18++) {
                            List list = h8Var.f213007g;
                            com.tencent.mm.plugin.sns.model.i1 i1VarNa = com.tencent.mm.plugin.sns.model.l4.Na();
                            q84 q84Var = (q84) timeLine.ContentObj.f408750h.get(i18);
                            i1VarNa.getClass();
                            SnsMethodCalculate.markStartTimeMs("getSnsThumbImgUri", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                            if (q84Var == null || (str4 = q84Var.f408099d) == null || str4.equals("")) {
                                SnsMethodCalculate.markEndTimeMs("getSnsThumbImgUri", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                                str = null;
                            } else {
                                str = f6.d(com.tencent.mm.plugin.sns.model.l4.ga(), q84Var.f408099d) + pw3.x0.W(q84Var);
                                if (w6.k(str)) {
                                    SnsMethodCalculate.markEndTimeMs("getSnsThumbImgUri", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                                } else {
                                    str = q84Var.f408104i;
                                    SnsMethodCalculate.markEndTimeMs("getSnsThumbImgUri", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                                }
                            }
                            ((LinkedList) list).add(str);
                            List list2 = h8Var.f213008h;
                            com.tencent.mm.plugin.sns.model.i1 i1VarNa2 = com.tencent.mm.plugin.sns.model.l4.Na();
                            q84 q84Var2 = (q84) timeLine.ContentObj.f408750h.get(i18);
                            i1VarNa2.getClass();
                            SnsMethodCalculate.markStartTimeMs("getSnsBigImgUri", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                            if (q84Var2 == null || (str3 = q84Var2.f408099d) == null || str3.equals("")) {
                                SnsMethodCalculate.markEndTimeMs("getSnsBigImgUri", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                                str2 = null;
                            } else {
                                str2 = f6.d(com.tencent.mm.plugin.sns.model.l4.ga(), q84Var2.f408099d) + pw3.x0.L(q84Var2);
                                if (w6.k(str2)) {
                                    SnsMethodCalculate.markEndTimeMs("getSnsBigImgUri", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                                } else {
                                    str2 = q84Var2.f408102g;
                                    SnsMethodCalculate.markEndTimeMs("getSnsBigImgUri", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                                }
                            }
                            ((LinkedList) list2).add(str2);
                            if (i18 == 0 && timeLine.ContentObj.f408750h.get(i18) != null) {
                                h8Var.f213009i = (int) ((q84) timeLine.ContentObj.f408750h.get(i18)).f408109p.f409681d;
                                h8Var.f213010j = (int) ((q84) timeLine.ContentObj.f408750h.get(i18)).f408109p.f409682e;
                            }
                        }
                    }
                }
                h8Var.f213006f = ((LinkedList) h8Var.f213007g).size();
                h8Var.f213002b = snsInfo.localid;
                h8Var.f213001a = snsInfo.getUserName();
                h8Var.f213003c = timeLine.ContentDesc;
                h8Var.f213004d = timeLine.CreateTime;
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ExtGetSnsDataEventListener");
                z16 = true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ExtGetSnsDataEventListener");
        return z16;
    }
}
