package ir4;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.sns.storage.r1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import cw3.q0;
import ht4.e0;
import iw1.c0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.o;
import ph5.n0;
import ph5.z;
import rg0.j1;
import wq4.kr2;
import wq4.lk2;

/* loaded from: classes9.dex */
public final class e {

    /* renamed from: a */
    public static final e f272221a = new e();

    /* renamed from: b */
    public static final Set f272222b = z.y0(new String[]{"MainUI", "MvvmAddressUIFragment", "FindMoreFriendsUI", "MoreTabUI"});

    /* renamed from: c */
    public static final Set f272223c = z.y0(new String[]{"AppBrandLauncherUI", "AppBrandLaunchProxyUI"});

    /* renamed from: d */
    public static final List f272224d = new ArrayList();

    /* renamed from: e */
    public static Integer f272225e;

    /* renamed from: f */
    public static Map f272226f;

    /* renamed from: g */
    public static Boolean f272227g;

    /* renamed from: h */
    public static Boolean f272228h;

    public final String a(String redDotKey) {
        o.g(redDotKey, "redDotKey");
        return (String) n0.Y(wk5.n0.a0(redDotKey, new char[]{'@'}, false, 0, 6, null), 2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:101:?, code lost:
    
        return ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().I0("NearbyEntrance");
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0052, code lost:
    
        if (r3.equals("find_live_friends_by_near") == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x005c, code lost:
    
        if (r3.equals("find_friends_by_ting") == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0084, code lost:
    
        if (r3.equals("find_friends_by_finder_live") == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x008e, code lost:
    
        if (r3.equals("find_friends_by_finder_live_above_look") == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x00aa, code lost:
    
        if (r3.equals("find_friends_by_ting_play_state") == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x00e3, code lost:
    
        if (r3.equals("find_friends_by_near_v3") == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:?, code lost:
    
        return ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().I0("FinderLiveEntrance");
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:?, code lost:
    
        return ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().I0("Listen.Entrance");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.plugin.finder.extension.reddot.ra b(java.lang.String r3) {
        /*
            r2 = this;
            java.lang.String r0 = "entryKey"
            kotlin.jvm.internal.o.g(r3, r0)
            int r0 = r3.hashCode()
            java.lang.Class<pp2.f5> r1 = pp2.f5.class
            switch(r0) {
                case -1443803332: goto Ldd;
                case -1208165437: goto Lc0;
                case -1054053633: goto La4;
                case -822443309: goto L88;
                case -497456467: goto L7e;
                case 886691415: goto L60;
                case 886923942: goto L56;
                case 974172121: goto L4c;
                case 1529575902: goto L2e;
                case 1897686880: goto L10;
                default: goto Le;
            }
        Le:
            goto Lf9
        L10:
            java.lang.String r0 = "find_friends_by_search"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L1a
            goto Lf9
        L1a:
            bv4.m r3 = bv4.n0.c(r1)
            pp2.f5 r3 = (pp2.f5) r3
            dz0.w6 r3 = (dz0.w6) r3
            pp2.z8 r3 = r3.ke()
            java.lang.String r0 = "Search.Entrance"
            com.tencent.mm.plugin.finder.extension.reddot.ra r3 = r3.I0(r0)
            goto Lfa
        L2e:
            java.lang.String r0 = "find_friends_by_finder"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L38
            goto Lf9
        L38:
            bv4.m r3 = bv4.n0.c(r1)
            pp2.f5 r3 = (pp2.f5) r3
            dz0.w6 r3 = (dz0.w6) r3
            pp2.z8 r3 = r3.ke()
            java.lang.String r0 = "FinderEntrance"
            com.tencent.mm.plugin.finder.extension.reddot.ra r3 = r3.I0(r0)
            goto Lfa
        L4c:
            java.lang.String r0 = "find_live_friends_by_near"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto Le6
            goto Lf9
        L56:
            java.lang.String r0 = "find_friends_by_ting"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto Lad
            goto Lf9
        L60:
            java.lang.String r0 = "find_friends_by_look"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L6a
            goto Lf9
        L6a:
            bv4.m r3 = bv4.n0.c(r1)
            pp2.f5 r3 = (pp2.f5) r3
            dz0.w6 r3 = (dz0.w6) r3
            pp2.z8 r3 = r3.ke()
            java.lang.String r0 = "NewLife.Entrance"
            com.tencent.mm.plugin.finder.extension.reddot.ra r3 = r3.I0(r0)
            goto Lfa
        L7e:
            java.lang.String r0 = "find_friends_by_finder_live"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L91
            goto Lf9
        L88:
            java.lang.String r0 = "find_friends_by_finder_live_above_look"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L91
            goto Lf9
        L91:
            bv4.m r3 = bv4.n0.c(r1)
            pp2.f5 r3 = (pp2.f5) r3
            dz0.w6 r3 = (dz0.w6) r3
            pp2.z8 r3 = r3.ke()
            java.lang.String r0 = "FinderLiveEntrance"
            com.tencent.mm.plugin.finder.extension.reddot.ra r3 = r3.I0(r0)
            goto Lfa
        La4:
            java.lang.String r0 = "find_friends_by_ting_play_state"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto Lad
            goto Lf9
        Lad:
            bv4.m r3 = bv4.n0.c(r1)
            pp2.f5 r3 = (pp2.f5) r3
            dz0.w6 r3 = (dz0.w6) r3
            pp2.z8 r3 = r3.ke()
            java.lang.String r0 = "Listen.Entrance"
            com.tencent.mm.plugin.finder.extension.reddot.ra r3 = r3.I0(r0)
            goto Lfa
        Lc0:
            java.lang.String r0 = "more_tab_game_recommend"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto Lca
            goto Lf9
        Lca:
            bv4.m r3 = bv4.n0.c(r1)
            pp2.f5 r3 = (pp2.f5) r3
            dz0.w6 r3 = (dz0.w6) r3
            pp2.z8 r3 = r3.ke()
            java.lang.String r0 = "Game.Entrance"
            com.tencent.mm.plugin.finder.extension.reddot.ra r3 = r3.I0(r0)
            goto Lfa
        Ldd:
            java.lang.String r0 = "find_friends_by_near_v3"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto Le6
            goto Lf9
        Le6:
            bv4.m r3 = bv4.n0.c(r1)
            pp2.f5 r3 = (pp2.f5) r3
            dz0.w6 r3 = (dz0.w6) r3
            pp2.z8 r3 = r3.ke()
            java.lang.String r0 = "NearbyEntrance"
            com.tencent.mm.plugin.finder.extension.reddot.ra r3 = r3.I0(r0)
            goto Lfa
        Lf9:
            r3 = 0
        Lfa:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ir4.e.b(java.lang.String):com.tencent.mm.plugin.finder.extension.reddot.ra");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0051, code lost:
    
        if (r3.equals("find_friends_by_ting") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x009e, code lost:
    
        if (r3.equals("find_friends_by_ting_play_state") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:?, code lost:
    
        return ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().I0("Listen.MentionEntrance");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.plugin.finder.extension.reddot.ra c(java.lang.String r3) {
        /*
            r2 = this;
            java.lang.String r0 = "entryKey"
            kotlin.jvm.internal.o.g(r3, r0)
            int r0 = r3.hashCode()
            java.lang.Class<pp2.f5> r1 = pp2.f5.class
            switch(r0) {
                case -1054053633: goto L98;
                case 886691415: goto L54;
                case 886923942: goto L4b;
                case 1529575902: goto L2e;
                case 1897686880: goto L10;
                default: goto Le;
            }
        Le:
            goto Lb4
        L10:
            java.lang.String r0 = "find_friends_by_search"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L1a
            goto Lb4
        L1a:
            bv4.m r3 = bv4.n0.c(r1)
            pp2.f5 r3 = (pp2.f5) r3
            dz0.w6 r3 = (dz0.w6) r3
            pp2.z8 r3 = r3.ke()
            java.lang.String r0 = "Search.MentionEntrance"
            com.tencent.mm.plugin.finder.extension.reddot.ra r3 = r3.I0(r0)
            goto Lb5
        L2e:
            java.lang.String r0 = "find_friends_by_finder"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L38
            goto Lb4
        L38:
            bv4.m r3 = bv4.n0.c(r1)
            pp2.f5 r3 = (pp2.f5) r3
            dz0.w6 r3 = (dz0.w6) r3
            pp2.z8 r3 = r3.ke()
            java.lang.String r0 = "FinderMentionEntrance"
            com.tencent.mm.plugin.finder.extension.reddot.ra r3 = r3.I0(r0)
            goto Lb5
        L4b:
            java.lang.String r0 = "find_friends_by_ting"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto La1
            goto Lb4
        L54:
            java.lang.String r0 = "find_friends_by_look"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L5d
            goto Lb4
        L5d:
            bv4.m r3 = bv4.n0.c(r1)
            pp2.f5 r3 = (pp2.f5) r3
            dz0.w6 r3 = (dz0.w6) r3
            pp2.z8 r3 = r3.ke()
            java.lang.String r0 = "NewLife.MentionEntrance"
            com.tencent.mm.plugin.finder.extension.reddot.ra r3 = r3.I0(r0)
            if (r3 != 0) goto Lb5
            bv4.m r3 = bv4.n0.c(r1)
            pp2.f5 r3 = (pp2.f5) r3
            dz0.w6 r3 = (dz0.w6) r3
            pp2.z8 r3 = r3.ke()
            java.lang.String r0 = "NewLife.OfficialMsgEntrance"
            com.tencent.mm.plugin.finder.extension.reddot.ra r3 = r3.I0(r0)
            if (r3 != 0) goto Lb5
            bv4.m r3 = bv4.n0.c(r1)
            pp2.f5 r3 = (pp2.f5) r3
            dz0.w6 r3 = (dz0.w6) r3
            pp2.z8 r3 = r3.ke()
            java.lang.String r0 = "K1k.MentionEntrance"
            com.tencent.mm.plugin.finder.extension.reddot.ra r3 = r3.I0(r0)
            goto Lb5
        L98:
            java.lang.String r0 = "find_friends_by_ting_play_state"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto La1
            goto Lb4
        La1:
            bv4.m r3 = bv4.n0.c(r1)
            pp2.f5 r3 = (pp2.f5) r3
            dz0.w6 r3 = (dz0.w6) r3
            pp2.z8 r3 = r3.ke()
            java.lang.String r0 = "Listen.MentionEntrance"
            com.tencent.mm.plugin.finder.extension.reddot.ra r3 = r3.I0(r0)
            goto Lb5
        Lb4:
            r3 = 0
        Lb5:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ir4.e.c(java.lang.String):com.tencent.mm.plugin.finder.extension.reddot.ra");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0051, code lost:
    
        if (r3.equals("find_friends_by_ting") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x009e, code lost:
    
        if (r3.equals("find_friends_by_ting_play_state") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:?, code lost:
    
        return ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().G0("Listen.MentionEntrance");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final wq4.kr2 d(java.lang.String r3) {
        /*
            r2 = this;
            java.lang.String r0 = "entryKey"
            kotlin.jvm.internal.o.g(r3, r0)
            int r0 = r3.hashCode()
            java.lang.Class<pp2.f5> r1 = pp2.f5.class
            switch(r0) {
                case -1054053633: goto L98;
                case 886691415: goto L54;
                case 886923942: goto L4b;
                case 1529575902: goto L2e;
                case 1897686880: goto L10;
                default: goto Le;
            }
        Le:
            goto Lb4
        L10:
            java.lang.String r0 = "find_friends_by_search"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L1a
            goto Lb4
        L1a:
            bv4.m r3 = bv4.n0.c(r1)
            pp2.f5 r3 = (pp2.f5) r3
            dz0.w6 r3 = (dz0.w6) r3
            pp2.z8 r3 = r3.ke()
            java.lang.String r0 = "Search.MentionEntrance"
            wq4.kr2 r3 = r3.G0(r0)
            goto Lb5
        L2e:
            java.lang.String r0 = "find_friends_by_finder"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L38
            goto Lb4
        L38:
            bv4.m r3 = bv4.n0.c(r1)
            pp2.f5 r3 = (pp2.f5) r3
            dz0.w6 r3 = (dz0.w6) r3
            pp2.z8 r3 = r3.ke()
            java.lang.String r0 = "FinderMentionEntrance"
            wq4.kr2 r3 = r3.G0(r0)
            goto Lb5
        L4b:
            java.lang.String r0 = "find_friends_by_ting"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto La1
            goto Lb4
        L54:
            java.lang.String r0 = "find_friends_by_look"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L5d
            goto Lb4
        L5d:
            bv4.m r3 = bv4.n0.c(r1)
            pp2.f5 r3 = (pp2.f5) r3
            dz0.w6 r3 = (dz0.w6) r3
            pp2.z8 r3 = r3.ke()
            java.lang.String r0 = "NewLife.MentionEntrance"
            wq4.kr2 r3 = r3.G0(r0)
            if (r3 != 0) goto Lb5
            bv4.m r3 = bv4.n0.c(r1)
            pp2.f5 r3 = (pp2.f5) r3
            dz0.w6 r3 = (dz0.w6) r3
            pp2.z8 r3 = r3.ke()
            java.lang.String r0 = "NewLife.OfficialMsgEntrance"
            wq4.kr2 r3 = r3.G0(r0)
            if (r3 != 0) goto Lb5
            bv4.m r3 = bv4.n0.c(r1)
            pp2.f5 r3 = (pp2.f5) r3
            dz0.w6 r3 = (dz0.w6) r3
            pp2.z8 r3 = r3.ke()
            java.lang.String r0 = "K1k.MentionEntrance"
            wq4.kr2 r3 = r3.G0(r0)
            goto Lb5
        L98:
            java.lang.String r0 = "find_friends_by_ting_play_state"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto La1
            goto Lb4
        La1:
            bv4.m r3 = bv4.n0.c(r1)
            pp2.f5 r3 = (pp2.f5) r3
            dz0.w6 r3 = (dz0.w6) r3
            pp2.z8 r3 = r3.ke()
            java.lang.String r0 = "Listen.MentionEntrance"
            wq4.kr2 r3 = r3.G0(r0)
            goto Lb5
        Lb4:
            r3 = 0
        Lb5:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ir4.e.d(java.lang.String):wq4.kr2");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:101:?, code lost:
    
        return ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().G0("NearbyEntrance");
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0052, code lost:
    
        if (r3.equals("find_live_friends_by_near") == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x005c, code lost:
    
        if (r3.equals("find_friends_by_ting") == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0084, code lost:
    
        if (r3.equals("find_friends_by_finder_live") == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x008e, code lost:
    
        if (r3.equals("find_friends_by_finder_live_above_look") == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x00aa, code lost:
    
        if (r3.equals("find_friends_by_ting_play_state") == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x00e3, code lost:
    
        if (r3.equals("find_friends_by_near_v3") == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:?, code lost:
    
        return ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().G0("FinderLiveEntrance");
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:?, code lost:
    
        return ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().G0("Listen.Entrance");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final wq4.kr2 e(java.lang.String r3) {
        /*
            r2 = this;
            java.lang.String r0 = "entryKey"
            kotlin.jvm.internal.o.g(r3, r0)
            int r0 = r3.hashCode()
            java.lang.Class<pp2.f5> r1 = pp2.f5.class
            switch(r0) {
                case -1443803332: goto Ldd;
                case -1208165437: goto Lc0;
                case -1054053633: goto La4;
                case -822443309: goto L88;
                case -497456467: goto L7e;
                case 886691415: goto L60;
                case 886923942: goto L56;
                case 974172121: goto L4c;
                case 1529575902: goto L2e;
                case 1897686880: goto L10;
                default: goto Le;
            }
        Le:
            goto Lf9
        L10:
            java.lang.String r0 = "find_friends_by_search"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L1a
            goto Lf9
        L1a:
            bv4.m r3 = bv4.n0.c(r1)
            pp2.f5 r3 = (pp2.f5) r3
            dz0.w6 r3 = (dz0.w6) r3
            pp2.z8 r3 = r3.ke()
            java.lang.String r0 = "Search.Entrance"
            wq4.kr2 r3 = r3.G0(r0)
            goto Lfa
        L2e:
            java.lang.String r0 = "find_friends_by_finder"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L38
            goto Lf9
        L38:
            bv4.m r3 = bv4.n0.c(r1)
            pp2.f5 r3 = (pp2.f5) r3
            dz0.w6 r3 = (dz0.w6) r3
            pp2.z8 r3 = r3.ke()
            java.lang.String r0 = "FinderEntrance"
            wq4.kr2 r3 = r3.G0(r0)
            goto Lfa
        L4c:
            java.lang.String r0 = "find_live_friends_by_near"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto Le6
            goto Lf9
        L56:
            java.lang.String r0 = "find_friends_by_ting"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto Lad
            goto Lf9
        L60:
            java.lang.String r0 = "find_friends_by_look"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L6a
            goto Lf9
        L6a:
            bv4.m r3 = bv4.n0.c(r1)
            pp2.f5 r3 = (pp2.f5) r3
            dz0.w6 r3 = (dz0.w6) r3
            pp2.z8 r3 = r3.ke()
            java.lang.String r0 = "NewLife.Entrance"
            wq4.kr2 r3 = r3.G0(r0)
            goto Lfa
        L7e:
            java.lang.String r0 = "find_friends_by_finder_live"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L91
            goto Lf9
        L88:
            java.lang.String r0 = "find_friends_by_finder_live_above_look"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L91
            goto Lf9
        L91:
            bv4.m r3 = bv4.n0.c(r1)
            pp2.f5 r3 = (pp2.f5) r3
            dz0.w6 r3 = (dz0.w6) r3
            pp2.z8 r3 = r3.ke()
            java.lang.String r0 = "FinderLiveEntrance"
            wq4.kr2 r3 = r3.G0(r0)
            goto Lfa
        La4:
            java.lang.String r0 = "find_friends_by_ting_play_state"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto Lad
            goto Lf9
        Lad:
            bv4.m r3 = bv4.n0.c(r1)
            pp2.f5 r3 = (pp2.f5) r3
            dz0.w6 r3 = (dz0.w6) r3
            pp2.z8 r3 = r3.ke()
            java.lang.String r0 = "Listen.Entrance"
            wq4.kr2 r3 = r3.G0(r0)
            goto Lfa
        Lc0:
            java.lang.String r0 = "more_tab_game_recommend"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto Lca
            goto Lf9
        Lca:
            bv4.m r3 = bv4.n0.c(r1)
            pp2.f5 r3 = (pp2.f5) r3
            dz0.w6 r3 = (dz0.w6) r3
            pp2.z8 r3 = r3.ke()
            java.lang.String r0 = "Game.Entrance"
            wq4.kr2 r3 = r3.G0(r0)
            goto Lfa
        Ldd:
            java.lang.String r0 = "find_friends_by_near_v3"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto Le6
            goto Lf9
        Le6:
            bv4.m r3 = bv4.n0.c(r1)
            pp2.f5 r3 = (pp2.f5) r3
            dz0.w6 r3 = (dz0.w6) r3
            pp2.z8 r3 = r3.ke()
            java.lang.String r0 = "NearbyEntrance"
            wq4.kr2 r3 = r3.G0(r0)
            goto Lfa
        Lf9:
            r3 = 0
        Lfa:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ir4.e.e(java.lang.String):wq4.kr2");
    }

    public final Map f(String entryKey, ra raVar, kr2 kr2Var) {
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        o.g(entryKey, "entryKey");
        if (raVar == null) {
            linkedHashMap = null;
        } else {
            linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("tipsid", raVar.field_tipsId);
            linkedHashMap.put("tips_uuid", raVar.field_tips_uuid);
            e0 e0Var = ra.Q;
            linkedHashMap.put("ctrlinfo_business_type", Integer.valueOf(raVar.V0(false)));
            linkedHashMap.put("ctrl_type", Integer.valueOf(raVar.field_ctrInfo.f404135e));
            if (f272225e == null) {
                f272225e = Integer.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(c0.clicfg_red_dot_report_filter_ext_report_info_conifg, 0));
                m2.j("MicroMsg.RedDotReportUtils", "cur extReportInfoFieldConfig is " + f272225e, null);
            }
            int iIndexOf = ((ArrayList) f272224d).indexOf(entryKey);
            int i16 = iIndexOf != -1 ? 1 << iIndexOf : 0;
            Integer num = f272225e;
            o.d(num);
            if ((i16 & num.intValue()) != 0) {
                lk2 lk2Var = raVar.field_ctrInfo;
                linkedHashMap.put("ext_reportinfo", lk2Var != null ? lk2Var.f404147t : null);
            }
            linkedHashMap.put("tab_tips_revoke_id", raVar.field_revokeId);
            linkedHashMap.put("object_id", fx1.b.s(raVar.c1().getLong(0)));
        }
        if (kr2Var == null) {
            linkedHashMap2 = null;
        } else {
            linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("show_path", kr2Var.f403377i);
            linkedHashMap2.put("show_parent_path", kr2Var.f403378m);
            linkedHashMap2.put("show_type", Integer.valueOf(kr2Var.f403372d));
            linkedHashMap2.put("message_num", Integer.valueOf(kr2Var.f403373e));
            linkedHashMap2.put("limit_expose_count", Integer.valueOf(kr2Var.f403385t));
            linkedHashMap2.put("limit_expose_strategy", Integer.valueOf(kr2Var.f403386u));
        }
        if (linkedHashMap == null && linkedHashMap2 == null) {
            return null;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        if (linkedHashMap != null) {
            linkedHashMap3.putAll(linkedHashMap);
        }
        if (linkedHashMap2 != null) {
            linkedHashMap3.putAll(linkedHashMap2);
        }
        return linkedHashMap3;
    }

    public final String g(String entryKey) {
        kr2 kr2VarD;
        o.g(entryKey, "entryKey");
        if (o.b(entryKey, "album_dyna_photo_ui_title")) {
            if (((r1) q0.a()).r1() > 0) {
                return String.valueOf(((r1) q0.a()).r1());
            }
            return null;
        }
        if (!o.b(entryKey, "find_friends_by_finder") || (kr2VarD = d(entryKey)) == null) {
            return null;
        }
        return String.valueOf(kr2VarD.f403373e);
    }

    public final String h(String entryKey) {
        o.g(entryKey, "entryKey");
        if (!o.b(entryKey, "album_dyna_photo_ui_title")) {
            return null;
        }
        Object objL = j1.u().d().l(68418, "");
        o.e(objL, "null cannot be cast to non-null type kotlin.String");
        return (String) objL;
    }

    public final Map i(String entryKey) {
        o.g(entryKey, "entryKey");
        if (!o.b(entryKey, "album_dyna_photo_ui_title")) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("sns_feed_id", j1.u().d().l(68418, ""));
        linkedHashMap.put("sns_object_username", j1.u().d().l(68377, ""));
        return linkedHashMap;
    }

    public final Map j() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = com.tencent.mm.sdk.platformtools.z.f182620e;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("revision", str);
        linkedHashMap.put("entry_switch", Integer.valueOf(x01.f.fa().f419124d));
        linkedHashMap.put("entry_red_dot_switch", Long.valueOf(x01.f.fa().da()));
        linkedHashMap.put("device_support_magic_window", Integer.valueOf(oj.s0() ? 1 : 0));
        return linkedHashMap;
    }

    public final String k(int i16, String redDotKey, String entryKey) {
        o.g(redDotKey, "redDotKey");
        o.g(entryKey, "entryKey");
        return i16 + '@' + redDotKey + '@' + entryKey;
    }

    public final int l(Object obj) {
        Boolean boolValueOf;
        Intent intent;
        if (!(obj instanceof Fragment)) {
            return -1;
        }
        String simpleName = obj.getClass().getSimpleName();
        Set set = f272222b;
        if (!set.contains(simpleName)) {
            return -1;
        }
        Fragment fragment = (Fragment) obj;
        String simpleName2 = fragment.getClass().getSimpleName();
        if (o.b("com.tencent.mm.ui.conversation.MainUI", simpleName2) || o.b("MainUI", simpleName2)) {
            FragmentActivity activity = fragment.getActivity();
            boolValueOf = (activity == null || (intent = activity.getIntent()) == null) ? null : Boolean.valueOf(intent.getBooleanExtra("is_real_main_tab", true));
        } else {
            boolValueOf = Boolean.TRUE;
        }
        if (o.b(boolValueOf, Boolean.FALSE)) {
            return -1;
        }
        return n0.Z(set, simpleName);
    }

    public final boolean m(String str) {
        return o.b("com.tencent.mm.ui.LauncherUI", str) || o.b("LauncherUI", str);
    }

    public final boolean n() {
        if (f272227g == null) {
            f272227g = Boolean.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(c0.clicfg_launcher_reddot_report_open_config, true));
            m2.j("MicroMsg.RedDotReportUtils", "cur isOpenRedDotReporter = " + f272227g, null);
        }
        Boolean bool = f272227g;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
