package com.tencent.mm.plugin.ipcall.model;

import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes10.dex */
public class l {

    /* renamed from: c, reason: collision with root package name */
    public static l f134008c;

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f134009a = null;

    /* renamed from: b, reason: collision with root package name */
    public final IListener f134010b;

    public l() {
        final b0 b0Var = b0.f50648d;
        this.f134010b = new IListener<CheckResUpdateCacheFileEvent>(b0Var) { // from class: com.tencent.mm.plugin.ipcall.model.IPCallFeedbackConfigUpdater$1
            {
                this.__eventId = 905296653;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws Throwable {
                CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent = (CheckResUpdateCacheFileEvent) iEvent;
                if (checkResUpdateCacheFileEvent.f51400g.f214046a == 39) {
                    m2.j("MicroMsg.IPCallFeedbackConfigUpdater", "checkResUpdateListener callback", null);
                    byte[] bArrO = w6.O(checkResUpdateCacheFileEvent.f51400g.f214048c, 0, -1);
                    if (bArrO != null) {
                        this.f133989d.a(bArrO);
                    } else {
                        m2.e("MicroMsg.IPCallFeedbackConfigUpdater", "checkResUpdateListener file not exist", null);
                    }
                }
                return false;
            }
        };
    }

    public boolean a(byte[] bArr) {
        try {
            try {
                Map mapC = da.c(new String(bArr), "feedbackconfig", null);
                if (mapC == null) {
                    m2.e("MicroMsg.IPCallFeedbackConfigUpdater", "parse xml feedbackconfig error", null);
                    return false;
                }
                ArrayList arrayList = new ArrayList();
                int i16 = 0;
                while (true) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(".feedbackconfig.resourceslist.resources");
                    sb6.append(i16 == 0 ? "" : Integer.valueOf(i16));
                    String string = sb6.toString();
                    String str = (String) mapC.get(string + ".$langid");
                    if (str == null) {
                        m2.j("MicroMsg.IPCallFeedbackConfigUpdater", "feedbackResource parse finished count:%d", Integer.valueOf(arrayList.size()));
                        this.f134009a = arrayList;
                        return true;
                    }
                    i16++;
                    bz2.f fVar = new bz2.f();
                    fVar.f18731a = str;
                    fVar.f18732b = new ArrayList();
                    String str2 = string + ".string";
                    int i17 = 0;
                    while (true) {
                        bz2.e eVar = new bz2.e();
                        StringBuilder sb7 = new StringBuilder();
                        sb7.append(str2);
                        sb7.append(i17 == 0 ? "" : Integer.valueOf(i17));
                        String string2 = sb7.toString();
                        String str3 = (String) mapC.get(string2);
                        if (str3 == null) {
                            break;
                        }
                        String str4 = (String) mapC.get(string2 + ".$id");
                        if (str4 == null) {
                            break;
                        }
                        i17++;
                        eVar.f18729a = str4;
                        eVar.f18730b = str3;
                        fVar.f18732b.add(eVar);
                    }
                    fVar.f18732b.size();
                    arrayList.add(fVar);
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.IPCallFeedbackConfigUpdater", e16, "", new Object[0]);
                m2.e("MicroMsg.IPCallFeedbackConfigUpdater", "parse ipcall feedback config error: %s", e16.getMessage());
                return false;
            }
        } catch (Exception e17) {
            m2.n("MicroMsg.IPCallFeedbackConfigUpdater", e17, "", new Object[0]);
            m2.e("MicroMsg.IPCallFeedbackConfigUpdater", "parse ipcall feedback config new string error: %s", e17.getMessage());
            return false;
        }
    }
}
