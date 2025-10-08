package com.tencent.mm.kara.feature.bridge;

import cg0.b;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.GetSnsVideoFeatureGroupEvent;
import com.tencent.mm.kara.feature.feature.business.SnsVideoClickFeatureGroup;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.a2;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import dl.tg;
import wf0.e;

/* loaded from: classes9.dex */
public abstract class a {
    public static void a() {
        final b0 b0Var = b0.f50648d;
        new IListener<GetSnsVideoFeatureGroupEvent>(b0Var) { // from class: com.tencent.mm.kara.feature.bridge.KaraBridge$1
            {
                this.__eventId = 601395912;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                GetSnsVideoFeatureGroupEvent getSnsVideoFeatureGroupEvent = (GetSnsVideoFeatureGroupEvent) iEvent;
                m2.j("KaraBridge", "snsid:%s", getSnsVideoFeatureGroupEvent.f51764g.f214158a);
                a2 a2VarIc = l4.ic();
                tg tgVar = getSnsVideoFeatureGroupEvent.f51764g;
                SnsInfo snsInfoG1 = a2VarIc.g1(tgVar.f214158a);
                if (snsInfoG1 != null) {
                    SnsVideoClickFeatureGroup snsVideoClickFeatureGroup = new SnsVideoClickFeatureGroup(snsInfoG1);
                    b.f23556b.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j16 = r4.G().getLong("SnsFeatureStorage_create_time_v1", 0L);
                    boolean z16 = false;
                    if (j16 != 0 && jCurrentTimeMillis - j16 > (((((long) e.e()) * 1000) * 60) * 60) * 24) {
                        b.f23555a.getClass();
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        long j17 = r4.G().getLong("ChattingEventStorage_create_time_v1", 0L);
                        if (j17 != 0 && jCurrentTimeMillis2 - j17 > (((((long) e.e()) * 1000) * 60) * 60) * 24) {
                            z16 = true;
                        }
                    }
                    if (z16) {
                        tgVar.f214159b = snsVideoClickFeatureGroup;
                    } else {
                        tgVar.f214159b = null;
                        m2.e("KaraBridge", "SnsVideoClickFeatureGroup inValid", null);
                    }
                } else {
                    tgVar.f214159b = null;
                    m2.e("KaraBridge", "snsInfo null", null);
                }
                return true;
            }
        }.alive();
    }
}
