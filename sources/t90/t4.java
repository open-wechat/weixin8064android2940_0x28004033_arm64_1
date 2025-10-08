package t90;

import android.database.Cursor;
import com.tencent.mm.autogen.events.MusicActionEvent;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.event.IEvent;
import dl.fk;
import dl.gk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class t4 extends com.tencent.mm.sdk.event.n {
    public t4() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.MusicActionListener");
        MusicActionEvent musicActionEvent = (MusicActionEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.MusicActionListener");
        if (rg0.j1.a()) {
            if (musicActionEvent instanceof MusicActionEvent) {
                int i16 = musicActionEvent.f51854g.f212806a;
                gk gkVar = musicActionEvent.f51855h;
                if (i16 == -6) {
                    com.tencent.mm.plugin.sns.storage.a2 a2VarIc = com.tencent.mm.plugin.sns.model.l4.ic();
                    fk fkVar = musicActionEvent.f51854g;
                    String str = fkVar.f212807b.f272625y;
                    boolean zEquals = nt0.w1.s().equals(fkVar.f212807b.f272625y);
                    a2VarIc.getClass();
                    SnsMethodCalculate.markStartTimeMs("getUserMusicTimeLine", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
                    Cursor cursorA = a2VarIc.f156212d.a("select *,rowid from SnsInfo " + a2VarIc.R0(str, zEquals) + " AND (type = 4 OR type = 42 OR type = 47)", null, 2);
                    ArrayList arrayList = new ArrayList();
                    while (cursorA.moveToNext()) {
                        SnsInfo snsInfo = new SnsInfo();
                        snsInfo.convertFrom(cursorA);
                        arrayList.add(snsInfo);
                    }
                    cursorA.close();
                    SnsMethodCalculate.markEndTimeMs("getUserMusicTimeLine", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
                    gkVar.f212934c = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        SnsInfo snsInfo2 = (SnsInfo) it.next();
                        h50.e eVar = (h50.e) bv4.n0.c(h50.e.class);
                        String strFa = com.tencent.mm.plugin.sns.model.l4.fa();
                        TimeLineObject timeLine = snsInfo2.getTimeLine();
                        ((g50.e) eVar).getClass();
                        ((ArrayList) gkVar.f212934c).add(iv0.u.c(strFa, timeLine, 8, null));
                    }
                } else if (i16 == -5) {
                    com.tencent.mm.plugin.sns.storage.a2 a2VarIc2 = com.tencent.mm.plugin.sns.model.l4.ic();
                    a2VarIc2.getClass();
                    SnsMethodCalculate.markStartTimeMs("getAllMusicTimeLine", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
                    Cursor cursorA2 = a2VarIc2.f156212d.a("select *,rowid from SnsInfo where (type = 4 ORtype = 42 ORtype = 47) AND  (sourceType & 2 != 0 ) " + com.tencent.mm.plugin.sns.storage.a2.f156200o, null, 2);
                    ArrayList arrayList2 = new ArrayList();
                    while (cursorA2.moveToNext()) {
                        SnsInfo snsInfo3 = new SnsInfo();
                        snsInfo3.convertFrom(cursorA2);
                        arrayList2.add(snsInfo3);
                    }
                    cursorA2.close();
                    SnsMethodCalculate.markEndTimeMs("getAllMusicTimeLine", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
                    gkVar.f212934c = new ArrayList();
                    Iterator it5 = arrayList2.iterator();
                    while (it5.hasNext()) {
                        SnsInfo snsInfo4 = (SnsInfo) it5.next();
                        List list = gkVar.f212934c;
                        h50.e eVar2 = (h50.e) bv4.n0.c(h50.e.class);
                        String strFa2 = com.tencent.mm.plugin.sns.model.l4.fa();
                        TimeLineObject timeLine2 = snsInfo4.getTimeLine();
                        ((g50.e) eVar2).getClass();
                        ((ArrayList) list).add(iv0.u.c(strFa2, timeLine2, 1, null));
                    }
                }
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.MusicActionListener");
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MusicActionListener", "MusicActionEvent arrived before account was ready, ignore it.", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.MusicActionListener");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.MusicActionListener");
        return false;
    }
}
