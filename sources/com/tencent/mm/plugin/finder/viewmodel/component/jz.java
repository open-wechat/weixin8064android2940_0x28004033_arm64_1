package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.autogen.mmdata.rpt.FinderJointBusinessWithContextIDStruct;
import com.tencent.mm.plugin.finder.activity.fragment.FinderActivityFragment;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.ui.FinderHomeUI;
import com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.ui.fragment.FinderReportFragment;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.hj0;

/* loaded from: classes2.dex */
public final class jz extends UIComponent implements com.tencent.mm.plugin.finder.view.r9, pp2.k9 {

    /* renamed from: y1 */
    public static final fz f126821y1 = new fz(null);
    public int A;
    public String B;
    public int C;
    public String D;
    public h42.c E;
    public g42.d F;
    public fk2.q3 G;
    public fk2.a4 H;
    public fk2.r1 I;

    /* renamed from: J */
    public fk2.r4 f126822J;
    public fk2.n2 K;
    public fk2.m2 L;
    public fk2.d5 M;
    public h42.c N;
    public g42.d P;
    public h42.n Q;
    public fk2.o0 R;
    public h42.c S;
    public g42.d T;
    public fk2.q3 U;
    public fk2.a4 V;
    public h42.c W;
    public g42.d X;
    public fk2.q3 Y;
    public fk2.f1 Z;

    /* renamed from: d */
    public int f126823d;

    /* renamed from: e */
    public int f126824e;

    /* renamed from: f */
    public int f126825f;

    /* renamed from: g */
    public long f126826g;

    /* renamed from: h */
    public String f126827h;

    /* renamed from: i */
    public int f126828i;

    /* renamed from: l1 */
    public fk2.f1 f126829l1;

    /* renamed from: m */
    public int f126830m;

    /* renamed from: n */
    public String f126831n;

    /* renamed from: o */
    public String f126832o;

    /* renamed from: p */
    public String f126833p;

    /* renamed from: p0 */
    public h42.c f126834p0;

    /* renamed from: p1 */
    public h42.p f126835p1;

    /* renamed from: q */
    public String f126836q;

    /* renamed from: q1 */
    public fk2.x0 f126837q1;

    /* renamed from: r */
    public String f126838r;

    /* renamed from: r1 */
    public boolean f126839r1;

    /* renamed from: s */
    public String f126840s;

    /* renamed from: s1 */
    public boolean f126841s1;

    /* renamed from: t */
    public int f126842t;

    /* renamed from: t1 */
    public boolean f126843t1;

    /* renamed from: u */
    public int f126844u;

    /* renamed from: u1 */
    public boolean f126845u1;

    /* renamed from: v */
    public String f126846v;

    /* renamed from: v1 */
    public final LinkedList f126847v1;

    /* renamed from: w */
    public String f126848w;

    /* renamed from: w1 */
    public fk2.d4 f126849w1;

    /* renamed from: x */
    public String f126850x;

    /* renamed from: x0 */
    public g42.d f126851x0;

    /* renamed from: x1 */
    public final iz f126852x1;

    /* renamed from: y */
    public String f126853y;

    /* renamed from: y0 */
    public fk2.q3 f126854y0;

