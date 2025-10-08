package y62;

import android.animation.ObjectAnimator;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.DiffMutableLiveData;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.mp3;
import wq4.rx3;

/* loaded from: classes3.dex */
public final class j7 extends d72.b implements d72.e, v52.e5 {
    public View A;
    public View B;
    public View C;
    public TextView D;
    public TextView E;
    public TextView F;
    public TextView G;
    public MMPAGView H;
    public View I;

    /* renamed from: J */
    public ImageView f430968J;
    public View K;
    public TextView L;
    public TextView M;
    public View N;
    public TextView P;
    public TextView Q;
    public View R;
    public View S;
    public WeImageView T;
    public View U;
    public ViewGroup V;
    public ViewGroup W;
    public kotlinx.coroutines.q2 X;
    public kotlinx.coroutines.q2 Y;
    public kotlinx.coroutines.q2 Z;

    /* renamed from: l1 */
    public long f430969l1;

    /* renamed from: m */
    public final String f430970m;

    /* renamed from: n */
    public final String f430971n;

    /* renamed from: o */
    public View f430972o;

    /* renamed from: p */
    public TextView f430973p;

    /* renamed from: p0 */
    public ObjectAnimator f430974p0;

    /* renamed from: p1 */
    public final String f430975p1;

    /* renamed from: q */
    public TextView f430976q;

    /* renamed from: q1 */
    public final String f430977q1;

    /* renamed from: r */
    public ScrollView f430978r;

    /* renamed from: r1 */
    public d72.c0 f430979r1;

    /* renamed from: s */
    public rx3 f430980s;

    /* renamed from: s1 */
    public final oh5.g f430981s1;

    /* renamed from: t */
    public final int f430982t;

    /* renamed from: t1 */
    public final oh5.g f430983t1;

    /* renamed from: u */
    public final long f430984u;

    /* renamed from: u1 */
    public y5 f430985u1;

    /* renamed from: v */
    public final long f430986v;

    /* renamed from: v1 */
    public final oh5.g f430987v1;

    /* renamed from: w */
    public final oh5.g f430988w;

    /* renamed from: w1 */
    public final oh5.g f430989w1;

    /* renamed from: x */
    public final oh5.g f430990x;

    /* renamed from: x0 */
    public final int f430991x0;

    /* renamed from: x1 */
    public final String f430992x1;

    /* renamed from: y */
    public final oh5.g f430993y;

    /* renamed from: y0 */
    public final long f430994y0;

    /* renamed from: z */
    public final oh5.g f430995z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j7(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f430970m = "GiftFundingCardController";
        this.f430971n = "assets://finder_live_gift_single_click_crowfunding.pag";
        this.f430982t = 30;
        this.f430984u = 5000L;
        this.f430986v = 1500L;
        this.f430988w = oh5.h.a(new w5(this));
        this.f430990x = oh5.h.a(new v5(this));
        this.f430993y = oh5.h.a(s5.f431678d);
        this.f430995z = oh5.h.a(new t5(this));
        this.f430991x0 = 1;
        long jLongValue = ((Number) x52.nl.f420402a.i().p()).longValue() * 1000;
        this.f430994y0 = jLongValue;
        this.f430969l1 = jLongValue;
        this.f430975p1 = "{$@";
        this.f430977q1 = "@$}";
        this.f430981s1 = oh5.h.a(new f7(this));
        this.f430983t1 = oh5.h.a(new a6(this));
        this.f430985u1 = y5.f432236m;
        this.f430987v1 = oh5.h.a(u5.f431882d);
        this.f430989w1 = oh5.h.a(x5.f432134d);
        this.f430992x1 = " ";
    }

