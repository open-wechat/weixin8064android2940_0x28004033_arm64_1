package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONObject;
import wq4.al2;
import wq4.th1;
import wq4.uh1;

/* loaded from: classes3.dex */
public final class cz extends i {
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final com.tencent.mm.plugin.finder.live.widget.zm E;
    public com.tencent.mm.plugin.finder.live.widget.im F;
    public com.tencent.mm.ui.widget.dialog.i1 G;
    public String H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f106285J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public int P;
    public th1 Q;
    public boolean R;
    public final qb2.i4 S;

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f106286p;

    /* renamed from: q, reason: collision with root package name */
    public final String f106287q;

    /* renamed from: r, reason: collision with root package name */
    public final int f106288r;

    /* renamed from: s, reason: collision with root package name */
    public final int f106289s;

    /* renamed from: t, reason: collision with root package name */
    public final int f106290t;

    /* renamed from: u, reason: collision with root package name */
    public final int f106291u;

    /* renamed from: v, reason: collision with root package name */
    public final int f106292v;

    /* renamed from: w, reason: collision with root package name */
    public final int f106293w;

    /* renamed from: x, reason: collision with root package name */
    public final int f106294x;

    /* renamed from: y, reason: collision with root package name */
    public final int f106295y;

    /* renamed from: z, reason: collision with root package name */
    public final int f106296z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz(ViewGroup root, aj0.c statusMonitor, al2 al2Var) {
        super(root, statusMonitor, al2Var);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f106286p = statusMonitor;
        this.f106287q = "FinderLiveNewMemberProfilePlugin";
        this.f106288r = 1;
        this.f106289s = 10;
        this.f106290t = 11;
        this.f106291u = 12;
        this.f106292v = 13;
        this.f106293w = 14;
        this.f106294x = 15;
        this.f106295y = 16;
        this.f106296z = 17;
        this.A = 18;
        this.B = 19;
        this.C = 20;
        this.D = 21;
        Context context = root.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        com.tencent.mm.plugin.finder.live.widget.zm zmVar = new com.tencent.mm.plugin.finder.live.widget.zm(context, this, null, 4, null);
        this.E = zmVar;
        this.I = "";
        Context context2 = root.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        this.S = new qb2.i4(context2, S0());
        zmVar.K = new gy(this);
        zmVar.f113805J = hy.f106916d;
        zmVar.L = new iy(this);
        zmVar.M = new ky(this);
        zmVar.N = new ly(this);
    }