    /* renamed from: z */
    public String f126855z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126831n = "";
        this.f126840s = "{}";
        this.f126846v = "";
        this.f126848w = "";
        this.f126850x = "";
        this.f126853y = "";
        this.f126855z = "";
        this.A = -1;
        this.B = "";
        this.D = "";
        this.f126839r1 = true;
        this.f126841s1 = true;
        this.f126845u1 = true;
        this.f126847v1 = new LinkedList();
        this.f126852x1 = new iz(this, "FinderReporterThread");
    }

    public static final void B3(jz jzVar) {
        fk2.x0 x0Var;
        if (jzVar.Y3()) {
            fk2.o0 o0Var = jzVar.R;
            if (o0Var != null) {
                o0Var.A0();
            }
            fk2.a4 a4Var = jzVar.V;
            if (a4Var != null) {
                a4Var.A0();
            }
            fk2.f1 f1Var = jzVar.Z;
            if (f1Var != null) {
                f1Var.A0();
                return;
            }
            return;
        }
        if (jzVar.d4()) {
            fk2.a4 a4Var2 = jzVar.H;
            if (a4Var2 != null) {
                a4Var2.A0();
                return;
            }
            return;
        }
        if (jzVar.e4()) {
            fk2.r4 r4Var = jzVar.f126822J;
            if (r4Var != null) {
                r4Var.A0();
                return;
            }
            return;
        }
        if (jzVar.f126824e == 5) {
            fk2.d5 d5Var = jzVar.M;
            if (d5Var != null) {
                d5Var.A0();
                return;
            }
            return;
        }
        if (!jzVar.a4() || (x0Var = jzVar.f126837q1) == null) {
            return;
        }
        x0Var.A0();
    }

    public static /* synthetic */ void X3(jz jzVar, int i16, int i17, di5.a aVar, int i18, Object obj) throws JSONException {
        if ((i18 & 2) != 0) {
            i17 = 0;
        }
        if ((i18 & 4) != 0) {
            aVar = null;
        }
        jzVar.W3(i16, i17, aVar);
    }

    public void C3(String key, String value) throws JSONException {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(value, "value");
        try {
            JSONObject jSONObject = new JSONObject(wk5.i0.t(this.f126840s, ";", ",", false, 4, null));
            jSONObject.put(key, value);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            this.f126840s = wk5.i0.r(string, ",", ";", false);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderReporterUIC", String.valueOf(e16.getMessage()), null);
        }
    }

    public void D3(String str) {
        if (str == null || str.length() == 0) {
            this.f126840s = "{}";
        } else {
            this.f126840s = str;
        }
    }

    public final List E3() {
        return Y3() ? ph5.c0.d(this.N, this.S, this.W, this.f126834p0) : ph5.c0.d(this.E);
    }

    public final String F3() {
        return this.f126836q;
    }

    public final int G3() {
        return this.f126830m;
    }

    public final String I3() {
        return this.f126832o;
    }

    public al2 J3() {
        if (Y3()) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            return K3(((FinderHomeUIC) d05.z.f207384a.a(activity).a(FinderHomeUIC.class)).C3());
        }
        al2 al2Var = new al2();
        al2Var.set(7, Integer.valueOf(this.f126828i));
        al2Var.set(5, Integer.valueOf(this.f126830m));
        al2Var.set(0, this.f126833p);
        al2Var.set(1, this.f126832o);
        al2Var.set(2, this.f126836q);
        al2Var.set(6, Long.valueOf(this.f126826g));
        al2Var.set(3, this.f126827h);
        al2Var.set(10, Integer.valueOf(this.f126844u));
        al2Var.set(8, Integer.valueOf(this.f126842t));
        al2Var.set(9, this.f126846v);
        String str = this.f126850x;
        if (str == null) {
            str = "";
        }
        al2Var.set(17, str);
        String str2 = this.f126848w;
        if (str2 == null) {
            str2 = "";
        }
        al2Var.set(11, str2);
        String str3 = this.f126853y;
        al2Var.set(12, str3 != null ? str3 : "");
        al2Var.set(14, Integer.valueOf(this.f126823d));
        al2Var.set(15, this.f126831n);
        al2Var.set(16, this.f126855z);
        al2Var.set(18, this.D);
        al2Var.set(4, Integer.valueOf(this.f126825f));
        al2Var.set(19, this.B);
        al2Var.set(20, Integer.valueOf(this.C));
        return al2Var;
    }

    public final al2 K3(int i16) {
        al2 al2Var = new al2();
        al2Var.set(7, Integer.valueOf(this.f126828i));
        al2Var.set(0, this.f126833p);
        al2Var.set(1, this.f126832o);
        al2Var.set(2, this.f126836q);
        al2Var.set(6, Long.valueOf(this.f126826g));
        al2Var.set(3, this.f126827h);
        al2Var.set(5, Integer.valueOf(((fk2.f3) bv4.n0.c(fk2.f3.class)).Jg(i16)));
        al2Var.set(10, Integer.valueOf(this.f126844u));
        al2Var.set(8, Integer.valueOf(this.f126842t));
        al2Var.set(9, this.f126846v);
        String str = this.f126850x;
        if (str == null) {
            str = "";
        }
        al2Var.set(17, str);
        String str2 = this.f126848w;
        if (str2 == null) {
            str2 = "";
        }
        al2Var.set(11, str2);
        String str3 = this.f126853y;
        al2Var.set(12, str3 != null ? str3 : "");
        al2Var.set(15, this.f126831n);
        al2Var.set(4, Integer.valueOf(this.f126825f));
        al2Var.set(19, this.B);
        return al2Var;
    }

    public h42.c L3(int i16) {
        return Y3() ? i16 == -1 ? O3(this.f126823d) : O3(i16) : this.E;
    }

    public final h42.n M3(int i16) {
        if (Y3()) {
            return i16 == -1 ? Q3(this.f126823d) : Q3(i16);
        }
        if (d4()) {
            return this.G;
        }
        if (e4()) {
            return this.I;
        }
        if (c4()) {
            return this.K;
        }
        return null;
    }

    public final fk2.o0 N3(int i16) {
        if (Y3()) {
            return i16 == -1 ? R3(this.f126823d) : R3(i16);
        }
        if (d4()) {
            return this.H;
        }
        if (e4()) {
            return this.f126822J;
        }
        if (this.f126824e == 5) {
            return this.M;
        }
        if (a4()) {
            return this.f126837q1;
        }
        if (c4()) {
            return this.L;
        }
        return null;
    }

    public final h42.c O3(int i16) {
        return i16 != 1 ? i16 != 35 ? i16 != 3 ? i16 != 4 ? this.E : this.W : this.N : this.f126834p0 : this.S;
    }

    public final g42.d P3(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderReporterUIC", "getHomeFeedEventSubscriber " + i16, null);
        return i16 != 1 ? i16 != 35 ? i16 != 3 ? i16 != 4 ? this.F : this.X : this.P : this.f126851x0 : this.T;
    }

    public final h42.n Q3(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderReporterUIC", "getHomeFlowEventSubscriber " + i16, null);
        return i16 != 1 ? i16 != 35 ? i16 != 3 ? i16 != 4 ? this.G : this.Y : this.Q : this.f126854y0 : this.U;
    }

    public final fk2.o0 R3(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderReporterUIC", "getHomeFlowReporter " + i16, null);
        return i16 != 1 ? i16 != 35 ? i16 != 3 ? i16 != 4 ? this.H : this.Z : this.R : this.f126829l1 : this.V;
    }

    public final h42.p S3() {
        if (a4()) {
            return this.f126835p1;
        }
        return null;
    }

    public final String T3() {
        return this.f126855z;
    }

    public List U3() {
        String userName;
        fk2.o0 o0VarN3 = N3(-1);
        LinkedList linkedList = new LinkedList();
        if (o0VarN3 instanceof fk2.a4) {
            fk2.a4 a4Var = (fk2.a4) o0VarN3;
            for (Map.Entry entry : a4Var.A.entrySet()) {
                hj0 hj0Var = new hj0();
                hj0Var.set(0, Long.valueOf(((fk2.d4) entry.getValue()).f230251a));
                FinderItem finderItem = ((fk2.d4) entry.getValue()).f230255c;
                if (finderItem == null || (userName = finderItem.getUserName()) == null) {
                    userName = "";
                }
                hj0Var.set(1, userName);
                hj0Var.set(2, ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(hj0Var.getLong(0), a4Var.f230518h.getInteger(5)));
                linkedList.add(hj0Var);
            }
        }
        return linkedList;
    }

    public final String V3() {
        return this.f126833p;
    }

    /* JADX WARN: Removed duplicated region for block: B:228:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0312  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void W3(int r17, int r18, di5.a r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1962
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.jz.W3(int, int, di5.a):void");
    }

    public final boolean Y3() {
        return this.f126824e == 1;
    }

    public final boolean a4() {
        return this.f126824e == 6;
    }

    public final boolean b4() {
        dc5.g gVar = (dc5.g) bv4.n0.c(dc5.g.class);
        Fragment fragment = getFragment();
        ((vf2.k) gVar).getClass();
        return fragment instanceof AbsNearByFragment;
    }

    public final boolean c4() {
        return this.f126824e == 7;
    }

    public final boolean d4() {
        return this.f126824e == 2;
    }

    public final boolean e4() {
        return this.f126824e == 3;
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void f2(int i16, int i17, int i18, int i19) {
    }

    public final void f4(long j16, String str) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderReporterUIC", "setEnterSourceInfo:" + j16 + "  finderUserName:" + str + '}', null);
        JSONObject jSONObject = new JSONObject();
        String strSa = ((fk2.f3) bv4.n0.c(fk2.f3.class)).sa(j16);
        this.f126826g = j16;
        jSONObject.put("feedid", strSa);
        jSONObject.put("finderusername", str == null ? "" : str);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        this.f126853y = string;
        fk2.a4 a4Var = this.H;
        al2 al2Var = a4Var != null ? a4Var.f230518h : null;
        if (al2Var != null) {
            al2Var.set(12, string);
        }
        fk2.r4 r4Var = this.f126822J;
        al2 al2Var2 = r4Var != null ? r4Var.f230518h : null;
        if (al2Var2 != null) {
            al2Var2.set(12, string);
        }
        getActivity().getIntent().putExtra("key_enter_source_info", this.f126853y);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f126848w)) {
            return;
        }
        String str2 = this.f126832o;
        String str3 = this.f126848w;
        FinderJointBusinessWithContextIDStruct finderJointBusinessWithContextIDStruct = new FinderJointBusinessWithContextIDStruct();
        if (str2 == null) {
            str2 = "";
        }
        finderJointBusinessWithContextIDStruct.f54162d = finderJointBusinessWithContextIDStruct.b("contextid", str2, true);
        finderJointBusinessWithContextIDStruct.f54163e = finderJointBusinessWithContextIDStruct.b("ReportExtraInfo", str3 != null ? wk5.i0.r(str3, ",", ";", false) : "", true);
        finderJointBusinessWithContextIDStruct.f54164f = finderJointBusinessWithContextIDStruct.b("EnterSourceFeedid", strSa, true);
        if (str == null) {
            str = "";
        }
        finderJointBusinessWithContextIDStruct.f54165g = finderJointBusinessWithContextIDStruct.b("EnterSourceUsername", str, true);
        finderJointBusinessWithContextIDStruct.k();
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void i(int i16, int i17, int i18, int i19) {
        int i26;
        fk2.o0 o0VarN3;
        fk2.f1 f1Var;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderReporterUIC", "onFragmentChange " + i19, null);
        this.f126830m = ((fk2.f3) bv4.n0.c(fk2.f3.class)).Jg(i19);
        this.f126823d = i19;
        if (i16 >= 0) {
            this.f126836q = f126821y1.a(i19);
        }
        al2 al2VarK3 = K3(i19);
        if (i19 == 1) {
            fk2.a4 a4Var = this.V;
            if (a4Var != null) {
                a4Var.y0(al2VarK3);
            }
        } else if (i19 == 35) {
            fk2.f1 f1Var2 = this.f126829l1;
            if (f1Var2 != null) {
                f1Var2.y0(al2VarK3);
            }
        } else if (i19 == 3) {
            fk2.o0 o0Var = this.R;
            if (o0Var != null) {
                o0Var.y0(al2VarK3);
            }
        } else if (i19 == 4 && (f1Var = this.Z) != null) {
            f1Var.y0(al2VarK3);
        }
        if (this.f126841s1) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            Bundle bundle = ((FinderHomeUIC) d05.z.f207384a.a(activity).a(FinderHomeUIC.class)).getActiveFragment().f121583s;
            i26 = bundle != null ? bundle.getInt("Source", 0) : 1;
        } else {
            this.f126841s1 = true;
            i26 = 6;
        }
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).hc(i18, i19, al2VarK3, i26);
        if (i18 <= 0 || (o0VarN3 = N3(i18)) == null || !(o0VarN3 instanceof fk2.a4)) {
            return;
        }
        ((fk2.a4) o0VarN3).R0(j42.j.a(ph5.c1.j(new oh5.l("feedActionType", 2), new oh5.l("toTab", Integer.valueOf(i19)), new oh5.l("fromTab", Integer.valueOf(i18)))), true);
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void l(boolean z16, int i16, FinderHomeTabFragment fragment) throws JSONException {
        kotlin.jvm.internal.o.g(fragment, "fragment");
        if (z16) {
            androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(dz0.w6.class).a(to2.l0.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            to2.l0 l0Var = (to2.l0) c1VarA;
            boolean z17 = this.f126839r1 && l0Var.E3() == fragment.f121580p;
            int i17 = !l0Var.F3(fragment.f121580p) ? 3 : 2;
            al2 al2VarK3 = K3(fragment.f121580p);
            int i18 = fragment.f121580p;
            com.tencent.mm.plugin.finder.extension.reddot.p9 p9Var = com.tencent.mm.plugin.finder.extension.reddot.q9.f100003a;
            if (i18 == 1) {
                fk2.q3 q3Var = this.U;
                if (q3Var != null) {
                    q3Var.f();
                }
                fk2.a4 a4Var = this.V;
                if (a4Var != null) {
                    a4Var.z0();
                }
                h42.n nVar = this.Q;
                if (nVar != null) {
                    nVar.e();
                }
                fk2.o0 o0Var = this.R;
                if (o0Var != null) {
                    o0Var.x0();
                }
                fk2.q3 q3Var2 = this.Y;
                if (q3Var2 != null) {
                    q3Var2.e();
                }
                fk2.f1 f1Var = this.Z;
                if (f1Var != null) {
                    f1Var.x0();
                }
                fk2.q3 q3Var3 = this.f126854y0;
                if (q3Var3 != null) {
                    q3Var3.e();
                }
                fk2.f1 f1Var2 = this.f126829l1;
                if (f1Var2 != null) {
                    f1Var2.x0();
                }
                p9Var.h(i17, al2VarK3, this.f126823d, z17);
            } else if (i18 == 35) {
                fk2.q3 q3Var4 = this.Y;
                if (q3Var4 != null) {
                    q3Var4.e();
                }
                fk2.f1 f1Var3 = this.Z;
                if (f1Var3 != null) {
                    f1Var3.x0();
                }
                fk2.q3 q3Var5 = this.U;
                if (q3Var5 != null) {
                    q3Var5.e();
                }
                fk2.a4 a4Var2 = this.V;
                if (a4Var2 != null) {
                    a4Var2.x0();
                }
                h42.n nVar2 = this.Q;
                if (nVar2 != null) {
                    nVar2.e();
                }
                fk2.o0 o0Var2 = this.R;
                if (o0Var2 != null) {
                    o0Var2.x0();
                }
                fk2.q3 q3Var6 = this.f126854y0;
                if (q3Var6 != null) {
                    q3Var6.f();
                }
                fk2.f1 f1Var4 = this.f126829l1;
                if (f1Var4 != null) {
                    f1Var4.z0();
                }
                p9Var.j(i17, al2VarK3, this.f126823d, z17);
            } else if (i18 == 3) {
                h42.n nVar3 = this.Q;
                if (nVar3 != null) {
                    nVar3.f();
                }
                fk2.o0 o0Var3 = this.R;
                if (o0Var3 != null) {
                    o0Var3.z0();
                }
                fk2.q3 q3Var7 = this.U;
                if (q3Var7 != null) {
                    q3Var7.e();
                }
                fk2.a4 a4Var3 = this.V;
                if (a4Var3 != null) {
                    a4Var3.x0();
                }
                fk2.q3 q3Var8 = this.Y;
                if (q3Var8 != null) {
                    q3Var8.e();
                }
                fk2.f1 f1Var5 = this.Z;
                if (f1Var5 != null) {
                    f1Var5.x0();
                }
                fk2.q3 q3Var9 = this.f126854y0;
                if (q3Var9 != null) {
                    q3Var9.e();
                }
                fk2.f1 f1Var6 = this.f126829l1;
                if (f1Var6 != null) {
                    f1Var6.x0();
                }
                p9Var.g(i17, al2VarK3, this.f126823d, z17);
            } else if (i18 == 4) {
                fk2.q3 q3Var10 = this.Y;
                if (q3Var10 != null) {
                    q3Var10.f();
                }
                fk2.f1 f1Var7 = this.Z;
                if (f1Var7 != null) {
                    f1Var7.z0();
                }
                fk2.q3 q3Var11 = this.U;
                if (q3Var11 != null) {
                    q3Var11.e();
                }
                fk2.a4 a4Var4 = this.V;
                if (a4Var4 != null) {
                    a4Var4.x0();
                }
                h42.n nVar4 = this.Q;
                if (nVar4 != null) {
                    nVar4.e();
                }
                fk2.o0 o0Var4 = this.R;
                if (o0Var4 != null) {
                    o0Var4.x0();
                }
                fk2.q3 q3Var12 = this.f126854y0;
                if (q3Var12 != null) {
                    q3Var12.e();
                }
                fk2.f1 f1Var8 = this.f126829l1;
                if (f1Var8 != null) {
                    f1Var8.x0();
                }
                p9Var.j(i17, al2VarK3, this.f126823d, z17);
            }
            this.f126839r1 = false;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 19999) {
            al2 al2VarK3 = K3(this.f126823d);
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ((fk2.f3) mVarC).hc(2, this.f126823d, al2VarK3, 0);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        fk2.l0 l0Var;
        int i16;
        super.onCreateAfter(bundle);
        boolean z16 = getActivity() instanceof FinderHomeUI;
        fk2.l0 l0Var2 = fk2.o0.f230513q;
        if (z16) {
            fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
            String str = this.f126832o;
            if (str == null) {
                str = "";
            }
            f3Var.Fd(str, "OnCreate");
            al2 al2VarJ3 = J3();
            String string = l0Var2.a(8, String.valueOf(getActivity().getIntent().getIntExtra("FROM_SCENE_KEY", 2))).toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            l0Var = l0Var2;
            fk2.l0.b(l0Var2, al2VarJ3, 0L, 8, string, 0L, null, null, null, 240, null);
        } else {
            l0Var = l0Var2;
        }
        if (getActivity() instanceof FinderShareFeedRelUI) {
            al2 al2VarJ32 = J3();
            fk2.l0 l0Var3 = l0Var;
            String string2 = l0Var3.a(8, String.valueOf(getActivity().getIntent().getIntExtra("FROM_SCENE_KEY", 1))).toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            i16 = 1;
            fk2.l0.b(l0Var3, al2VarJ32, 0L, 8, string2, 0L, null, null, null, 240, null);
        } else {
            i16 = 1;
        }
        sf2.c3.f355288d.k();
        this.f126852x1.sendEmptyMessage(i16);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) throws JSONException {
        super.onCreateBefore(bundle);
        String strE = np2.c.e(getContext());
        kotlin.jvm.internal.o.g(strE, "<set-?>");
        this.D = strE;
        Fragment fragment = getFragment();
        if (!(b4() || (getFragment() instanceof FinderActivityFragment) || (getFragment() instanceof FinderReportFragment) || (getFragment() instanceof FinderHomeTabFragment))) {
            fragment = null;
        }
        if (fragment == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderReporterUIC", "onCreateBefore activity:" + getActivity(), null);
            AppCompatActivity activity = getActivity() instanceof MMFinderUI ? getActivity() : null;
            if (activity != null) {
                MMFinderUI mMFinderUI = (MMFinderUI) activity;
                X3(this, mMFinderUI.getA(), mMFinderUI.P6(), null, 4, null);
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderReporterUIC", "onCreateBefore fragment:" + getFragment(), null);
        if (b4()) {
            dc5.g gVar = (dc5.g) bv4.n0.c(dc5.g.class);
            Fragment fragment2 = getFragment();
            ((vf2.k) gVar).getClass();
            int f114601s = fragment2 instanceof AbsNearByFragment ? ((AbsNearByFragment) fragment2).getF114601s() : 0;
            dc5.g gVar2 = (dc5.g) bv4.n0.c(dc5.g.class);
            Fragment fragment3 = getFragment();
            ((vf2.k) gVar2).getClass();
            X3(this, f114601s, fragment3 instanceof AbsNearByFragment ? ((AbsNearByFragment) fragment3).c0() : 0, null, 4, null);
            return;
        }
        if (getFragment() instanceof FinderActivityFragment) {
            X3(this, ((FinderActivityFragment) fragment).getF114601s(), 3, null, 4, null);
            return;
        }
        if (getFragment() instanceof FinderReportFragment) {
            FinderReportFragment finderReportFragment = (FinderReportFragment) fragment;
            X3(this, finderReportFragment.getF114601s(), finderReportFragment.Y(), null, 4, null);
        } else if (getFragment() instanceof FinderHomeTabFragment) {
            FinderHomeTabFragment finderHomeTabFragment = (FinderHomeTabFragment) fragment;
            if (finderHomeTabFragment.c0() != 0) {
                X3(this, finderHomeTabFragment.getF114601s(), finderHomeTabFragment.c0(), null, 4, null);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        fk2.o0 o0VarN3 = N3(-1);
        fk2.d4 d4Var = this.f126849w1;
        if (o0VarN3 != null && d4Var != null && (o0VarN3 instanceof fk2.a4)) {
            if (getActivity() instanceof FinderHomeUI) {
                ((fk2.a4) o0VarN3).Q0(d4Var, j42.j.a(ph5.b1.d(new oh5.l("feedActionType", 5))), true);
            } else {
                ((fk2.a4) o0VarN3).Q0(d4Var, j42.j.a(ph5.b1.d(new oh5.l("feedActionType", 58))), true);
            }
        }
        this.f126849w1 = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onFinished() {
        super.onFinished();
        fk2.o0 o0VarN3 = N3(-1);
        fk2.a4 a4Var = o0VarN3 instanceof fk2.a4 ? (fk2.a4) o0VarN3 : null;
        this.f126849w1 = a4Var != null ? a4Var.f230209y : null;
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void onPageScrollStateChanged(int i16) {
        if (i16 == 0) {
            this.f126843t1 = false;
        } else {
            if (i16 != 1) {
                return;
            }
            this.f126843t1 = true;
        }
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void onPageScrolled(int i16, float f16, int i17) {
        if (this.f126843t1) {
            this.f126841s1 = false;
            this.f126843t1 = false;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        if (Y3()) {
            int i16 = this.f126823d;
            if (i16 == 1) {
                fk2.q3 q3Var = this.U;
                if (q3Var != null) {
                    q3Var.e();
                }
                fk2.a4 a4Var = this.V;
                if (a4Var != null) {
                    a4Var.x0();
                }
            } else if (i16 == 35) {
                fk2.q3 q3Var2 = this.f126854y0;
                if (q3Var2 != null) {
                    q3Var2.e();
                }
                fk2.f1 f1Var = this.f126829l1;
                if (f1Var != null) {
                    f1Var.x0();
                }
            } else if (i16 == 3) {
                h42.n nVar = this.Q;
                if (nVar != null) {
                    nVar.e();
                }
                fk2.o0 o0Var = this.R;
                if (o0Var != null) {
                    o0Var.x0();
                }
            } else if (i16 == 4) {
                fk2.q3 q3Var3 = this.Y;
                if (q3Var3 != null) {
                    q3Var3.e();
                }
                fk2.f1 f1Var2 = this.Z;
                if (f1Var2 != null) {
                    f1Var2.x0();
                }
            }
        } else if (d4()) {
            fk2.q3 q3Var4 = this.G;
            if (q3Var4 != null) {
                q3Var4.e();
            }
            fk2.a4 a4Var2 = this.H;
            if (a4Var2 != null) {
                a4Var2.x0();
            }
        } else if (e4()) {
            fk2.r1 r1Var = this.I;
            if (r1Var != null) {
                r1Var.e();
            }
            fk2.r4 r4Var = this.f126822J;
            if (r4Var != null) {
                r4Var.x0();
            }
        } else {
            if (this.f126824e == 5) {
                fk2.d5 d5Var = this.M;
                if (d5Var != null) {
                    d5Var.f230523p = false;
                }
            } else if (a4()) {
                h42.p pVar = this.f126835p1;
                if (pVar != null) {
                    com.tencent.mm.sdk.platformtools.x3.l(pVar.f258956c);
                    BaseFinderFeed baseFinderFeed = pVar.f258957d;
                    if (baseFinderFeed != null) {
                        h42.r rVar = new h42.r(4);
                        rVar.f258962e = baseFinderFeed;
                        rVar.f258964g = pVar.f258955b;
                        rVar.f258963f = baseFinderFeed.getItemId();
                        pVar.f258955b = baseFinderFeed.getItemId();
                        pVar.a(rVar);
                    }
                    pVar.f258955b = -1L;
                }
                fk2.x0 x0Var = this.f126837q1;
                if (x0Var != null) {
                    x0Var.x0();
                }
            } else if (c4()) {
                fk2.n2 n2Var = this.K;
                if (n2Var != null) {
                    n2Var.e();
                }
                fk2.m2 m2Var = this.L;
                if (m2Var != null) {
                    m2Var.x0();
                }
            }
        }
        Iterator it = this.f126847v1.iterator();
        while (it.hasNext()) {
            WxRecyclerAdapter wxRecyclerAdapter = (WxRecyclerAdapter) ((WeakReference) it.next()).get();
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.v0();
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onPreDestroyed() {
        super.onPreDestroyed();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderReporterUIC", "onPreDestroyed", null);
        boolean z16 = getActivity() instanceof FinderHomeUI;
        fk2.l0 l0Var = fk2.o0.f230513q;
        if (z16) {
            fk2.l0.b(l0Var, J3(), 0L, 9, "1", 0L, null, null, null, 240, null);
            fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
            String str = this.f126832o;
            if (str == null) {
                str = "";
            }
            f3Var.Fd(str, "Exit");
        }
        if (getActivity() instanceof FinderShareFeedRelUI) {
            fk2.l0.b(l0Var, J3(), 0L, 9, "1", 0L, null, null, null, 240, null);
        }
        h42.c cVar = this.E;
        if (cVar != null) {
            cVar.c();
        }
        h42.c cVar2 = this.N;
        if (cVar2 != null) {
            cVar2.c();
        }
        h42.c cVar3 = this.S;
        if (cVar3 != null) {
            cVar3.c();
        }
        h42.c cVar4 = this.W;
        if (cVar4 != null) {
            cVar4.c();
        }
        h42.c cVar5 = this.f126834p0;
        if (cVar5 != null) {
            cVar5.c();
        }
        h42.p pVar = this.f126835p1;
        if (pVar != null) {
            pVar.f258957d = null;
        }
        com.tencent.mm.sdk.platformtools.x3.i(hz.f126598d, 1000L);
        iz izVar = this.f126852x1;
        izVar.removeCallbacksAndMessages(null);
        izVar.sendEmptyMessage(2);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() throws JSONException {
        if (this.f126845u1) {
            this.f126845u1 = false;
            return;
        }
        if (Y3()) {
            al2 al2VarK3 = K3(this.f126823d);
            int i16 = this.f126823d;
            if (i16 == 1) {
                fk2.a4 a4Var = this.V;
                if (a4Var != null) {
                    a4Var.y0(al2VarK3);
                }
                fk2.q3 q3Var = this.U;
                if (q3Var != null) {
                    q3Var.f();
                }
                fk2.a4 a4Var2 = this.V;
                if (a4Var2 != null) {
                    a4Var2.z0();
                }
            } else if (i16 == 35) {
                fk2.f1 f1Var = this.f126829l1;
                if (f1Var != null) {
                    f1Var.y0(al2VarK3);
                }
                fk2.q3 q3Var2 = this.f126854y0;
                if (q3Var2 != null) {
                    q3Var2.f();
                }
                fk2.f1 f1Var2 = this.f126829l1;
                if (f1Var2 != null) {
                    f1Var2.z0();
                }
            } else if (i16 == 3) {
                fk2.o0 o0Var = this.R;
                if (o0Var != null) {
                    o0Var.y0(al2VarK3);
                }
                h42.n nVar = this.Q;
                if (nVar != null) {
                    nVar.f();
                }
                fk2.o0 o0Var2 = this.R;
                if (o0Var2 != null) {
                    o0Var2.z0();
                }
            } else if (i16 == 4) {
                fk2.f1 f1Var3 = this.Z;
                if (f1Var3 != null) {
                    f1Var3.y0(al2VarK3);
                }
                fk2.q3 q3Var3 = this.Y;
                if (q3Var3 != null) {
                    q3Var3.f();
                }
                fk2.f1 f1Var4 = this.Z;
                if (f1Var4 != null) {
                    f1Var4.z0();
                }
            }
            com.tencent.mm.plugin.finder.extension.reddot.p9 p9Var = com.tencent.mm.plugin.finder.extension.reddot.q9.f100003a;
            p9Var.h(1, J3(), this.f126823d, false);
            p9Var.g(1, J3(), this.f126823d, false);
            p9Var.j(1, J3(), this.f126823d, false);
            p9Var.i(1, J3());
            p9Var.k(1, J3(), "");
        } else if (d4()) {
            fk2.q3 q3Var4 = this.G;
            if (q3Var4 != null) {
                q3Var4.f();
            }
            fk2.a4 a4Var3 = this.H;
            if (a4Var3 != null) {
                a4Var3.z0();
            }
        } else if (e4()) {
            fk2.r1 r1Var = this.I;
            if (r1Var != null) {
                r1Var.f();
            }
            fk2.r4 r4Var = this.f126822J;
            if (r4Var != null) {
                r4Var.f230523p = true;
            }
        } else {
            if (this.f126824e == 5) {
                fk2.d5 d5Var = this.M;
                if (d5Var != null) {
                    d5Var.f230523p = true;
                }
            } else if (a4()) {
                h42.p pVar = this.f126835p1;
                if (pVar != null) {
                    com.tencent.mm.sdk.platformtools.x3.i(pVar.f258956c, 200L);
                    BaseFinderFeed baseFinderFeed = pVar.f258957d;
                    if (baseFinderFeed != null) {
                        h42.r rVar = new h42.r(3);
                        rVar.f258962e = baseFinderFeed;
                        rVar.f258964g = pVar.f258955b;
                        rVar.f258963f = baseFinderFeed.getItemId();
                        pVar.f258955b = baseFinderFeed.getItemId();
                        pVar.a(rVar);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalVideoSubscriber", "onVisible currentFeed=" + pVar.f258957d + '!', null);
                }
                fk2.x0 x0Var = this.f126837q1;
                if (x0Var != null) {
                    x0Var.f230523p = true;
                }
            } else if (c4()) {
                fk2.n2 n2Var = this.K;
                if (n2Var != null) {
                    n2Var.f();
                }
                fk2.m2 m2Var = this.L;
                if (m2Var != null) {
                    m2Var.z0();
                }
            }
        }
        Iterator it = this.f126847v1.iterator();
        while (it.hasNext()) {
            WxRecyclerAdapter wxRecyclerAdapter = (WxRecyclerAdapter) ((WeakReference) it.next()).get();
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.w0();
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() {
        super.onUserVisibleFocused();
        if (e4()) {
            fk2.r1 r1Var = this.I;
            if (r1Var != null) {
                r1Var.f();
            }
            fk2.r4 r4Var = this.f126822J;
            if (r4Var != null) {
                r4Var.f230523p = true;
                return;
            }
            return;
        }
        if (c4()) {
            fk2.n2 n2Var = this.K;
            if (n2Var != null) {
                n2Var.f();
            }
            fk2.m2 m2Var = this.L;
            if (m2Var != null) {
                m2Var.z0();
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleUnFocused() {
        super.onUserVisibleUnFocused();
        if (e4()) {
            fk2.r1 r1Var = this.I;
            if (r1Var != null) {
                r1Var.e();
            }
            fk2.r4 r4Var = this.f126822J;
            if (r4Var != null) {
                r4Var.x0();
                return;
            }
            return;
        }
        if (c4()) {
            fk2.n2 n2Var = this.K;
            if (n2Var != null) {
                n2Var.e();
            }
            fk2.m2 m2Var = this.L;
            if (m2Var != null) {
                m2Var.x0();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f126831n = "";
        this.f126840s = "{}";
        this.f126846v = "";
        this.f126848w = "";
        this.f126850x = "";
        this.f126853y = "";
        this.f126855z = "";
        this.A = -1;
        this.B = "";
        this.D = "";
        this.f126839r1 = true;
        this.f126841s1 = true;
        this.f126845u1 = true;
        this.f126847v1 = new LinkedList();
        this.f126852x1 = new iz(this, "FinderReporterThread");
    }
}
