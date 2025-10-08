package com.tencent.mm.plugin.subapp.jdbiz;

import android.os.Looper;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.NotifyStartWebViewParamsEvent;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import dl.yl;
import java.util.HashMap;
import nt0.ac;
import nt0.n8;
import wq4.b4;
import yy0.j1;

/* loaded from: classes9.dex */
public class l implements ac {

    /* renamed from: d, reason: collision with root package name */
    public final IListener f162230d;

    public l() {
        final b0 b0Var = b0.f50648d;
        this.f162230d = new IListener<NotifyStartWebViewParamsEvent>(b0Var) { // from class: com.tencent.mm.plugin.subapp.jdbiz.JDSysMsgNotifyLsn$1
            {
                this.__eventId = -382749404;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                String str;
                String str2;
                NotifyStartWebViewParamsEvent notifyStartWebViewParamsEvent = (NotifyStartWebViewParamsEvent) iEvent;
                if (!(notifyStartWebViewParamsEvent instanceof NotifyStartWebViewParamsEvent)) {
                    return false;
                }
                yl ylVar = notifyStartWebViewParamsEvent.f51899g;
                if (ylVar.f214658b == null || (str = ylVar.f214657a) == null || !"bizjd".equals(str)) {
                    return false;
                }
                yl ylVar2 = notifyStartWebViewParamsEvent.f51899g;
                String string = ylVar2.f214658b.getString(ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID);
                boolean z16 = x8.f182599a;
                if (string == null) {
                    string = "";
                }
                String string2 = ylVar2.f214658b.getString("jump_url");
                g0.INSTANCE.c(11179, string2 != null ? string2 : "", q.ga().Ca().f162238b, 4);
                o oVarCa = q.ga().Ca();
                if (oVarCa != null && (str2 = oVarCa.f162238b) != null && str2.equals(string)) {
                    q.ga().aa();
                    q.ga().da();
                }
                this.f162219d.f162230d.dead();
                return false;
            }
        };
    }

    @Override // nt0.ac
    public void D0(p0 p0Var) {
        m2.j("MicroMsg.JDSysMsgNotifyLsn", "receivemsg jd", null);
        b4 b4Var = p0Var.f66635a;
        if (b4Var == null) {
            m2.e("MicroMsg.JDSysMsgNotifyLsn", "onPreAddMessage cmdAM is null", null);
            return;
        }
        o oVar = new o();
        oVar.b(j1.g(b4Var.f395287h));
        String str = oVar.f162237a;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        m2.j("MicroMsg.JDSysMsgNotifyLsn", "bizType ".concat(str), null);
        if (x8.K0(oVar.f162237a)) {
            m2.e("MicroMsg.JDSysMsgNotifyLsn", "bizTye is null or nil", null);
        } else if (x8.K0(oVar.f162238b)) {
            m2.e("MicroMsg.JDSysMsgNotifyLsn", "activity id is null", null);
        } else if (!oVar.c(q.ga().Ca())) {
            m2.j("MicroMsg.JDSysMsgNotifyLsn", "fo zu baoyou! the activityid is same", null);
        } else if (!q.ga().Fa()) {
            m2.e("MicroMsg.JDSysMsgNotifyLsn", "no config entrance, ignore msg", null);
        } else if (oVar.f162237a.equals("3")) {
            b4Var.f395293q = null;
            if (x8.K0(oVar.f162248l) || x8.K0(oVar.f162251o) || x8.K0(oVar.f162249m) || x8.K0(oVar.f162250n) || x8.K0(oVar.f162247k)) {
                m2.e("MicroMsg.JDSysMsgNotifyLsn", "invalid params", null);
            } else if (oVar.d()) {
                m2.j("MicroMsg.JDSysMsgNotifyLsn", "ingore msg due to msg is expired", null);
            } else {
                q qVarGa = q.ga();
                String str2 = oVar.f162238b;
                qVarGa.getClass();
                if (x8.K0(str2) ? false : ((HashMap) qVarGa.f162257e).containsKey(str2)) {
                    m2.j("MicroMsg.JDSysMsgNotifyLsn", "activity id already show, " + oVar.f162238b, null);
                } else if (oVar.c(q.ga().Ca())) {
                    q qVarGa2 = q.ga();
                    String str3 = oVar.f162238b;
                    qVarGa2.getClass();
                    if (!x8.K0(str3)) {
                        ((HashMap) qVarGa2.f162257e).put(str3, 1);
                    }
                    m2.j("MicroMsg.JDSysMsgNotifyLsn", "add activity id" + oVar.f162238b, null);
                    new q3(Looper.getMainLooper()).post(new k(this, oVar));
                } else {
                    m2.j("MicroMsg.JDSysMsgNotifyLsn", "the remind activitid is same", null);
                }
            }
            q.Ka(oVar);
        } else if (oVar.f162237a.equals("1")) {
            q.Ka(oVar);
        } else if (oVar.f162237a.equals("2")) {
            q.Ka(oVar);
            String strYa = q.ga().Ba().f162234a;
            if (x8.K0(strYa)) {
                strYa = q.ga().ya();
            }
            g0.INSTANCE.c(11178, strYa, oVar.f162238b, 3, 1);
        }
        n8.b().q().i(true);
    }

    @Override // nt0.ac
    public void U0(r0 r0Var) {
    }
}
