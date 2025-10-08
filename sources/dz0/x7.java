package dz0;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.g20;
import com.tencent.mm.plugin.finder.storage.lb0;
import com.tencent.mm.plugin.finder.storage.oc0;

@cv4.b
/* loaded from: classes9.dex */
public final class x7 extends bv4.w implements pp2.w8 {

    /* renamed from: d, reason: collision with root package name */
    public final String f217510d = "FinderRedDotExportService";

    public void Ba(androidx.lifecycle.k0 observer) {
        kotlin.jvm.internal.o.g(observer, "observer");
        if (((wb3.v) ((f60.v) bv4.n0.c(f60.v.class))).sa()) {
            com.tencent.mm.plugin.finder.extension.reddot.k9 k9Var = com.tencent.mm.plugin.finder.extension.reddot.k9.f99846a;
            com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var = (com.tencent.mm.plugin.finder.extension.reddot.j9) com.tencent.mm.plugin.finder.extension.reddot.k9.f99883s0.getValue();
            if (j9Var != null) {
                observer.onChanged(j9Var);
            }
        }
    }

    public void Ca(androidx.lifecycle.k0 observer) {
        kotlin.jvm.internal.o.g(observer, "observer");
        if (((wb3.v) ((f60.v) bv4.n0.c(f60.v.class))).sa()) {
            com.tencent.mm.plugin.finder.extension.reddot.k9 k9Var = com.tencent.mm.plugin.finder.extension.reddot.k9.f99846a;
            com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var = (com.tencent.mm.plugin.finder.extension.reddot.j9) com.tencent.mm.plugin.finder.extension.reddot.k9.f99887u0.getValue();
            if (j9Var != null) {
                observer.onChanged(j9Var);
            }
        }
    }

