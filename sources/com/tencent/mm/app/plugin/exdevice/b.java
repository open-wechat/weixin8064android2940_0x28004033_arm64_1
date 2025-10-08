package com.tencent.mm.app.plugin.exdevice;

import bu0.z;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.ExDeviceChattingUIStateEvent;
import com.tencent.mm.autogen.events.OpFromExDeviceEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import dl.kn;
import java.util.HashMap;
import java.util.Map;
import nt0.b2;
import nx4.c;
import rg0.j1;
import vj.n;
import vj.o;

/* loaded from: classes7.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final c f51065a;

    /* renamed from: b, reason: collision with root package name */
    public ChattingUIExDeviceLogic$OpFromExDeviceEventListener f51066b;

    /* renamed from: c, reason: collision with root package name */
    public ChattingUIExDeviceLogic$ExDeviceChattingUIStateEventListener f51067c;

    /* renamed from: d, reason: collision with root package name */
    public String f51068d;

    /* renamed from: e, reason: collision with root package name */
    public Map f51069e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f51070f = true;

    /* JADX WARN: Type inference failed for: r1v6, types: [com.tencent.mm.app.plugin.exdevice.ChattingUIExDeviceLogic$ExDeviceChattingUIStateEventListener] */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.tencent.mm.app.plugin.exdevice.ChattingUIExDeviceLogic$OpFromExDeviceEventListener] */
    public b(c cVar) {
        this.f51065a = cVar;
        if (this.f51066b == null) {
            this.f51066b = new IListener<OpFromExDeviceEvent>() { // from class: com.tencent.mm.app.plugin.exdevice.ChattingUIExDeviceLogic$OpFromExDeviceEventListener
                {
                    super(b0.f50648d);
                    this.__eventId = 1739921302;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    Map map;
                    OpFromExDeviceEvent opFromExDeviceEvent = (OpFromExDeviceEvent) iEvent;
                    c cVar2 = this.f51061d.f51065a;
                    if (cVar2 == null) {
                        m2.e("MicroMsg.exdevice.ChattingUIExDeviceLogic", "context == null", null);
                    } else {
                        cVar2.Y();
                        if (this.f51061d.f51065a.f315264l.isFinishing()) {
                            m2.e("MicroMsg.exdevice.ChattingUIExDeviceLogic", "context isFinishing", null);
                        } else {
                            kn knVar = opFromExDeviceEvent.f51937g;
                            int i16 = knVar.f213426a;
                            String str = knVar.f213428c;
                            m2.j("MicroMsg.exdevice.ChattingUIExDeviceLogic", "opcode is %d, brand name is %s", Integer.valueOf(i16), str);
                            if (!this.f51061d.f51065a.v().equals(str)) {
                                m2.j("MicroMsg.exdevice.ChattingUIExDeviceLogic", "not current brandname", null);
                            } else if (i16 == 1) {
                                b bVar = this.f51061d;
                                int i17 = opFromExDeviceEvent.f51937g.f213430e;
                                bVar.getClass();
                                m2.j("MicroMsg.exdevice.ChattingUIExDeviceLogic", "handleConnectFailedReason, reason : %d, brand name : %s", Integer.valueOf(i17), str);
                                o oVarB = z.b(str);
                                if (!b.a(oVarB)) {
                                    m2.s("MicroMsg.exdevice.ChattingUIExDeviceLogic", "It's not a biz, brandName(%s).", str);
                                } else if (oVarB.K0(false).e().f383036b == 1) {
                                    bVar.f51065a.f315264l.setMMSubTitle((String) null);
                                }
                            } else if (i16 == 2) {
                                b bVar2 = this.f51061d;
                                kn knVar2 = opFromExDeviceEvent.f51937g;
                                int i18 = knVar2.f213429d;
                                String str2 = knVar2.f213427b;
                                synchronized (bVar2) {
                                    m2.j("MicroMsg.exdevice.ChattingUIExDeviceLogic", "now connect state : %d", Integer.valueOf(i18));
                                    if (bVar2.f51065a == null || x8.K0(str)) {
                                        m2.s("MicroMsg.exdevice.ChattingUIExDeviceLogic", "context is null or brandName is null or nil.", null);
                                    } else {
                                        o oVarB2 = z.b(str);
                                        if (b.a(oVarB2)) {
                                            if (bVar2.f51069e == null) {
                                                bVar2.f51069e = new HashMap();
                                            }
                                            Map map2 = bVar2.f51069e;
                                            if (!str.equals(bVar2.f51068d)) {
                                                bVar2.f51068d = str;
                                                ((HashMap) map2).clear();
                                            }
                                            if (oVarB2.K0(false).e().f383036b == 1) {
                                                bVar2.f51065a.f315264l.setMMSubTitle((String) null);
                                            } else if (i18 == -1) {
                                                bVar2.f51065a.f315264l.setMMSubTitle((String) null);
                                            } else if (i18 != 0) {
                                                if (i18 != 1) {
                                                    if (i18 == 2) {
                                                        HashMap map3 = (HashMap) map2;
                                                        map3.put(str2, Boolean.TRUE);
                                                        BaseChattingUIFragment baseChattingUIFragment = bVar2.f51065a.f315264l;
                                                        baseChattingUIFragment.setMMSubTitle(baseChattingUIFragment.getString(R.string.c3b, Integer.valueOf(map3.size())));
                                                        m2.j("MicroMsg.exdevice.ChattingUIExDeviceLogic", "now connected(deviceId : %s), set the tips gone", str2);
                                                    } else if (i18 == 4) {
                                                        HashMap map4 = (HashMap) map2;
                                                        if (map4.remove(str2) != null) {
                                                            m2.j("MicroMsg.exdevice.ChattingUIExDeviceLogic", "disconnected(deviceId : %s) successfully.", str2);
                                                        }
                                                        BaseChattingUIFragment baseChattingUIFragment2 = bVar2.f51065a.f315264l;
                                                        baseChattingUIFragment2.setMMSubTitle(baseChattingUIFragment2.getString(R.string.c3b, Integer.valueOf(map4.size())));
                                                    }
                                                } else if (((HashMap) map2).size() == 0) {
                                                    bVar2.f51065a.f315264l.setMMSubTitle(R.string.c3c);
                                                }
                                            } else if (((HashMap) map2).size() == 0) {
                                                bVar2.f51065a.f315264l.setMMSubTitle(R.string.c3d);
                                            }
                                        } else {
                                            m2.s("MicroMsg.exdevice.ChattingUIExDeviceLogic", "It's not a biz, brandName(%s).", str);
                                        }
                                    }
                                }
                            } else if (i16 == 3 && (map = this.f51061d.f51069e) != null) {
                                ((HashMap) map).clear();
                                m2.j("MicroMsg.exdevice.ChattingUIExDeviceLogic", "clear connected device ids successfully.", null);
                            }
                        }
                    }
                    return false;
                }
            };
        }
        alive();
        if (this.f51067c == null) {
            this.f51067c = new IListener<ExDeviceChattingUIStateEvent>() { // from class: com.tencent.mm.app.plugin.exdevice.ChattingUIExDeviceLogic$ExDeviceChattingUIStateEventListener
                {
                    super(b0.f50648d);
                    this.__eventId = -1946755012;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    ((ExDeviceChattingUIStateEvent) iEvent).f51464g.f212684a = this.f51060d.f51070f;
                    return true;
                }
            };
        }
        alive();
    }

    public static boolean a(o oVar) {
        n nVarK0;
        return (oVar == null || (nVarK0 = oVar.K0(false)) == null || nVarK0.e() == null || !nVarK0.e().a()) ? false : true;
    }

    public void b(int i16, o oVar) {
        c cVar = this.f51065a;
        if (cVar == null) {
            m2.e("MicroMsg.exdevice.ChattingUIExDeviceLogic", "notifySwitchView, context is null, maybe has been released", null);
            return;
        }
        String strV = cVar.v();
        if (b2.E(strV) && a(oVar)) {
            j1.e().j(new a(this, i16, strV));
        }
    }
}