    public static void z1(cz czVar, int i16, String str, String str2, long j16, di5.l lVar, int i17, Object obj) {
        String str3 = (i17 & 2) != 0 ? null : str;
        String str4 = (i17 & 4) != 0 ? null : str2;
        long j17 = (i17 & 8) != 0 ? 0L : j16;
        String str5 = czVar.H;
        if (str5 == null || str5.length() == 0) {
            lVar.invoke(null);
            return;
        }
        qb2.dd ddVarV0 = czVar.V0();
        if (ddVarV0 != null) {
            String str6 = czVar.H;
            th1 th1Var = czVar.Q;
            com.tencent.mm.protobuf.g byteString = th1Var != null ? th1Var.getByteString(9) : null;
            uh1 uh1Var = new uh1();
            uh1Var.set(0, str3);
            uh1Var.set(1, str4);
            uh1Var.set(2, Long.valueOf(j17));
            ((qb2.e4) ddVarV0).y(str6, i16, byteString, true, 1000L, uh1Var, new bz(czVar, lVar));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void B(Bundle bundle, Object obj, long j16) {
        String string = bundle != null ? bundle.getString("ACTION_POST_PORTRAIT", "") : null;
        if (kotlin.jvm.internal.o.b(string != null ? string : "", "PORTRAIT_ACTION_GOTO_PROFILE_NEW_MEMBER_PROFILE")) {
            ty tyVar = new ty(this, bundle, obj, j16);
            Pattern pattern = ah0.v.f3296a;
            com.tencent.mm.sdk.platformtools.x3.i(tyVar, j16);
        }
    }

    @Override // aj0.a
    public boolean B0() {
        if (u0() != 0) {
            return false;
        }
        this.E.Z();
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        Object next;
        String string;
        Object next2;
        int i16;
        int i17;
        oh5.f0 f0Var;
        byte[] byteArray;
        Object next3;
        oh5.f0 f0Var2;
        byte[] byteArray2;
        FinderContact finderContact;
        oh5.f0 f0Var3;
        byte[] byteArray3;
        oh5.f0 f0Var4;
        byte[] byteArray4;
        List list;
        Object next4;
        xd2.p pVar;
        List listL3;
        Object next5;
        FinderContact finderContact2;
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal != 49) {
            if (iOrdinal != 123) {
                return;
            }
            com.tencent.mm.plugin.finder.live.widget.zm zmVar = this.E;
            if (zmVar.C() && zmVar.a0() && zmVar.O1) {
                i iVar = zmVar.H;
                if (iVar == null || (listL3 = ((zd2.d4) iVar.P0(zd2.d4.class)).L3()) == null) {
                    pVar = null;
                } else {
                    synchronized (listL3) {
                        Iterator it = listL3.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next5 = null;
                                break;
                            }
                            next5 = it.next();
                            String str = ((xd2.p) next5).f422721c;
                            th1 th1Var = zmVar.P;
                            if (kotlin.jvm.internal.o.b(str, (th1Var == null || (finderContact2 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact2.getUsername())) {
                                break;
                            }
                        }
                    }
                    pVar = (xd2.p) next5;
                }
                if (pVar != null) {
                    return;
                }
                com.tencent.mm.plugin.finder.live.widget.d0.h(zmVar, false, 1, null);
                ProgressBar progressBar = zmVar.I1;
                if (progressBar != null) {
                    progressBar.setVisibility(8);
                }
                TextView textView = zmVar.J1;
                if (textView == null) {
                    return;
                }
                textView.setVisibility(0);
                return;
            }
            return;
        }
        this.M = bundle != null ? bundle.getBoolean("PARAM_MEMBERS_PROFILE_NEED_NOTIFY_CLOSE") : false;
        this.P = bundle != null ? bundle.getInt("PARAM_MEMBERS_PROFILE_SOURCE_TYPE") : 0;
        this.H = bundle != null ? bundle.getString("PARAM_MEMBERS_PROFILE_USERNAME") : null;
        String string2 = bundle != null ? bundle.getString("PARAM_MEMBERS_PROFILE_USER_MIC_ID") : null;
        if (string2 == null) {
            string2 = "";
        }
        this.I = string2;
        if ((string2.length() == 0) && (list = ((zd2.d4) P0(zd2.d4.class)).f443714w) != null) {
            synchronized (list) {
                Iterator it5 = list.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next4 = null;
                        break;
                    } else {
                        next4 = it5.next();
                        if (kotlin.jvm.internal.o.b(((xd2.p) next4).f422721c, this.H)) {
                            break;
                        }
                    }
                }
            }
            xd2.p pVar2 = (xd2.p) next4;
            if (pVar2 != null) {
                String str2 = pVar2.f422719a;
                if (str2 == null) {
                    str2 = "";
                }
                this.I = str2;
            }
        }
        this.R = bundle != null ? bundle.getBoolean("PARAM_MEMBERS_PROFILE_REPLAY_GIFT") : false;
        this.f106285J = bundle != null ? bundle.getBoolean("PARAM_MEMBERS_PROFILE_IS_OTHER_ROOM_USER", false) : false;
        switch (this.P) {
            case 1:
                if (!md2.k4.f304092a.A1() && !((zd2.v0) P0(zd2.v0.class)).Q) {
                    com.tencent.mm.sdk.platformtools.m2.j(this.f106287q, "LIVE_STATUS_OPEN_MEMBER_PROFILE sourceType:" + this.P + ", not anchor!", null);
                    return;
                }
                String str3 = this.H;
                if (!(str3 == null || str3.length() == 0)) {
                    Iterator it6 = ((zd2.b5) P0(zd2.b5.class)).f443607f.iterator();
                    while (true) {
                        if (it6.hasNext()) {
                            next = it6.next();
                            FinderContact finderContact3 = (FinderContact) ((th1) next).getCustom(0);
                            if (kotlin.jvm.internal.o.b(finderContact3 != null ? finderContact3.getUsername() : null, this.H)) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    th1 th1Var2 = (th1) next;
                    this.Q = th1Var2;
                    this.K = ah0.v.y(th1Var2 != null ? th1Var2.getInteger(2) : 0, 1);
                    th1 th1Var3 = this.Q;
                    this.L = ah0.v.y(th1Var3 != null ? th1Var3.getInteger(2) : 0, 2);
                    z1(this, 6, null, null, 0L, new yy(this), 14, null);
                    break;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j(this.f106287q, "LIVE_STATUS_OPEN_MEMBER_PROFILE sourceType:" + this.P + ", username:" + this.H + " is empty!", null);
                    return;
                }
            case 2:
                String str4 = this.H;
                if (!(str4 == null || str4.length() == 0)) {
                    if (bundle == null || (string = bundle.getString("PARAM_MEMBERS_PROFILE_MESSAGE_ID")) == null) {
                        string = "";
                    }
                    String str5 = string;
                    long j16 = bundle != null ? bundle.getLong("PARAM_MEMBERS_PROFILE_MESSAGE_SEQ") : 0L;
                    List list2 = ((zd2.t4) P0(zd2.t4.class)).f444085f;
                    kotlin.jvm.internal.o.f(list2, "<get-msgList>(...)");
                    synchronized (list2) {
                        Iterator it7 = list2.iterator();
                        while (true) {
                            if (it7.hasNext()) {
                                next2 = it7.next();
                                if (kotlin.jvm.internal.o.b(((qb2.fd) next2).a(), this.H)) {
                                }
                            } else {
                                next2 = null;
                            }
                        }
                    }
                    qb2.fd fdVar = (qb2.fd) next2;
                    this.Q = fdVar != null ? fdVar.p() : null;
                    Boolean boolValueOf = (Boolean) ((zd2.v0) P0(zd2.v0.class)).R1.get(this.H);
                    if (boolValueOf == null) {
                        com.tencent.mm.sdk.platformtools.m2.j(this.f106287q, "LIVE_STATUS_OPEN_MEMBER_PROFILE SOURCE_TYPE_COMMENT disableCommentCacheMap:" + this.H + " is empty!", null);
                        th1 th1Var4 = this.Q;
                        boolValueOf = Boolean.valueOf(ah0.v.y(th1Var4 != null ? th1Var4.getInteger(2) : 0, 1));
                    } else {
                        th1 th1Var5 = this.Q;
                        if (th1Var5 != null) {
                            if (boolValueOf.booleanValue()) {
                                th1 th1Var6 = this.Q;
                                int integer = th1Var6 != null ? th1Var6.getInteger(2) : 0;
                                Pattern pattern = ah0.v.f3296a;
                                i16 = integer | 1;
                            } else {
                                th1 th1Var7 = this.Q;
                                int integer2 = th1Var7 != null ? th1Var7.getInteger(2) : 0;
                                Pattern pattern2 = ah0.v.f3296a;
                                i16 = integer2 & (-2);
                            }
                            th1Var5.set(2, Integer.valueOf(i16));
                        }
                    }
                    this.K = boolValueOf.booleanValue();
                    Boolean boolValueOf2 = (Boolean) ((zd2.v0) P0(zd2.v0.class)).S1.get(this.H);
                    if (boolValueOf2 == null) {
                        th1 th1Var8 = this.Q;
                        boolValueOf2 = Boolean.valueOf(ah0.v.y(th1Var8 != null ? th1Var8.getInteger(2) : 0, 2));
                    } else {
                        th1 th1Var9 = this.Q;
                        if (th1Var9 != null) {
                            if (boolValueOf2.booleanValue()) {
                                th1 th1Var10 = this.Q;
                                int integer3 = th1Var10 != null ? th1Var10.getInteger(2) : 0;
                                Pattern pattern3 = ah0.v.f3296a;
                                i17 = integer3 | 2;
                            } else {
                                th1 th1Var11 = this.Q;
                                int integer4 = th1Var11 != null ? th1Var11.getInteger(2) : 0;
                                Pattern pattern4 = ah0.v.f3296a;
                                i17 = integer4 & (-3);
                            }
                            th1Var9.set(2, Integer.valueOf(i17));
                        }
                    }
                    this.L = boolValueOf2.booleanValue();
                    z1(this, 5, null, str5, j16, new wy(this), 2, null);
                    break;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j(this.f106287q, "LIVE_STATUS_OPEN_MEMBER_PROFILE sourceType:" + this.P + ", username:" + this.H + " is empty!", null);
                    return;
                }
            case 3:
            case 8:
            case 9:
                if (bundle == null || (byteArray = bundle.getByteArray("PARAM_MEMBERS_PROFILE_CONTACT")) == null) {
                    f0Var = null;
                } else {
                    th1 th1Var12 = new th1();
                    try {
                        th1Var12.parseFrom(byteArray);
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                        th1Var12 = null;
                    }
                    this.Q = th1Var12;
                    List listL32 = ((zd2.d4) P0(zd2.d4.class)).L3();
                    kotlin.jvm.internal.o.f(listL32, "<get-allLinkMicUserList>(...)");
                    synchronized (listL32) {
                        Iterator it8 = listL32.iterator();
                        while (true) {
                            if (it8.hasNext()) {
                                next3 = it8.next();
                                if (kotlin.jvm.internal.o.b(((xd2.p) next3).f422719a, this.I)) {
                                }
                            } else {
                                next3 = null;
                            }
                        }
                    }
                    xd2.p pVar3 = (xd2.p) next3;
                    z1(this, 4, pVar3 != null ? pVar3.f422724f : null, null, 0L, new zy(this), 12, null);
                    f0Var = oh5.f0.f319900a;
                }
                if (f0Var == null) {
                    com.tencent.mm.sdk.platformtools.m2.j(this.f106287q, "LIVE_STATUS_OPEN_MEMBER_PROFILE sourceType:" + this.P + ", contact is empty!", null);
                    return;
                }
                break;
            case 4:
                if (bundle == null || (byteArray2 = bundle.getByteArray("PARAM_MEMBERS_PROFILE_CONTACT")) == null) {
                    f0Var2 = null;
                } else {
                    th1 th1Var13 = new th1();
                    try {
                        th1Var13.parseFrom(byteArray2);
                    } catch (Exception e17) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e17);
                        th1Var13 = null;
                    }
                    this.Q = th1Var13;
                    if (!md2.k4.f304092a.A1() && ((zd2.v0) P0(zd2.v0.class)).E3()) {
                        String str6 = ((zd2.v0) P0(zd2.v0.class)).f444185n;
                        th1 th1Var14 = this.Q;
                        if (!kotlin.jvm.internal.o.b(str6, (th1Var14 == null || (finderContact = (FinderContact) th1Var14.getCustom(0)) == null) ? null : finderContact.getUsername())) {
                            com.tencent.mm.sdk.platformtools.m2.j(this.f106287q, "ur visitor and anonymous mode now. don't check others.", null);
                            tw4.u7.g(this.f3734d.getContext(), this.f3734d.getContext().getResources().getString(R.string.d5x));
                            return;
                        }
                    }
                    y1(this.Q, this.f106285J);
                    f0Var2 = oh5.f0.f319900a;
                }
                if (f0Var2 == null) {
                    com.tencent.mm.sdk.platformtools.m2.j(this.f106287q, "LIVE_STATUS_OPEN_MEMBER_PROFILE sourceType:" + this.P + ", contact is empty!", null);
                    return;
                }
                break;
            case 6:
                z1(this, 0, null, null, 0L, new vy(this), 14, null);
                break;
            case 7:
                String str7 = this.H;
                if (str7 == null || str7.length() == 0) {
                    com.tencent.mm.sdk.platformtools.m2.j(this.f106287q, "LIVE_STATUS_OPEN_MEMBER_PROFILE sourceType:" + this.P + ", username:" + this.H + " is empty!", null);
                    return;
                }
                if (bundle == null || (byteArray3 = bundle.getByteArray("PARAM_MEMBERS_PROFILE_CONTACT")) == null) {
                    f0Var3 = null;
                } else {
                    th1 th1Var15 = new th1();
                    try {
                        th1Var15.parseFrom(byteArray3);
                    } catch (Exception e18) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e18);
                        th1Var15 = null;
                    }
                    this.Q = th1Var15;
                    z1(this, 6, null, null, 0L, new xy(this), 14, null);
                    f0Var3 = oh5.f0.f319900a;
                }
                if (f0Var3 == null) {
                    com.tencent.mm.sdk.platformtools.m2.j(this.f106287q, "LIVE_STATUS_OPEN_MEMBER_PROFILE sourceType:" + this.P + ", contact is empty!", null);
                    return;
                }
                break;
            case 10:
            case 11:
                String str8 = this.H;
                if (str8 == null || str8.length() == 0) {
                    com.tencent.mm.sdk.platformtools.m2.j(this.f106287q, "LIVE_STATUS_OPEN_MEMBER_PROFILE sourceType:" + this.P + ", username:" + this.H + " is empty!", null);
                    return;
                }
                if (bundle == null || (byteArray4 = bundle.getByteArray("PARAM_MEMBERS_PROFILE_CONTACT")) == null) {
                    f0Var4 = null;
                } else {
                    th1 th1Var16 = new th1();
                    try {
                        th1Var16.parseFrom(byteArray4);
                    } catch (Exception e19) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e19);
                        th1Var16 = null;
                    }
                    this.Q = th1Var16;
                    y1(th1Var16, this.f106285J);
                    f0Var4 = oh5.f0.f319900a;
                }
                if (f0Var4 == null) {
                    com.tencent.mm.sdk.platformtools.m2.j(this.f106287q, "LIVE_STATUS_OPEN_MEMBER_PROFILE sourceType:" + this.P + ", contact is empty!", null);
                    return;
                }
                break;
        }
        String str9 = this.f106287q;
        StringBuilder sb6 = new StringBuilder("LIVE_STATUS_OPEN_MEMBER_PROFILE sourceType:");
        sb6.append(this.P);
        sb6.append(",disableComment:");
        sb6.append(this.K);
        sb6.append(",liveCustomerContact is empty:");
        sb6.append(this.Q == null);
        sb6.append('!');
        com.tencent.mm.sdk.platformtools.m2.j(str9, sb6.toString(), null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        this.E.T();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void s1(ArrayList arrayList, th1 th1Var) throws Resources.NotFoundException {
        if (xd2.o.a(th1Var)) {
            return;
        }
        int i16 = this.f106296z;
        String string = this.f3734d.getContext().getResources().getString(R.string.f47585dy2);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        arrayList.add(new ge2.r(i16, string, R.raw.icons_outlined_chats, false, false, 24, null));
    }

    public final void t1() {
        if (this.M) {
            aj0.b bVar = aj0.b.X1;
            Bundle bundle = new Bundle();
            bundle.putBoolean("PARAM_FINDER_LIVE_MEMBER_SKIP_LOADING", true);
            this.f106286p.statusChange(bVar, bundle);
        }
    }

    public final boolean u1(int i16) {
        if ((i16 != 0 && i16 != 1) || ((zd2.d4) P0(zd2.d4.class)).f443714w.size() < 4) {
            return true;
        }
        ViewGroup viewGroup = this.f3734d;
        tw4.u7.m(viewGroup.getContext(), viewGroup.getContext().getResources().getString(R.string.f47494dm4));
        return false;
    }

    public final boolean v1() {
        if (!((zd2.p2) P0(zd2.p2.class)).N3()) {
            return true;
        }
        ViewGroup viewGroup = this.f3734d;
        tw4.u7.m(viewGroup.getContext(), viewGroup.getContext().getResources().getString(R.string.d8j));
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w1() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1587
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.cz.w1():void");
    }

    public final void x1() throws Resources.NotFoundException {
        String username;
        Object next;
        FinderContact finderContact;
        FinderContact finderContact2;
        FinderContact finderContact3;
        List list = ((zd2.d4) P0(zd2.d4.class)).f443714w;
        kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
        synchronized (list) {
            Iterator it = list.iterator();
            while (true) {
                username = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                String str = ((xd2.p) next).f422721c;
                th1 th1Var = this.Q;
                if (kotlin.jvm.internal.o.b(str, (th1Var == null || (finderContact3 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact3.getUsername())) {
                    break;
                }
            }
        }
        boolean z16 = next != null;
        th1 th1Var2 = this.Q;
        Integer numValueOf = th1Var2 != null ? Integer.valueOf(th1Var2.getInteger(7)) : null;
        md2.k4 k4Var = md2.k4.f304092a;
        int iH0 = k4Var.h0();
        com.tencent.mm.sdk.platformtools.m2.j(this.f106287q, "setMoreActionState isMicAudienceContact: " + z16 + " roleType: " + numValueOf + " selfRoleType: " + iH0, null);
        if (this.P == 7 && !k4Var.A1() && z16 && (iH0 == 3 || (numValueOf != null && numValueOf.intValue() == 3))) {
            ei0.v0 v0Var = qb2.nc.f334685c;
            if (v0Var != null && v0Var.V()) {
                w1();
                com.tencent.mm.plugin.finder.live.widget.im imVar = this.F;
                if (imVar != null) {
                    imVar.a(0);
                    return;
                }
                return;
            }
        }
        if (!k4Var.A1() && (!((zd2.v0) P0(zd2.v0.class)).Q || !((zd2.v0) P0(zd2.v0.class)).Z4())) {
            com.tencent.mm.plugin.finder.live.widget.im imVar2 = this.F;
            if (imVar2 != null) {
                imVar2.a(4);
                return;
            }
            return;
        }
        com.tencent.mm.plugin.finder.live.widget.zm zmVar = this.E;
        String strE = zmVar.Q1;
        if (strE == null) {
            strE = np2.c.e(zmVar.f111497e);
        }
        th1 th1Var3 = this.Q;
        if (!kotlin.jvm.internal.o.b((th1Var3 == null || (finderContact2 = (FinderContact) th1Var3.getCustom(0)) == null) ? null : finderContact2.getUsername(), strE)) {
            th1 th1Var4 = this.Q;
            if (th1Var4 != null && (finderContact = (FinderContact) th1Var4.getCustom(0)) != null) {
                username = finderContact.getUsername();
            }
            if (!kotlin.jvm.internal.o.b(username, nt0.w1.s())) {
                if (!k4Var.A1() && ((((zd2.v0) P0(zd2.v0.class)).Q || ((zd2.v0) P0(zd2.v0.class)).Z4()) && k4Var.F1(this.Q))) {
                    com.tencent.mm.plugin.finder.live.widget.im imVar3 = this.F;
                    if (imVar3 != null) {
                        imVar3.a(4);
                        return;
                    }
                    return;
                }
                int i16 = this.P;
                if (i16 != 1 && i16 != 2 && i16 != 3 && i16 != 8 && i16 != 6 && i16 != 9 && i16 != 7 && i16 != 10 && i16 != 11) {
                    com.tencent.mm.plugin.finder.live.widget.im imVar4 = this.F;
                    if (imVar4 != null) {
                        imVar4.a(4);
                        return;
                    }
                    return;
                }
                w1();
                com.tencent.mm.plugin.finder.live.widget.im imVar5 = this.F;
                if (imVar5 != null) {
                    imVar5.a(0);
                    return;
                }
                return;
            }
        }
        com.tencent.mm.plugin.finder.live.widget.im imVar6 = this.F;
        if (imVar6 != null) {
            imVar6.a(4);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        this.E.R();
    }

    public final void y1(th1 th1Var, boolean z16) {
        String username;
        if (th1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f106287q, "show profile fail,contact is null!", null);
            return;
        }
        K0(0);
        this.E.g0(th1Var, ah0.v.t(((zd2.x0) P0(zd2.x0.class)).f444313m), this.P, this.f106921h, z16, this.I);
        x1();
        if (this.f106286p.getLiveRole() != 1) {
            yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
            yc2.h2[] h2VarArr = yc2.h2.f433931d;
            int i16 = this.P;
            int integer = th1Var.getInteger(7);
            String str = this.H;
            p0Var.xf(1, i16, integer, str != null ? str : "");
            return;
        }
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
        yc2.h0.f433913i.W = true;
        JSONObject jSONObject = new JSONObject();
        yc2.u2[] u2VarArr = yc2.u2.f434605d;
        String strValueOf = String.valueOf(1);
        FinderContact finderContact = (FinderContact) th1Var.getCustom(0);
        if (finderContact == null || (username = finderContact.getUsername()) == null) {
            username = "";
        }
        jSONObject.put(strValueOf, username);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.L6((pp2.qa) mVarC, yc2.i4.f434009n, jSONObject.toString(), null, 4, null);
        yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
        yc2.e2[] e2VarArr = yc2.e2.f433844d;
        int i17 = this.P;
        int integer2 = th1Var.getInteger(7);
        String str2 = this.H;
        h0Var.ld(1, i17, integer2, str2 != null ? str2 : "");
    }
}
