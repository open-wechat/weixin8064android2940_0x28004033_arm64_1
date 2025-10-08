package b15;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.lifecycle.k0;
import bv4.n0;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.extension.reddot.k9;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.FindMoreFriendsUI;
import com.tencent.mm.ui.FinderIconViewTipPreference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.report.z;
import dz0.a8;
import dz0.w6;
import dz0.x7;
import l44.a0;
import pp2.f5;
import pp2.i9;
import pp2.w8;
import pp2.z8;
import s00.x0;
import v00.w;
import wq4.kr2;
import wq4.li1;
import wq4.nk2;

/* loaded from: classes9.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final Context f11111a;

    /* renamed from: b, reason: collision with root package name */
    public final FindMoreFriendsUI f11112b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11113c;

    /* renamed from: d, reason: collision with root package name */
    public k0 f11114d;

    /* renamed from: e, reason: collision with root package name */
    public k0 f11115e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f11116f;

    /* renamed from: g, reason: collision with root package name */
    public k0 f11117g;

    /* renamed from: h, reason: collision with root package name */
    public final b f11118h;

    /* renamed from: i, reason: collision with root package name */
    public FinderIconViewTipPreference f11119i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f11120j;

    public h(Context context, FindMoreFriendsUI findMoreFriendsUI) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(findMoreFriendsUI, "findMoreFriendsUI");
        this.f11111a = context;
        this.f11112b = findMoreFriendsUI;
        this.f11116f = true;
        this.f11118h = new b(this);
        this.f11120j = this.f11113c;
    }

    public final void a() {
        FindMoreFriendsUI findMoreFriendsUI = this.f11112b;
        h0 h0Var = findMoreFriendsUI.f185066w;
        if (h0Var != null) {
            h0Var.m("find_friends_by_finder_live_above_look", true);
        }
        h0 h0Var2 = findMoreFriendsUI.f185066w;
        if (h0Var2 != null) {
            h0Var2.m("find_friends_by_finder_live", true);
        }
    }

    public final String b() {
        return this.f11113c ? "find_friends_by_finder_live_above_look" : "find_friends_by_finder_live";
    }

    public final void c(com.tencent.mm.plugin.finder.extension.reddot.a aVar) {
        ra raVar;
        ra raVar2;
        li1 li1Var;
        kr2 kr2Var;
        boolean z16 = false;
        int i16 = (aVar == null || (kr2Var = aVar.f99558b) == null) ? 0 : kr2Var.f403372d;
        boolean zH = ((w6) ((f5) n0.c(f5.class))).ke().H();
        boolean z17 = this.f11112b.F;
        String str = null;
        m2.j("FinderLiveEntryPreferenceMgr", "handleDataPreload: showType=" + i16 + " result=" + aVar, null);
        if (i16 != 6) {
            rh2.g gVar = (rh2.g) ((fc5.f) n0.c(fc5.f.class));
            gVar.getClass();
            ra raVarI0 = ((w6) ((f5) n0.c(f5.class))).ke().I0("FinderLiveEntrance");
            nk2 nk2Var = raVarI0 != null ? raVarI0.N : null;
            if (!kotlin.jvm.internal.o.b(gVar.f345973i, raVarI0 != null ? raVarI0.field_tipsId : null)) {
                StringBuilder sb6 = new StringBuilder("checkRedDotChangeClearNewEntranceCache: clear preload cache, lastCacheTipsId=");
                sb6.append(gVar.f345973i);
                sb6.append(", currRedDotId=");
                sb6.append(raVarI0 != null ? raVarI0.field_tipsId : null);
                m2.j("NearbyRefreshServiceImp", sb6.toString(), null);
                bh2.k kVar = bh2.k.f15920a;
                kVar.b("checkRedDotChangeClearNewEntranceCache");
                if (nk2Var != null && (li1Var = (li1) nk2Var.getCustom(30)) != null) {
                    kVar.g("redDotChange", li1Var);
                }
            }
            gVar.f345973i = raVarI0 != null ? raVarI0.field_tipsId : null;
            i(zH);
            boolean zFa = ((rh2.g) ((fc5.f) n0.c(fc5.f.class))).fa();
            rh2.g gVar2 = (rh2.g) ((fc5.f) n0.c(fc5.f.class));
            boolean z18 = !TextUtils.isEmpty(gVar2.f345972h) && kotlin.jvm.internal.o.b(gVar2.f345972h, (aVar == null || (raVar2 = aVar.f99559c) == null) ? null : raVar2.field_tipsId);
            m2.j("FinderLiveEntryPreferenceMgr", "isPreloadImmediately enablePreloadImmediately=" + zFa + " alreadyTriggerPreload=" + z18, null);
            if (zFa && !z18) {
                z16 = true;
            }
            m2.j("FinderLiveEntryPreferenceMgr", "handleDataPreload isEnableShowFinderLiveEntranceRedDot=" + zH + " isInFinderEntrance=" + z17 + " isPreloadImmediately=" + z16, null);
            if (zH) {
                if (z17 || z16) {
                    boolean zDa = ((rh2.g) ((fc5.f) n0.c(fc5.f.class))).da("redDotChange");
                    if (z16 && zDa) {
                        fc5.f fVar = (fc5.f) n0.c(fc5.f.class);
                        if (aVar != null && (raVar = aVar.f99559c) != null) {
                            str = raVar.field_tipsId;
                        }
                        if (str == null) {
                            str = "";
                        }
                        ((rh2.g) fVar).f345972h = str;
                    }
                }
            }
        }
    }

    public final boolean d() {
        if (((a0) n0.c(a0.class)).isTeenMode()) {
            a();
            m2.j("FinderLiveEntryPreferenceMgr", "updateFinderLiveEntry return for isTeenMode.", null);
            return false;
        }
        if (!(!this.f11112b.t0(9007199254740992L))) {
            a();
            m2.s("FinderLiveEntryPreferenceMgr", "updateFinderLiveEntry return for enableFinderLiveEntry", null);
            return false;
        }
        if (((g12.h) ((op2.e) n0.c(op2.e.class))).da()) {
            return true;
        }
        a();
        m2.s("FinderLiveEntryPreferenceMgr", "updateFinderLiveEntry return for isEnableFindLive", null);
        return false;
    }

    public final void e() {
        m2.j("FinderLiveEntryPreferenceMgr", "onCreate", null);
        this.f11118h.alive();
        f();
        m2.j("FinderLiveEntryPreferenceMgr", "global observeRedDotRcv", null);
        e eVar = new e(this);
        this.f11117g = eVar;
        ((x7) ((w8) n0.c(w8.class))).fa(this.f11112b, eVar);
    }

    public final void f() {
        m2.j("FinderLiveEntryPreferenceMgr", "global removeObserveRedDotRcv", null);
        k0 k0Var = this.f11117g;
        if (k0Var != null) {
            ((x7) ((w8) n0.c(w8.class))).getClass();
            k9.I.removeObserver(k0Var);
        }
        this.f11117g = null;
    }

    public final void g(int i16) {
        z8 z8VarKe = ((w6) ((f5) n0.c(f5.class))).ke();
        kr2 kr2VarG0 = z8VarKe.G0("LiveMentionEntrance");
        ra raVarI0 = z8VarKe.I0("LiveMentionEntrance");
        if (kr2VarG0 == null || raVarI0 == null) {
            return;
        }
        ((a8) ((i9) n0.c(i9.class))).sa("1", raVarI0, kr2VarG0, i16, "", 0, 0, 0);
    }

    public final void h() {
        boolean z16 = this.f11113c;
        FindMoreFriendsUI findMoreFriendsUI = this.f11112b;
        if (z16) {
            h0 h0Var = findMoreFriendsUI.f185066w;
            if (h0Var != null) {
                h0Var.m("find_friends_by_finder_live_above_look", false);
            }
            h0 h0Var2 = findMoreFriendsUI.f185066w;
            if (h0Var2 != null) {
                h0Var2.m("find_friends_by_finder_live", true);
                return;
            }
            return;
        }
        h0 h0Var3 = findMoreFriendsUI.f185066w;
        if (h0Var3 != null) {
            h0Var3.m("find_friends_by_finder_live_above_look", true);
        }
        h0 h0Var4 = findMoreFriendsUI.f185066w;
        if (h0Var4 != null) {
            h0Var4.m("find_friends_by_finder_live", false);
        }
    }

    public final void i(boolean z16) {
        StringBuilder sb6 = new StringBuilder("#startPreloadTargetPage-new enableShowLiveEntranceRedDot=");
        sb6.append(z16);
        sb6.append(" isInFindEntrance=");
        FindMoreFriendsUI findMoreFriendsUI = this.f11112b;
        sb6.append(findMoreFriendsUI.F);
        m2.j("FinderLiveEntryPreferenceMgr", sb6.toString(), null);
        if (z16 && findMoreFriendsUI.F) {
            if (!((v4) ((x0) n0.c(x0.class))).je()) {
                Intent intent = new Intent();
                intent.putExtra("key_context_id", z.a());
                ((w) ((bc.p) n0.c(bc.p.class))).getClass();
                mh2.d dVar = mh2.d.f304978a;
                if (g12.g.f235098a.b()) {
                    dVar.j(intent);
                    return;
                } else {
                    m2.s("NearbyPreloadManager", "startPreloadInFinderLiveEntry return for not isEnableFindLive.", null);
                    return;
                }
            }
            m2.j("FinderLiveEntryPreferenceMgr", "#startPreloadTargetPage-new go in", null);
            ra raVarI0 = ((w6) ((f5) n0.c(f5.class))).ke().I0("FinderLiveEntrance");
            if (raVarI0 != null) {
                StringBuilder sb7 = new StringBuilder("#startPreloadTargetPage-new pre_load=");
                nk2 nk2Var = raVarI0.N;
                sb7.append(nk2Var.getInteger(17));
                sb7.append(" object_id=");
                sb7.append(nk2Var.getLong(3));
                sb7.append(", ");
                m2.j("FinderLiveEntryPreferenceMgr", sb7.toString(), null);
                int integer = nk2Var.getInteger(13);
                long j16 = nk2Var.getLong(3);
                if (integer == 1) {
                    ((vf2.k) ((dc5.g) n0.c(dc5.g.class))).getClass();
                    cg2.e.f23654a.c(null, j16, "", true, 325, null);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(com.tencent.mm.plugin.finder.extension.reddot.a r16, com.tencent.mm.ui.FinderIconViewTipPreference r17) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b15.h.j(com.tencent.mm.plugin.finder.extension.reddot.a, com.tencent.mm.ui.FinderIconViewTipPreference):void");
    }
}
