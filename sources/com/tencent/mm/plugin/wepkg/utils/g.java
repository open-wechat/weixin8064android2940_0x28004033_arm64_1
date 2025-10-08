package com.tencent.mm.plugin.wepkg.utils;

import android.database.Cursor;
import android.os.Looper;
import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.app.k2;
import com.tencent.mm.autogen.events.SendEntranceStateEvent;
import com.tencent.mm.autogen.events.WepkgNotifyEvent;
import com.tencent.mm.ipcinvoker.wx_extension.j0;
import com.tencent.mm.ipcinvoker.wx_extension.service.ToolsProcessIPCService;
import com.tencent.mm.plugin.wepkg.model.WepkgVersion;
import com.tencent.mm.plugin.wepkg.model.o0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import dl.x20;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import rg0.j1;

/* loaded from: classes6.dex */
public class g {

    /* renamed from: a */
    public final k2 f178276a = new b(this);

    /* renamed from: b */
    public final IListener f178277b;

    /* renamed from: c */
    public final IListener f178278c;

    public g() {
        final b0 b0Var = b0.f50648d;
        this.f178277b = new IListener<SendEntranceStateEvent>(b0Var) { // from class: com.tencent.mm.plugin.wepkg.utils.WepkgListener$2
            {
                this.__eventId = -625487945;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                boolean z16 = ((SendEntranceStateEvent) iEvent).f52092g.f213447a;
                m2.j("MicroMsg.Wepkg.WepkgListener", "sendEntranceStateListener isInFindEntrance:%b", Boolean.valueOf(z16));
                if (!z16) {
                    return false;
                }
                r2 r2VarD = j1.u().d();
                y2 y2Var = y2.USERINFO_WEPKG_ENTRANCE_TRIGGER_DOWNLOAD_TIME_LONG;
                if (x8.H1(Long.valueOf(x8.r1((Long) r2VarD.m(y2Var, 0L))).longValue()) <= 60) {
                    return false;
                }
                j1.u().d().x(y2Var, Long.valueOf(x8.i1()));
                g.a(this.f178266d, 2);
                return false;
            }
        };
        this.f178278c = new IListener<WepkgNotifyEvent>(b0Var) { // from class: com.tencent.mm.plugin.wepkg.utils.WepkgListener$3
            {
                this.__eventId = -1170682909;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                dm4.e eVarO0;
                WepkgVersion wepkgVersionE;
                boolean zA;
                WepkgNotifyEvent wepkgNotifyEvent = (WepkgNotifyEvent) iEvent;
                boolean zA2 = com.tencent.mm.plugin.game.commlib.i.a();
                x20 x20Var = wepkgNotifyEvent.f52338g;
                switch (x20Var.f214538a) {
                    case 0:
                        if (!zA2) {
                            vu2.c.b().a("wepkg_download_retry", new d(this));
                        }
                        return false;
                    case 1:
                        if (!zA2) {
                            String str = x20Var.f214539b;
                            int i16 = x20Var.f214542e;
                            int i17 = x20Var.f214543f;
                            HashSet hashSet = new HashSet();
                            if (!x8.K0(str)) {
                                if (i17 == 0) {
                                    hashSet.add(str);
                                } else if (i17 == 1 && o0.d(str) != null) {
                                    hashSet.add(str);
                                }
                            }
                            com.tencent.mm.plugin.wepkg.version.f.b(hashSet, 1, i16, false);
                        }
                        return false;
                    case 2:
                        if (!zA2) {
                            dm4.f fVarS0 = dm4.f.S0();
                            String str2 = wepkgNotifyEvent.f52338g.f214539b;
                            x20Var.f214540c = fVarS0.f215009d && !x8.K0(str2) && (eVarO0 = fVarS0.O0(str2)) != null && eVarO0.field_bigPackageReady && eVarO0.field_preloadFilesReady;
                        }
                        return false;
                    case 3:
                        if (a3.q()) {
                            com.tencent.mm.plugin.wepkg.model.i iVarC = com.tencent.mm.plugin.wepkg.model.i.c();
                            synchronized (iVarC) {
                                r2 r2VarD = j1.u().d();
                                y2 y2Var = y2.USERINFO_WEPKG_EXPIRED_TIME_LONG;
                                if (x8.H1(Long.valueOf(x8.r1((Long) r2VarD.m(y2Var, 0L))).longValue()) > 86400) {
                                    j1.u().d().x(y2Var, Long.valueOf(x8.i1()));
                                    m2.j("MicroMsg.Wepkg.CleanWepkgMgr", "clean wepkg in one day", null);
                                    vu2.c.b().a("wepkg_expired_clean", new com.tencent.mm.plugin.wepkg.model.d(iVarC));
                                }
                            }
                        }
                        return false;
                    case 4:
                        if (!zA2 && (wepkgVersionE = o0.e(x20Var.f214539b)) != null) {
                            x20 x20Var2 = wepkgNotifyEvent.f52338g;
                            int i18 = wepkgVersionE.f178177z;
                            x20Var2.f214541d = i18;
                            m2.j("MicroMsg.Wepkg.WepkgListener", "total download count:%s", Integer.valueOf(i18));
                        }
                        return false;
                    case 5:
                        if (!zA2) {
                            r2 r2VarD2 = j1.u().d();
                            y2 y2Var2 = y2.USERINFO_WEPKG_FRONT_TRIGGER_DOWNLOAD_TIME_LONG;
                            if (x8.H1(Long.valueOf(x8.r1((Long) r2VarD2.m(y2Var2, 0L))).longValue()) > 60) {
                                j1.u().d().x(y2Var2, Long.valueOf(x8.i1()));
                                zA = g.a(this.f178267d, 1);
                            } else {
                                zA = false;
                            }
                            if (!zA) {
                                r2 r2VarD3 = j1.u().d();
                                y2 y2Var3 = y2.USERINFO_WEPKG_CHECK_DOWNLOAD_TIME_LONG;
                                if (x8.H1(Long.valueOf(x8.r1((Long) r2VarD3.m(y2Var3, 0L))).longValue()) > 1800) {
                                    j1.u().d().x(y2Var3, Long.valueOf(x8.i1()));
                                    WepkgNotifyEvent wepkgNotifyEvent2 = new WepkgNotifyEvent();
                                    wepkgNotifyEvent2.f52338g.f214538a = 0;
                                    wepkgNotifyEvent2.e();
                                }
                            }
                        }
                        return false;
                    case 6:
                        if (x8.K0(x20Var.f214539b)) {
                            com.tencent.mm.plugin.wepkg.model.i iVarC2 = com.tencent.mm.plugin.wepkg.model.i.c();
                            iVarC2.getClass();
                            if (Looper.getMainLooper() == Looper.myLooper()) {
                                n.d().postToWorker(new com.tencent.mm.plugin.wepkg.model.e(iVarC2, 7));
                            } else {
                                iVarC2.g(null, 0, 7);
                            }
                        } else {
                            com.tencent.mm.plugin.wepkg.model.i.c().e(wepkgNotifyEvent.f52338g.f214539b, 2, 7);
                        }
                        return false;
                    case 7:
                        ((z30.k) ((j0) n0.c(j0.class))).getClass();
                        ToolsProcessIPCService.a(null, f.class, null);
                        return false;
                    case 8:
                        int i19 = x20Var.f214544g;
                        List list = x20Var.f214545h;
                        if (!x8.L0(list)) {
                            if (i19 == 0) {
                                com.tencent.mm.plugin.wepkg.version.f.a(list, 4);
                            } else if (i19 == 1) {
                                com.tencent.mm.plugin.wepkg.version.f.a(list, 3);
                            }
                        }
                        return false;
                    default:
                        return false;
                }
            }
        };
    }