    public static final void N3(j7 j7Var, String str) {
        LinkedList list;
        mp3 mp3Var;
        rx3 rx3Var = j7Var.f430980s;
        if (rx3Var == null || (list = rx3Var.getList(2)) == null || (mp3Var = (mp3) ph5.n0.X(list)) == null) {
            return;
        }
        boolean z16 = mp3Var.getInteger(2) >= mp3Var.getInteger(1);
        com.tencent.mm.sdk.platformtools.m2.j(j7Var.f430970m, "[" + str + "] after send funding gift, curSize:" + mp3Var.getInteger(2) + ", maxSize:" + mp3Var.getInteger(1) + ", status:" + j7Var.f430985u1, null);
        if (z16) {
            y5 y5Var = y5.f432236m;
            y5 y5Var2 = y5.f432233g;
            if (ph5.z.E(new y5[]{y5Var, y5Var2, y5.f432235i, y5.f432234h}, j7Var.f430985u1)) {
                return;
            }
            j7Var.a4(y5Var2);
        }
    }

    public static final int O3(j7 j7Var) {
        return ((Number) ((oh5.n) j7Var.f430989w1).getValue()).intValue();
    }

    @Override // v52.e5
    public void C0() {
        LiveMutableData liveMutableData;
        View view;
        StringBuilder sb6 = new StringBuilder("[notify2Gone] begin hashCode = ");
        View view2 = this.f430972o;
        sb6.append(view2 != null ? Integer.valueOf(view2.hashCode()) : null);
        sb6.append(", visibleBarrier = ");
        sb6.append(this.f430979r1);
        sb6.append(", visibleBarrier-View = ");
        d72.c0 c0Var = this.f430979r1;
        sb6.append((c0Var == null || (view = c0Var.f208507a) == null) ? null : Integer.valueOf(view.hashCode()));
        sb6.append(", isBarrierOn = ");
        d72.c0 c0Var2 = this.f430979r1;
        sb6.append(c0Var2 != null ? Boolean.valueOf(c0Var2.f208511e) : null);
        String string = sb6.toString();
        String str = this.f430970m;
        com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
        r7 r7Var = (r7) controller(r7.class);
        if (r7Var != null && (liveMutableData = r7Var.A) != null) {
            liveMutableData.postValue(Boolean.FALSE);
        }
        d72.c0 c0Var3 = this.f430979r1;
        if (c0Var3 != null) {
            c0Var3.c(8);
        }
        StringBuilder sb7 = new StringBuilder("[notify2Gone] end hashCode = ");
        View view3 = this.f430972o;
        sb7.append(view3 != null ? Integer.valueOf(view3.hashCode()) : null);
        sb7.append(", visible = ");
        View view4 = this.f430972o;
        sb7.append(view4 != null ? Integer.valueOf(view4.getVisibility()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
    }

    @Override // v52.e5
    public void F2() throws JSONException {
        LiveMutableData liveMutableData;
        r7 r7Var = (r7) controller(r7.class);
        if (r7Var != null && (liveMutableData = r7Var.A) != null) {
            liveMutableData.postValue(Boolean.TRUE);
        }
        StringBuilder sb6 = new StringBuilder("[notify2Visible] hashCode = ");
        View view = this.f430972o;
        sb6.append(view != null ? Integer.valueOf(view.hashCode()) : null);
        String string = sb6.toString();
        String str = this.f430970m;
        com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
        d72.c0 c0Var = this.f430979r1;
        if (c0Var != null) {
            c0Var.c(0);
        }
        StringBuilder sb7 = new StringBuilder("[notify2Visible] end hashCode = ");
        View view2 = this.f430972o;
        sb7.append(view2 != null ? Integer.valueOf(view2.hashCode()) : null);
        sb7.append(", visible = ");
        View view3 = this.f430972o;
        sb7.append(view3 != null ? Integer.valueOf(view3.getVisibility()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
        X3(1);
        if (((zd2.v0) business(zd2.v0.class)).f444163i3 <= 0) {
            ld2.u.i(this, th5.m.f364638d, kotlinx.coroutines.z0.DEFAULT, new r6(this, null));
        }
        if (this.f430985u1 == y5.f432231e) {
            kotlinx.coroutines.q2 q2Var = this.Y;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            a4(y5.f432230d);
        }
    }

    public final void P3() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f430970m, "[closedOnAnimFinish]", null);
        r7 r7Var = (r7) controller(r7.class);
        if (r7Var != null) {
            rx3 rx3Var = this.f430980s;
            String string = rx3Var != null ? rx3Var.getString(5) : null;
            if (!(string == null || string.length() == 0)) {
                LinkedList linkedList = r7Var.f431611w;
                if (!linkedList.contains(string)) {
                    linkedList.add(string);
                }
            }
        }
        a4(y5.f432235i);
    }

    public final int Q3() {
        return ((Number) ((oh5.n) this.f430995z).getValue()).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final oh5.l R3() {
        /*
            r5 = this;
            y62.y5 r0 = r5.f430985u1
            wq4.rx3 r1 = r5.f430980s
            r2 = 0
            if (r1 == 0) goto L16
            if (r1 == 0) goto L13
            r3 = 8
            boolean r1 = r1.getBoolean(r3)
            r3 = 1
            if (r1 != r3) goto L13
            goto L14
        L13:
            r3 = r2
        L14:
            if (r3 == 0) goto L18
        L16:
            y62.y5 r0 = y62.y5.f432236m
        L18:
            wq4.rx3 r1 = r5.f430980s
            if (r1 == 0) goto L2f
            r3 = 2
            java.util.LinkedList r1 = r1.getList(r3)
            if (r1 == 0) goto L2f
            java.lang.Object r1 = ph5.n0.X(r1)
            wq4.mp3 r1 = (wq4.mp3) r1
            if (r1 == 0) goto L2f
            int r2 = r1.getInteger(r3)
        L2f:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "[getCardStatus] status="
            r1.<init>(r3)
            r1.append(r0)
            java.lang.String r3 = ", curProgress="
            r1.append(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r3 = 0
            java.lang.String r4 = r5.f430970m
            com.tencent.mm.sdk.platformtools.m2.j(r4, r1, r3)
            oh5.l r1 = new oh5.l
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.<init>(r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.j7.R3():oh5.l");
    }

    public final int S3(rx3 rx3Var) {
        int i16;
        if (rx3Var == null) {
            return 0;
        }
        int iE = nt0.kc.e();
        int integer = rx3Var.getInteger(0);
        int integer2 = rx3Var.getInteger(1);
        com.tencent.mm.sdk.platformtools.m2.j(this.f430970m, "[getRestTime] curTime=" + iE + ", startTime=" + integer + ", endTime=" + integer2, null);
        if (iE < integer) {
            i16 = integer2 - integer;
            if (i16 < 0) {
                return 0;
            }
        } else if (iE > integer2 || (i16 = integer2 - iE) < 0) {
            return 0;
        }
        return i16;
    }

    public final View T3() {
        LinkedList list;
        mp3 mp3Var;
        LinkedList list2;
        mp3 mp3Var2;
        View view = this.C;
        rx3 rx3Var = this.f430980s;
        boolean z16 = true;
        if (!((rx3Var == null || (list2 = rx3Var.getList(2)) == null || (mp3Var2 = (mp3) ph5.n0.X(list2)) == null || mp3Var2.getInteger(3) != 0) ? false : true)) {
            rx3 rx3Var2 = this.f430980s;
            if (!((rx3Var2 == null || (list = rx3Var2.getList(2)) == null || (mp3Var = (mp3) ph5.n0.X(list)) == null || mp3Var.getInteger(3) != 1) ? false : true)) {
                z16 = false;
            }
        }
        if (z16) {
            return view;
        }
        return null;
    }

    public final String U3(int i16, int i17) {
        String strValueOf;
        String strValueOf2;
        int i18 = i16 - i17;
        if (i18 <= this.f430982t) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(i18);
            sb6.append('S');
            return sb6.toString();
        }
        int i19 = i18 / 60;
        if (i19 > 10) {
            strValueOf = String.valueOf(i19);
        } else {
            strValueOf = "0" + i19;
        }
        int i26 = i18 - (i19 * 60);
        if (i26 < 0) {
            i26 = 0;
        }
        if (i26 > 10) {
            strValueOf2 = String.valueOf(i26);
        } else {
            strValueOf2 = "0" + i26;
        }
        return strValueOf + ':' + strValueOf2;
    }

    public final boolean V3(rx3 rx3Var) {
        rx3 rx3Var2 = this.f430980s;
        return kotlin.jvm.internal.o.b(rx3Var2 != null ? rx3Var2.getString(5) : null, rx3Var != null ? rx3Var.getString(5) : null) && this.f430985u1 == y5.f432236m;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void W3(boolean r27) {
        /*
            Method dump skipped, instructions count: 695
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.j7.W3(boolean):void");
    }

    public final void X3(int i16) throws JSONException {
        mp3 mp3Var;
        if (md2.k4.f304092a.A1()) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.q3 q3Var = yc2.q3.U1;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        rx3 rx3Var = this.f430980s;
        if (rx3Var != null) {
            jSONObject.put("task_id", rx3Var.getString(5));
            LinkedList list = rx3Var.getList(2);
            if (list != null && (mp3Var = (mp3) ph5.n0.X(list)) != null) {
                jSONObject.put("gift_id", mp3Var.getString(0));
            }
        }
        yc2.p0.Ma(p0Var, q3Var, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void Y3() {
        kotlinx.coroutines.q2 q2Var = this.X;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        kotlinx.coroutines.q2 q2Var2 = this.Y;
        if (q2Var2 != null) {
            kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
        }
        kotlinx.coroutines.q2 q2Var3 = this.Z;
        if (q2Var3 != null) {
            kotlinx.coroutines.o2.a(q2Var3, null, 1, null);
        }
        ObjectAnimator objectAnimator = this.f430974p0;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        ObjectAnimator objectAnimator2 = this.f430974p0;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        this.f430974p0 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:416:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x06cd  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x07a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a4(y62.y5 r29) {
        /*
            Method dump skipped, instructions count: 2318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.j7.a4(y62.y5):void");
    }

    public final void b4(TextView textView, String str, long j16, boolean z16) {
        int I = wk5.n0.I(str, this.f430975p1, 0, false, 6, null);
        int I2 = wk5.n0.I(str, this.f430977q1, 0, false, 6, null);
        if (I2 > I) {
            if (I >= 0 && I < str.length()) {
                if (I2 >= 0 && I2 < str.length()) {
                    String strSubstring = str.substring(this.f430975p1.length() + I, I2);
                    kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                    z52.h hVar = (z52.h) qb2.w6.f335066d.get(strSubstring);
                    String strV0 = hVar != null ? hVar.V0() : null;
                    textView.setText(str);
                    if (strV0 != null) {
                        String str2 = strV0.length() > 0 ? strV0 : null;
                        if (str2 != null) {
                            SpannableString spannableString = new SpannableString(str);
                            gj0.c cVarA = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).a(new oe2.z3(str2, f40.f119622f));
                            cVarA.f247285d = new h7(this, spannableString, I, I2, textView, j16, z16);
                            cVarA.f();
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
        textView.setText(str);
        TextView textView2 = this.E;
        if (textView2 != null) {
            textView2.invalidate();
            textView2.post(new g6(textView2, this, j16, z16));
        }
    }

    public final void c4() {
        View view = this.C;
        com.tencent.mm.plugin.finder.live.plugin.i iVarE3 = E3(com.tencent.mm.plugin.finder.live.plugin.no.class);
        if (view == null || iVarE3 == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f430970m, "[unRegisterSendAgainBtnView]", null);
        ld2.p pVar = ((com.tencent.mm.plugin.finder.live.plugin.no) iVarE3).K;
        if (pVar != null) {
            pVar.d(view);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup view) {
        LiveMutableData liveMutableData;
        DiffMutableLiveData diffMutableLiveData;
        DiffMutableLiveData diffMutableLiveData2;
        kotlin.jvm.internal.o.g(view, "view");
        super.onViewMount(view);
        r7 r7Var = (r7) controller(r7.class);
        if (r7Var != null && (diffMutableLiveData2 = r7Var.f431612x) != null) {
            com.tencent.mm.plugin.finder.live.view.kc kcVar = this.f208501e;
            kotlin.jvm.internal.o.e(kcVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderBaseLivePluginLayout");
            diffMutableLiveData2.observe((com.tencent.mm.plugin.finder.live.view.k0) kcVar, new z6(this));
        }
        r7 r7Var2 = (r7) controller(r7.class);
        if (r7Var2 != null && (diffMutableLiveData = r7Var2.f431613y) != null) {
            diffMutableLiveData.f105769d = true;
            com.tencent.mm.plugin.finder.live.view.kc kcVar2 = this.f208501e;
            kotlin.jvm.internal.o.e(kcVar2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderBaseLivePluginLayout");
            diffMutableLiveData.observe((com.tencent.mm.plugin.finder.live.view.k0) kcVar2, new a7(this));
        }
        LiveMutableData liveMutableData2 = ((zd2.v0) business(zd2.v0.class)).f444168j3;
        liveMutableData2.f105769d = true;
        com.tencent.mm.plugin.finder.live.view.kc kcVar3 = this.f208501e;
        kotlin.jvm.internal.o.e(kcVar3, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderBaseLivePluginLayout");
        liveMutableData2.observe((com.tencent.mm.plugin.finder.live.view.k0) kcVar3, new b7(this));
        h62.t tVar = (h62.t) business(h62.t.class);
        if (tVar != null && (liveMutableData = tVar.f259308p) != null) {
            liveMutableData.f105769d = true;
            com.tencent.mm.plugin.finder.live.view.kc kcVar4 = this.f208501e;
            kotlin.jvm.internal.o.e(kcVar4, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderBaseLivePluginLayout");
            liveMutableData.observe((com.tencent.mm.plugin.finder.live.view.k0) kcVar4, new c7(this));
        }
        LiveMutableData liveMutableData3 = ((h62.h) business(h62.h.class)).f259271f;
        liveMutableData3.f105769d = true;
        com.tencent.mm.plugin.finder.live.view.kc kcVar5 = this.f208501e;
        kotlin.jvm.internal.o.e(kcVar5, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderBaseLivePluginLayout");
        liveMutableData3.observe((com.tencent.mm.plugin.finder.live.view.k0) kcVar5, new d7(this));
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        com.tencent.mm.sdk.platformtools.m2.j(this.f430970m, "[resetAllView]", null);
        this.f430972o = null;
        this.f430973p = null;
        this.f430976q = null;
        this.A = null;
        this.B = null;
        this.C = null;
        this.D = null;
        this.E = null;
        this.F = null;
        this.G = null;
        this.H = null;
        this.I = null;
        this.f430968J = null;
        this.K = null;
        this.L = null;
        this.M = null;
        this.N = null;
        this.P = null;
        this.Q = null;
        this.R = null;
        this.S = null;
        this.T = null;
        this.U = null;
        this.V = null;
        this.W = null;
        this.f430978r = null;
        this.f430979r1 = null;
        kotlinx.coroutines.q2 q2Var = this.X;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f430980s = null;
        a4(y5.f432236m);
        c4();
    }

    @Override // v52.e5
    public int priority() {
        return 1;
    }

    @Override // v52.e5
    public String y() {
        return this.f430970m;
    }
}
