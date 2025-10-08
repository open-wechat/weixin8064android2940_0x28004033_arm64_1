package com.tencent.mm.plugin.magicbrush.pkg;

import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.ActivateEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.w6;
import iw1.c0;
import iw1.e0;
import j23.k0;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONArray;
import org.json.JSONException;
import rd5.t0;
import rg0.j1;
import u33.b;
import u33.c;
import u33.e;
import u33.j;
import u33.l;

/* loaded from: classes8.dex */
public class MagicPkgCheckerListener extends IListener<ActivateEvent> {

    /* renamed from: d, reason: collision with root package name */
    public static long f139367d;

    /* renamed from: e, reason: collision with root package name */
    public static final Set f139368e = new CopyOnWriteArraySet();

    public MagicPkgCheckerListener() throws IOException {
        Set set;
        super(b0.f50648d);
        m2.j("MicroMsg.MagicPkgCheckerListener", "[MagicPkgCheckerListener]", null);
        Set set2 = k0.f276226a;
        Iterator it = k0.f276230e.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            set = f139368e;
            if (!zHasNext) {
                break;
            }
            String str = (String) it.next();
            if (!((CopyOnWriteArraySet) set).contains(str.toLowerCase())) {
                ((CopyOnWriteArraySet) set).add(str.toLowerCase());
                m2.j("MicroMsg.MagicPkgCheckerListener", "preload add pkgId:%s", str);
            }
        }
        r4 r4VarG = r4.G();
        if (r4VarG == null) {
            m2.s("MicroMsg.MagicPkgCheckerListener", "getMultiDefault failed, sp is null.", null);
            this.__eventId = -1435144905;
            return;
        }
        Set<String> stringSet = r4VarG.getStringSet("MagicPkgPreLoadPkgId", new HashSet());
        if (stringSet != null && !stringSet.isEmpty()) {
            for (String str2 : stringSet) {
                if (!((CopyOnWriteArraySet) set).contains(str2)) {
                    ((CopyOnWriteArraySet) set).add(str2);
                }
                m2.j("MicroMsg.MagicPkgCheckerListener", "register add pkgId:%s", str2);
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) e.a().b();
        if (!copyOnWriteArraySet.isEmpty()) {
            Iterator it5 = copyOnWriteArraySet.iterator();
            while (it5.hasNext()) {
                String str3 = (String) it5.next();
                if (!((CopyOnWriteArraySet) set).contains(str3)) {
                    ((CopyOnWriteArraySet) set).add(str3.toLowerCase());
                }
                m2.j("MicroMsg.MagicPkgCheckerListener", "config add pkgId:%s", str3);
            }
        }
        e.a().getClass();
        e.f369564b = false;
        Iterator it6 = ((CopyOnWriteArraySet) set).iterator();
        while (it6.hasNext()) {
            m2.j("MicroMsg.MagicPkgCheckerListener", "preload pkgId:%s", (String) it6.next());
        }
        String strD = l.d();
        if (strD != null) {
            boolean zV = w6.v(strD);
            m2.j("MicroMsg.MagicPkgCheckerListener", "mkdir %s ret:%b", strD, Boolean.valueOf(zV));
            if (zV) {
                w6.u(strD);
            }
        }
        this.__eventId = -1435144905;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        if (!((ActivateEvent) iEvent).f51310g.f212526a) {
            if (j1.a()) {
                e.a().getClass();
                if (e.f369564b) {
                    CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) e.a().b();
                    if (!copyOnWriteArraySet.isEmpty()) {
                        Iterator it = copyOnWriteArraySet.iterator();
                        while (it.hasNext()) {
                            String str = (String) it.next();
                            CopyOnWriteArraySet copyOnWriteArraySet2 = (CopyOnWriteArraySet) f139368e;
                            if (!copyOnWriteArraySet2.contains(str)) {
                                copyOnWriteArraySet2.add(str.toLowerCase());
                            }
                            m2.j("MicroMsg.MagicPkgCheckerListener", "config add pkgId:%s", str);
                        }
                    }
                    e.a().getClass();
                    e.f369564b = false;
                }
                if (f139367d == 0) {
                    f139367d = ((Long) j1.u().d().m(y2.USERINFO_MAGIC_PKG_CLEAN_LAST_TIME_LONG, 0L)).longValue();
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                ((t0) t0.f344539d).g(new b(this));
                long j16 = jCurrentTimeMillis - f139367d;
                if (j16 >= 1209600000) {
                    m2.j("MicroMsg.MagicPkgCheckerListener", "It's time to clean magic pkg.", null);
                    f139367d = jCurrentTimeMillis;
                    j1.u().d().x(y2.USERINFO_MAGIC_PKG_CLEAN_LAST_TIME_LONG, Long.valueOf(jCurrentTimeMillis));
                    ((t0) t0.f344539d).g(new c(this));
                } else {
                    m2.j("MicroMsg.MagicPkgCheckerListener", "It's not time to clean magic pkg. please wait %d hour", Long.valueOf((1209600000 - j16) / 3600000));
                }
            } else {
                m2.s("MicroMsg.MagicPkgCheckerListener", "callback fail. account not ready.", null);
            }
        }
        return false;
    }

    public void d() {
        String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(c0.clicfg_magic_high_level_pkg, "[]", true);
        m2.j("MicroMsg.MagicPkgCheckerListener", "high level pkg:%s", strFa);
        try {
            JSONArray jSONArray = new JSONArray(strFa);
            m2.j("MicroMsg.MagicPkgCheckerListener", "high level pkg array length:%d", Integer.valueOf(jSONArray.length()));
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                m2.j("MicroMsg.MagicPkgCheckerListener", "high level pkg i:%d", Integer.valueOf(i16));
                String lowerCase = jSONArray.getString(i16).toLowerCase();
                m2.j("MicroMsg.MagicPkgCheckerListener", "high level pkg:%s", lowerCase);
                if (j.f().g(lowerCase) == null && j.f().b(lowerCase)) {
                    j.f().a(lowerCase, "", true, null);
                }
            }
        } catch (ArrayIndexOutOfBoundsException e16) {
            m2.n("MicroMsg.MagicPkgCheckerListener", e16, "unknow why", new Object[0]);
        } catch (JSONException e17) {
            m2.n("MicroMsg.MagicPkgCheckerListener", e17, "high level pkg exception", new Object[0]);
        }
    }
}