    public void Fa(androidx.lifecycle.y owner, androidx.lifecycle.k0 observer) {
        kotlin.jvm.internal.o.g(owner, "owner");
        kotlin.jvm.internal.o.g(observer, "observer");
        if (((wb3.v) ((f60.v) bv4.n0.c(f60.v.class))).sa()) {
            com.tencent.mm.plugin.finder.extension.reddot.k9 k9Var = com.tencent.mm.plugin.finder.extension.reddot.k9.f99846a;
            com.tencent.mm.plugin.finder.extension.reddot.k9.f99879q0.observe(owner, observer);
            com.tencent.mm.plugin.finder.extension.reddot.k9.f99881r0.observe(owner, observer);
            com.tencent.mm.plugin.finder.extension.reddot.k9.f99883s0.observe(owner, observer);
            com.tencent.mm.plugin.finder.extension.reddot.k9.f99885t0.observe(owner, observer);
            com.tencent.mm.plugin.finder.extension.reddot.k9.f99887u0.observe(owner, observer);
            com.tencent.mm.plugin.finder.extension.reddot.k9.f99889v0.observe(owner, observer);
            com.tencent.mm.plugin.finder.extension.reddot.k9.f99877p0.observe(owner, observer);
            com.tencent.mm.plugin.finder.extension.reddot.k9.Z.observe(owner, observer);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.lifecycle.j0 aa(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "redDotPath"
            kotlin.jvm.internal.o.g(r5, r0)
            int r0 = r5.hashCode()
            r1 = 0
            switch(r0) {
                case -1746544006: goto La4;
                case -807512522: goto L96;
                case -272525474: goto L88;
                case 150802492: goto L7a;
                case 202744104: goto L6c;
                case 821223662: goto L5e;
                case 1036264708: goto L50;
                case 1434833444: goto L40;
                case 1799485066: goto L30;
                case 1923683716: goto L20;
                case 1940225432: goto L10;
                default: goto Le;
            }
        Le:
            goto Lb2
        L10:
            java.lang.String r0 = "Search.ZhuGe.PersonalCenter.PrivateMsg.LikeTab"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L1a
            goto Lb2
        L1a:
            com.tencent.mm.plugin.finder.extension.reddot.k9 r5 = com.tencent.mm.plugin.finder.extension.reddot.k9.f99846a
            androidx.lifecycle.j0 r5 = com.tencent.mm.plugin.finder.extension.reddot.k9.B0
            goto Lb3
        L20:
            java.lang.String r0 = "Search.ZhuGe.PersonalCenter.PublicMsg.ValueTab"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L2a
            goto Lb2
        L2a:
            com.tencent.mm.plugin.finder.extension.reddot.k9 r5 = com.tencent.mm.plugin.finder.extension.reddot.k9.f99846a
            androidx.lifecycle.j0 r5 = com.tencent.mm.plugin.finder.extension.reddot.k9.F0
            goto Lb3
        L30:
            java.lang.String r0 = "Search.ZhuGe.PersonalCenter.PrivateMsg.ValueTab"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L3a
            goto Lb2
        L3a:
            com.tencent.mm.plugin.finder.extension.reddot.k9 r5 = com.tencent.mm.plugin.finder.extension.reddot.k9.f99846a
            androidx.lifecycle.j0 r5 = com.tencent.mm.plugin.finder.extension.reddot.k9.C0
            goto Lb3
        L40:
            java.lang.String r0 = "Search.ZhuGe.PersonalCenter"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L4a
            goto Lb2
        L4a:
            com.tencent.mm.plugin.finder.extension.reddot.k9 r5 = com.tencent.mm.plugin.finder.extension.reddot.k9.f99846a
            androidx.lifecycle.j0 r5 = com.tencent.mm.plugin.finder.extension.reddot.k9.f99897z0
            goto Lb3
        L50:
            java.lang.String r0 = "Search.ZhuGe.PersonalCenter.PublicMsg.FollowTab"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L59
            goto Lb2
        L59:
            com.tencent.mm.plugin.finder.extension.reddot.k9 r5 = com.tencent.mm.plugin.finder.extension.reddot.k9.f99846a
            androidx.lifecycle.j0 r5 = com.tencent.mm.plugin.finder.extension.reddot.k9.G0
            goto Lb3
        L5e:
            java.lang.String r0 = "Search.ZhuGe.PersonalCenter.PublicMsg"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L67
            goto Lb2
        L67:
            com.tencent.mm.plugin.finder.extension.reddot.k9 r5 = com.tencent.mm.plugin.finder.extension.reddot.k9.f99846a
            androidx.lifecycle.j0 r5 = com.tencent.mm.plugin.finder.extension.reddot.k9.D0
            goto Lb3
        L6c:
            java.lang.String r0 = "Search.ZhuGe.PersonalCenter.PrivateMsg"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L75
            goto Lb2
        L75:
            com.tencent.mm.plugin.finder.extension.reddot.k9 r5 = com.tencent.mm.plugin.finder.extension.reddot.k9.f99846a
            androidx.lifecycle.j0 r5 = com.tencent.mm.plugin.finder.extension.reddot.k9.A0
            goto Lb3
        L7a:
            java.lang.String r0 = "Search.Entrance"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L83
            goto Lb2
        L83:
            com.tencent.mm.plugin.finder.extension.reddot.k9 r5 = com.tencent.mm.plugin.finder.extension.reddot.k9.f99846a
            androidx.lifecycle.j0 r5 = com.tencent.mm.plugin.finder.extension.reddot.k9.f99891w0
            goto Lb3
        L88:
            java.lang.String r0 = "Search.ZhuGe.PersonalCenter.PublicMsg.LikeTab"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L91
            goto Lb2
        L91:
            com.tencent.mm.plugin.finder.extension.reddot.k9 r5 = com.tencent.mm.plugin.finder.extension.reddot.k9.f99846a
            androidx.lifecycle.j0 r5 = com.tencent.mm.plugin.finder.extension.reddot.k9.E0
            goto Lb3
        L96:
            java.lang.String r0 = "Search.Mention.Bubble"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L9f
            goto Lb2
        L9f:
            com.tencent.mm.plugin.finder.extension.reddot.k9 r5 = com.tencent.mm.plugin.finder.extension.reddot.k9.f99846a
            androidx.lifecycle.j0 r5 = com.tencent.mm.plugin.finder.extension.reddot.k9.f99895y0
            goto Lb3
        La4:
            java.lang.String r0 = "Search.MentionEntrance"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto Lad
            goto Lb2
        Lad:
            com.tencent.mm.plugin.finder.extension.reddot.k9 r5 = com.tencent.mm.plugin.finder.extension.reddot.k9.f99846a
            androidx.lifecycle.j0 r5 = com.tencent.mm.plugin.finder.extension.reddot.k9.f99893x0
            goto Lb3
        Lb2:
            r5 = r1
        Lb3:
            java.lang.String r0 = "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<com.tencent.mm.plugin.finder.extension.reddot.BaseRedDotResult>"
            kotlin.jvm.internal.o.e(r5, r0)     // Catch: java.lang.ClassCastException -> Lba
            return r5
        Lba:
            r5 = move-exception
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r2 = r4.f217510d
            java.lang.String r3 = "findWebSearchRedDotLiveData"
            com.tencent.mm.sdk.platformtools.m2.n(r2, r5, r3, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: dz0.x7.aa(java.lang.String):androidx.lifecycle.j0");
    }

    public void da(androidx.lifecycle.y owner, androidx.lifecycle.k0 observer, boolean z16) {
        kotlin.jvm.internal.o.g(owner, "owner");
        kotlin.jvm.internal.o.g(observer, "observer");
        if (z16) {
            androidx.lifecycle.j0 j0Var = com.tencent.mm.plugin.finder.extension.reddot.m9.f99932a;
            com.tencent.mm.plugin.finder.extension.reddot.m9.f99932a.removeObserver(observer);
        } else {
            androidx.lifecycle.j0 j0Var2 = com.tencent.mm.plugin.finder.extension.reddot.m9.f99932a;
            com.tencent.mm.plugin.finder.extension.reddot.m9.f99932a.observe(owner, observer);
        }
    }

    public void fa(androidx.lifecycle.y owner, androidx.lifecycle.k0 observer) {
        kotlin.jvm.internal.o.g(owner, "owner");
        kotlin.jvm.internal.o.g(observer, "observer");
        com.tencent.mm.plugin.finder.extension.reddot.k9 k9Var = com.tencent.mm.plugin.finder.extension.reddot.k9.f99846a;
        androidx.lifecycle.j0 j0Var = com.tencent.mm.plugin.finder.extension.reddot.k9.I;
        j0Var.observe(owner, observer);
        com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var = (com.tencent.mm.plugin.finder.extension.reddot.j9) j0Var.getValue();
        if (j9Var != null) {
            observer.onChanged(j9Var);
        }
    }

    public boolean ga() {
        oc0 oc0Var = oc0.f120146a;
        return ((Boolean) g20.f(g20.f119691a, a20.f118939a, "\u662f\u5426\u4fee\u590d20411\u66dd\u5149\u4e0a\u62a5", iw1.c0.clicfg_finder_render_view_fix_20411_report, Boolean.FALSE, false, lb0.f119975d, 8, null)).booleanValue();
    }

    public boolean ma() {
        boolean z16 = !((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg() || ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        boolean z17 = (nt0.w1.k() & 34359738368L) != 0;
        com.tencent.mm.sdk.platformtools.m2.j(this.f217510d, "isEnableShowDiscovery  isEnable:true isNotShowFinder:" + z16 + " isFinderClose:" + z17, null);
        return (z16 || z17) ? false : true;
    }

    public androidx.lifecycle.k0 sa(di5.l onChange) {
        kotlin.jvm.internal.o.g(onChange, "onChange");
        return new w7(onChange);
    }

    public void ya(androidx.lifecycle.k0 observer) {
        kotlin.jvm.internal.o.g(observer, "observer");
        if (((wb3.v) ((f60.v) bv4.n0.c(f60.v.class))).sa()) {
            com.tencent.mm.plugin.finder.extension.reddot.k9 k9Var = com.tencent.mm.plugin.finder.extension.reddot.k9.f99846a;
            com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var = (com.tencent.mm.plugin.finder.extension.reddot.j9) com.tencent.mm.plugin.finder.extension.reddot.k9.f99879q0.getValue();
            if (j9Var != null) {
                observer.onChanged(j9Var);
            }
        }
    }
}
