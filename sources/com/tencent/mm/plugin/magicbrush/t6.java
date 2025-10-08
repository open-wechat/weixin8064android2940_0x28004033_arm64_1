package com.tencent.mm.plugin.magicbrush;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.autogen.events.BeforeAggressiveCleanCacheEvent;
import com.tencent.mm.autogen.events.ConfigUpdatedEvent;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.magicbrush.IMBAppBrandExportFeature$ServerEvent;
import com.tencent.mm.plugin.magicbrush.api.WxaMagicPkgInfo;
import com.tencent.mm.plugin.magicbrush.pkg.MagicPkgCheckerListener;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.vfs.q7;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

@cv4.b
/* loaded from: classes8.dex */
public final class t6 extends bv4.w implements j4 {

    /* renamed from: d */
    public final oh5.g f139393d = oh5.h.a(s6.f139384d);

    /* renamed from: e */
    public final MagicPkgFeatureService$entryConfigChangeListener$1 f139394e;

    /* renamed from: f */
    public final r6 f139395f;

    /* renamed from: g */
    public final HashMap f139396g;

    /* renamed from: h */
    public final ConcurrentHashMap f139397h;

    /* renamed from: i */
    public final MagicPkgFeatureService$preCleanFileEvent$1 f139398i;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.magicbrush.MagicPkgFeatureService$entryConfigChangeListener$1] */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.tencent.mm.plugin.magicbrush.MagicPkgFeatureService$preCleanFileEvent$1] */
    public t6() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f139394e = new IListener<ConfigUpdatedEvent>(b0Var) { // from class: com.tencent.mm.plugin.magicbrush.MagicPkgFeatureService$entryConfigChangeListener$1
            {
                this.__eventId = 320120113;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ConfigUpdatedEvent event = (ConfigUpdatedEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                if (!kotlin.jvm.internal.o.b(event.f51420g.f213570a, "clicfg_magic_high_level_pkg")) {
                    return false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MagicPkgFeatureService", "ConfigUpdatedEvent", null);
                this.f139143d.ya().d();
                return false;
            }
        };
        this.f139395f = new r6(this);
        this.f139396g = new HashMap();
        this.f139397h = new ConcurrentHashMap();
        this.f139398i = new IListener<BeforeAggressiveCleanCacheEvent>(b0Var) { // from class: com.tencent.mm.plugin.magicbrush.MagicPkgFeatureService$preCleanFileEvent$1
            {
                this.__eventId = 1489935310;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                String str;
                BeforeAggressiveCleanCacheEvent event = (BeforeAggressiveCleanCacheEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dl.q0 q0Var = event.f51346g;
                boolean z16 = (q0Var.f213888a & 1) != 0;
                com.tencent.mm.sdk.platformtools.m2.j("MagicPkgFeatureService", "hy: received clean event, flag is " + q0Var.f213888a + ", is system " + z16, null);
                if (z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MagicPkgFeatureService", "hy: try clean up pkg managements.", null);
                    r3 r3Var = (r3) bv4.n0.c(r3.class);
                    IMBAppBrandExportFeature$ServerEvent.CleanUpPkgImplsEvent cleanUpPkgImplsEvent = new IMBAppBrandExportFeature$ServerEvent.CleanUpPkgImplsEvent();
                    ((r4) r3Var).getClass();
                    if (p4.f139359c && (str = p4.f139364h) != null) {
                        com.tencent.mm.ipcinvoker.extension.l.a(str, cleanUpPkgImplsEvent, q4.class, null);
                    }
                    ((g6) ((f4) bv4.n0.c(f4.class))).getClass();
                    Iterator it = ((ArrayList) j23.k0.f276229d).iterator();
                    while (it.hasNext()) {
                        j23.p pVarA = z33.b.f441380a.a((String) it.next(), null);
                        if (pVarA != null) {
                            ((z33.e) pVarA).a();
                        }
                    }
                }
                return false;
            }
        };
    }

    public synchronized j23.t Ba(String instanceName, Parcelable parcelable) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        WeakReference weakReference = (WeakReference) this.f139396g.get(instanceName);
        j23.t tVar = weakReference != null ? (j23.t) weakReference.get() : null;
        if (tVar != null) {
            return tVar;
        }
        String strO0 = wk5.n0.o0(instanceName, "-", instanceName);
        v6 v6Var = (v6) this.f139397h.get(strO0);
        if (v6Var != null) {
            j23.t tVarB = v6Var instanceof w6 ? ((t91.e0) ((w6) v6Var)).b(instanceName, parcelable) : v6Var.a(instanceName);
            this.f139396g.put(instanceName, new WeakReference(tVarB));
            if (tVarB != null) {
                return tVarB;
            }
        }
        throw new RuntimeException("Not providing new instance impl for bizname ".concat(strO0));
    }

    public void Ca(String pkgId, String url, String signature, String op5) {
        kotlin.jvm.internal.o.g(pkgId, "pkgId");
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(signature, "signature");
        kotlin.jvm.internal.o.g(op5, "op");
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            u33.j.f().k(pkgId, url, signature, op5);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("pkgId", pkgId);
        bundle.putString("url", url);
        bundle.putString("signature", signature);
        bundle.putString("op", op5);
        com.tencent.mm.ipcinvoker.d0.f(z9.f182649a, bundle, q6.class);
    }

    public void Fa(String pkgId) {
        kotlin.jvm.internal.o.g(pkgId, "pkgId");
        String lowerCase = pkgId.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        ya().getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MagicPkgCheckerListener", "registerMagicPkg pkgId:%s", lowerCase);
        com.tencent.mm.sdk.platformtools.r4 r4VarG = com.tencent.mm.sdk.platformtools.r4.G();
        if (r4VarG == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MagicPkgCheckerListener", "getMultiDefault failed, sp is null.", null);
            return;
        }
        Set stringSet = r4VarG.getStringSet("MagicPkgPreLoadPkgId", new HashSet());
        if (!stringSet.contains(lowerCase)) {
            stringSet.add(lowerCase);
            r4VarG.putStringSet("MagicPkgPreLoadPkgId", stringSet);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) MagicPkgCheckerListener.f139368e;
        if (copyOnWriteArraySet.contains(lowerCase)) {
            return;
        }
        copyOnWriteArraySet.add(lowerCase);
    }

    public void Ia(String bizName, v6 impl) {
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(impl, "impl");
        this.f139397h.put(bizName, impl);
    }

    public void Ka(String pkgId) {
        kotlin.jvm.internal.o.g(pkgId, "pkgId");
        String lowerCase = pkgId.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        ya().getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MagicPkgCheckerListener", "unregisterMagicPkg pkgId:%s", lowerCase);
        com.tencent.mm.sdk.platformtools.r4 r4VarG = com.tencent.mm.sdk.platformtools.r4.G();
        if (r4VarG == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MagicPkgCheckerListener", "getMultiDefault failed, sp is null.", null);
            return;
        }
        Set stringSet = r4VarG.getStringSet("MagicPkgPreLoadPkgId", new HashSet());
        if (stringSet.contains(lowerCase)) {
            stringSet.remove(lowerCase);
            r4VarG.putStringSet("MagicPkgPreLoadPkgId", stringSet);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) MagicPkgCheckerListener.f139368e;
        if (copyOnWriteArraySet.contains(lowerCase)) {
            copyOnWriteArraySet.remove(lowerCase);
        }
    }

    public boolean aa(String pkgId, String baseId, boolean z16, j23.g0 g0Var) {
        kotlin.jvm.internal.o.g(pkgId, "pkgId");
        kotlin.jvm.internal.o.g(baseId, "baseId");
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            return u33.j.f().d(pkgId, baseId, z16, g0Var);
        }
        Bundle bundle = new Bundle();
        bundle.putString("pkgId", pkgId);
        bundle.putString("baseId", baseId);
        bundle.putBoolean("isAutoCheck", z16);
        return ((IPCBoolean) com.tencent.mm.ipcinvoker.d0.f(z9.f182649a, bundle, n6.class)).f64400d;
    }

    public void da() {
        u33.d dVar = u33.d.f369562a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MagicPkgCleaner", "doCleanAll start", null);
        List<WxaMagicPkgInfo> listI = u33.j.f().i();
        if (listI != null && (!listI.isEmpty())) {
            for (WxaMagicPkgInfo wxaMagicPkgInfo : listI) {
                if (x8.K0(wxaMagicPkgInfo.f139145d)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MagicPkgCleaner", "pkgId %s is busy now", wxaMagicPkgInfo.f139145d);
                } else {
                    u33.j.f().l(wxaMagicPkgInfo);
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MagicPkgCleaner", "doCleanAll end", null);
    }

    public void fa(String pkgId) {
        kotlin.jvm.internal.o.g(pkgId, "pkgId");
        u33.d.f369562a.b();
    }

    public String ga() {
        String str = com.tencent.mm.vfs.w6.i(q7.b("magicDebugPath"), true) + "/";
        kotlin.jvm.internal.o.f(str, "getMagicDebugPkgRoot(...)");
        return str;
    }

    public WxaMagicPkgInfo ma(String pkgId) {
        kotlin.jvm.internal.o.g(pkgId, "pkgId");
        String lowerCase = pkgId.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        WxaMagicPkgInfo wxaMagicPkgInfoG = com.tencent.mm.sdk.platformtools.a3.q() ? u33.j.f().g(lowerCase) : u33.j.f().h(lowerCase);
        if (wxaMagicPkgInfoG != null) {
            synchronized (u33.d.f369562a) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                j23.p pVarAa = ((g6) ((f4) bv4.n0.c(f4.class))).aa("MagicPkgSyncSTORAGE", null);
                if (pVarAa != null) {
                    l23.z zVarG = ((z33.e) pVarAa).g("MagicPkgClean".concat(lowerCase), String.valueOf(jCurrentTimeMillis), "String");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MagicPkgCleaner", "registBiz:%s,currentTime:%d,errNo:%d,errMsg:%s", lowerCase, Long.valueOf(jCurrentTimeMillis), Integer.valueOf(zVarG.f295377a), zVarG.f295378b);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MagicPkgCleaner", "registBiz:%s,fail mmkv is nil", lowerCase);
                }
            }
        } else if (kotlin.jvm.internal.o.b(lowerCase, "magicemo")) {
            return com.tencent.mm.sdk.platformtools.a3.q() ? u33.j.f().g(lowerCase) : (WxaMagicPkgInfo) com.tencent.mm.ipcinvoker.d0.f(z9.f182649a, new IPCString(lowerCase), p6.class);
        }
        return wxaMagicPkgInfoG;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            com.tencent.mm.sdk.platformtools.m2.j("MagicPkgFeatureService", "onAccountInitialized call alive", null);
            ya().alive();
            alive();
            AppUIForegroundOwner.INSTANCE.addLifecycleCallback(this.f139395f);
            alive();
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            com.tencent.mm.sdk.platformtools.m2.j("MagicPkgFeatureService", "onAccountReleased call dead", null);
            ya().dead();
            dead();
            AppUIForegroundOwner.INSTANCE.removeLifecycleCallback(this.f139395f);
            dead();
        }
    }

    public String sa() {
        u33.j.f().getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MagicPkgLogic", "getMagicPkgVersion:%s", u33.j.f369578b);
        String str = u33.j.f369578b;
        kotlin.jvm.internal.o.f(str, "getMagicPkgVersion(...)");
        return str;
    }

    public final MagicPkgCheckerListener ya() {
        return (MagicPkgCheckerListener) ((oh5.n) this.f139393d).getValue();
    }
}