    public static boolean a(g gVar, int i16) {
        HashSet hashSet;
        gVar.getClass();
        if (com.tencent.mm.plugin.game.commlib.i.a()) {
            return false;
        }
        m2.j("MicroMsg.Wepkg.WepkgListener", "triggerDownload downloadTriggerType:%d", Integer.valueOf(i16));
        dm4.f fVarS0 = dm4.f.S0();
        if (fVarS0.f215009d && i16 != -1) {
            HashSet hashSet2 = new HashSet();
            Cursor cursorRawQuery = fVarS0.rawQuery(String.format("select distinct %s from %s where %s=?", "pkgId", "WepkgVersion", "downloadTriggerType"), String.valueOf(i16));
            if (cursorRawQuery != null) {
                if (cursorRawQuery.moveToFirst()) {
                    do {
                        String string = cursorRawQuery.getString(0);
                        if (!x8.K0(string)) {
                            hashSet2.add(string);
                        }
                    } while (cursorRawQuery.moveToNext());
                    cursorRawQuery.close();
                } else {
                    cursorRawQuery.close();
                }
            }
            HashSet hashSet3 = new HashSet();
            Cursor cursorRawQuery2 = fVarS0.rawQuery(String.format("select distinct %s from %s where (%s=0 or %s=0) and %s=? and %s<?", "pkgId", "WepkgVersion", "bigPackageReady", "preloadFilesReady", "downloadTriggerType", "packageDownloadCount"), String.valueOf(i16), "1");
            if (cursorRawQuery2 != null) {
                if (cursorRawQuery2.moveToFirst()) {
                    do {
                        String string2 = cursorRawQuery2.getString(0);
                        if (!x8.K0(string2)) {
                            hashSet3.add(string2);
                        }
                    } while (cursorRawQuery2.moveToNext());
                    cursorRawQuery2.close();
                } else {
                    cursorRawQuery2.close();
                }
            }
            HashSet hashSet4 = new HashSet();
            Cursor cursorRawQuery3 = fVarS0.rawQuery(String.format("select distinct %s from %s where %s=0 and %s<?", "pkgId", "WepkgPreloadFiles", "completeDownload", "fileDownloadCount"), "1");
            if (cursorRawQuery3 != null) {
                if (cursorRawQuery3.moveToFirst()) {
                    do {
                        String string3 = cursorRawQuery3.getString(0);
                        if (!x8.K0(string3)) {
                            hashSet4.add(string3);
                        }
                    } while (cursorRawQuery3.moveToNext());
                    cursorRawQuery3.close();
                } else {
                    cursorRawQuery3.close();
                }
            }
            hashSet3.addAll(hashSet4);
            hashSet2.retainAll(hashSet3);
            m2.j("MicroMsg.Wepkg.WepkgVersionStorage", "trigger Predownload size:%d, List:%s", Integer.valueOf(hashSet2.size()), hashSet2.toString());
            hashSet = hashSet2;
        } else {
            hashSet = null;
        }
        if (hashSet == null || hashSet.size() == 0) {
            return false;
        }
        n.d().postToWorker(new e(gVar, new ArrayList(hashSet)));
        return true;
    }
}
