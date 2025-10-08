package b15;

import androidx.lifecycle.j0;
import androidx.lifecycle.k0;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.FindMoreFriendsUI;
import com.tencent.mm.ui.FinderIconViewTipPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.findmore.preference.ting.TingIconViewTipWithPlayStatePreference;
import gf5.kb0;
import java.util.ArrayList;
import java.util.Objects;
import pa0.a4;
import pa0.k2;
import ph5.c0;
import vj.f9;
import vj.ka;
import vj.o8;
import vj.p8;
import wq4.f96;

/* loaded from: classes9.dex */
public final class q {

    /* renamed from: i */
    public static final ArrayList f11133i = c0.d("find_friends_by_ting", "find_friends_by_ting_play_state");

    /* renamed from: a */
    public final FindMoreFriendsUI f11134a;

    /* renamed from: b */
    public final boolean f11135b;

    /* renamed from: c */
    public final oh5.g f11136c;

    /* renamed from: d */
    public final n f11137d;

    /* renamed from: e */
    public FinderIconViewTipPreference f11138e;

    /* renamed from: f */
    public k0 f11139f;

    /* renamed from: g */
    public kb0 f11140g;

    /* renamed from: h */
    public final oh5.g f11141h;

    public q(FindMoreFriendsUI findMoreFriendsUI, boolean z16) {
        kotlin.jvm.internal.o.g(findMoreFriendsUI, "findMoreFriendsUI");
        this.f11134a = findMoreFriendsUI;
        this.f11135b = z16;
        oh5.g gVarA = oh5.h.a(p.f11132d);
        this.f11136c = gVarA;
        n nVar = new n(this);
        this.f11137d = nVar;
        this.f11141h = oh5.h.a(new m(this));
        if (z16) {
            k2 k2Var = (k2) ((p8) n0.c(p8.class));
            k2Var.getClass();
            k2Var.f326004g.add(nVar);
            this.f11140g = ((k2) ((p8) n0.c(p8.class))).f326001d;
            if (((k2) ((p8) ((oh5.n) gVarA).getValue())).ga()) {
                e(o8.f383261f, ka.f383152g);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0375  */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28, types: [int] */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.tencent.mm.plugin.finder.extension.reddot.a r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 908
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b15.q.a(com.tencent.mm.plugin.finder.extension.reddot.a, boolean):void");
    }

    public final void b() {
        if (this.f11139f != null) {
            a(new com.tencent.mm.plugin.finder.extension.reddot.a(false, null, null, ""), true);
            return;
        }
        FindMoreFriendsUI findMoreFriendsUI = this.f11134a;
        Preference preferenceH = findMoreFriendsUI.f185066w.h((String) ((oh5.n) this.f11141h).getValue());
        FinderIconViewTipPreference finderIconViewTipPreference = preferenceH instanceof FinderIconViewTipPreference ? (FinderIconViewTipPreference) preferenceH : null;
        this.f11138e = finderIconViewTipPreference;
        if (finderIconViewTipPreference == null) {
            m2.e("MicroMsg.TingEntryPreferenceMgr", "observeTingEntranceRedDot tingPreference null", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("observeTingEntranceRedDot preference: ");
        sb6.append(this.f11138e);
        sb6.append(", ");
        FinderIconViewTipPreference finderIconViewTipPreference2 = this.f11138e;
        sb6.append(finderIconViewTipPreference2 != null ? Integer.valueOf(finderIconViewTipPreference2.hashCode()) : null);
        m2.j("MicroMsg.TingEntryPreferenceMgr", sb6.toString(), null);
        o oVar = new o(this);
        this.f11139f = oVar;
        a4 a4Var = (a4) ((f9) n0.c(f9.class));
        a4Var.getClass();
        j0 j0Var = a4Var.f325915e;
        j0Var.observe(findMoreFriendsUI, oVar);
        com.tencent.mm.plugin.finder.extension.reddot.a aVar = (com.tencent.mm.plugin.finder.extension.reddot.a) j0Var.getValue();
        if (aVar != null) {
            oVar.onChanged(aVar);
        }
    }

    public final void c(String str, boolean z16) {
        for (String str2 : f11133i) {
            boolean zB = kotlin.jvm.internal.o.b(str, str2);
            FindMoreFriendsUI findMoreFriendsUI = this.f11134a;
            if (zB) {
                findMoreFriendsUI.f185066w.m(str2, true ^ z16);
            } else {
                findMoreFriendsUI.f185066w.m(str2, true);
            }
        }
    }

    public final void d(boolean z16, ka kaVar) {
        if (this.f11135b) {
            Preference preferenceH = this.f11134a.f185066w.h((String) ((oh5.n) this.f11141h).getValue());
            this.f11138e = preferenceH instanceof FinderIconViewTipPreference ? (FinderIconViewTipPreference) preferenceH : null;
            m2.j("MicroMsg.TingEntryPreferenceMgr", "showTingPlayStateView show: " + z16 + ", curObservePreference: " + this.f11138e, null);
            FinderIconViewTipPreference finderIconViewTipPreference = this.f11138e;
            boolean z17 = finderIconViewTipPreference instanceof TingIconViewTipWithPlayStatePreference;
            if (z17) {
                TingIconViewTipWithPlayStatePreference tingIconViewTipWithPlayStatePreference = z17 ? (TingIconViewTipWithPlayStatePreference) finderIconViewTipPreference : null;
                if (tingIconViewTipWithPlayStatePreference != null) {
                    kb0 kb0Var = z16 ? this.f11140g : null;
                    if (kaVar == null) {
                        kaVar = ka.f383151f;
                    }
                    tingIconViewTipWithPlayStatePreference.f1(kb0Var, z16, kaVar);
                }
            }
        }
    }

    public final void e(o8 o8Var, ka kaVar) {
        Objects.toString(o8Var);
        Objects.toString(kaVar);
        if (o8Var == o8.f383259d) {
            d(false, kaVar);
            b();
            return;
        }
        if (o8Var == o8.f383260e || o8Var == o8.f383261f) {
            m2.j("MicroMsg.TingEntryPreferenceMgr", "hideAllTingEntryRedDot", null);
            FinderIconViewTipPreference finderIconViewTipPreference = this.f11138e;
            if (finderIconViewTipPreference != null) {
                finderIconViewTipPreference.k(false, new f96());
            }
            FinderIconViewTipPreference finderIconViewTipPreference2 = this.f11138e;
            if (finderIconViewTipPreference2 != null) {
                finderIconViewTipPreference2.i(false);
            }
            ((a4) ((f9) n0.c(f9.class))).ma("Listen.Entrance", false);
            ((a4) ((f9) n0.c(f9.class))).ma("Listen.MentionEntrance", false);
            d(true, kaVar);
        }
    }
}
