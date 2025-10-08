package gb2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import ba2.s1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWithoutAffinityUI;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import ei0.v0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;
import md2.k4;
import oe2.m1;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import oh5.f0;
import org.json.JSONException;
import pp2.f5;
import qb2.h4;
import qb2.vc;
import qb2.w6;
import tw4.t4;
import tw4.u7;
import wa2.k0;
import wa2.l0;
import wa2.m0;
import wa2.o0;
import wq4.ku1;
import yc2.a4;
import yc2.h0;
import yc2.p0;

/* loaded from: classes3.dex */
public abstract class m extends wa2.i implements t4, l0 {

    /* renamed from: i */
    public final m0 f237102i;

    /* renamed from: m */
    public final o0 f237103m;

    /* renamed from: n */
    public final int f237104n;

    /* renamed from: o */
    public i1 f237105o;

    /* renamed from: p */
    public i1 f237106p;

    /* renamed from: q */
    public di5.l f237107q;

    /* renamed from: r */
    public int f237108r;

    /* renamed from: s */
    public final a0 f237109s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Context context, m0 pluginAbility, o0 service, int i16) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
        this.f237102i = pluginAbility;
        this.f237103m = service;
        this.f237104n = i16;
        this.f237108r = 1;
        if (context instanceof FinderLiveVisitorWithoutAffinityUI) {
            a0 a0Var = new a0();
            this.f237109s = a0Var;
            a0Var.b(this);
        }
    }

    public static /* synthetic */ void O(m mVar, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showOptionBottomSheet");
        }
        if ((i17 & 1) != 0) {
            i16 = 1;
        }
        mVar.N(i16);
    }

    public static final void w(m mVar) {
        mVar.getClass();
        Bundle bundle = new Bundle();
        xd2.p bindLinkMicUser = mVar.getBindLinkMicUser();
        bundle.putString("PARAM_FINDER_LIVE_MIC_ID", bindLinkMicUser != null ? bindLinkMicUser.f422724f : null);
        aj0.c cVarN = mVar.f237102i.n();
        if (cVarN != null) {
            cVarN.statusChange(aj0.b.f3843y3, bundle);
        }
    }

    public final boolean A() {
        xd2.p bindLinkMicUser = getBindLinkMicUser();
        return ah0.v.y(bindLinkMicUser != null ? bindLinkMicUser.f422740v : 0, 16);
    }

    public boolean B() {
        return this instanceof cb2.l;
    }

    public final boolean C() {
        vh0.p pVar;
        v0 v0VarH = this.f237102i.h();
        return (v0VarH == null || (pVar = v0VarH.D) == null || !pVar.f381735i) ? false : true;
    }

    public final boolean D() {
        m0 m0Var = this.f237102i;
        return kotlin.jvm.internal.o.b(m0Var.Y().o(), m0Var.Y().r());
    }

    public final boolean E() {
        String strR = this.f237102i.Y().r();
        xd2.p bindLinkMicUser = getBindLinkMicUser();
        return kotlin.jvm.internal.o.b(strR, bindLinkMicUser != null ? bindLinkMicUser.f422719a : null);
    }

    public final void F() {
        xd2.p bindLinkMicUser = getBindLinkMicUser();
        if (bindLinkMicUser == null || !z()) {
            return;
        }
        this.f237103m.L(bindLinkMicUser);
    }

    public void G(boolean z16) {
    }

    public void H() {
        if (this.f237102i.Y().K() == 2) {
            m2.j(getTAG(), "onAvatarClick cur mode couldn't click!", null);
        } else if (E()) {
            O(this, 0, 1, null);
        } else {
            R();
        }
    }

    public void I() {
        m0 m0Var = this.f237102i;
        m0Var.Y().I(!m0Var.Y().C());
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_IS_MUTE_MIC", m0Var.Y().C());
        aj0.c cVarN = m0Var.n();
        if (cVarN != null) {
            cVarN.statusChange(aj0.b.f3739a4, bundle);
        }
        if (m0Var.Y().C()) {
            u7.i(getContext(), getContext().getResources().getString(R.string.d52), R.raw.icons_filled_mic_off);
            a4 a4Var = a4.f433749u;
            m2.j("FinderLiveMicReportUtil", "reportLink21084 action: 18", null);
            bv4.m mVarC = n0.c(p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            p0.Xd((p0) mVarC, a4Var, null, 0, 6, null);
        } else {
            u7.i(getContext(), getContext().getResources().getString(R.string.d4e), R.raw.icons_filled_mike);
            a4 a4Var2 = a4.f433752x;
            m2.j("FinderLiveMicReportUtil", "reportLink21084 action: 21", null);
            bv4.m mVarC2 = n0.c(p0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            p0.Xd((p0) mVarC2, a4Var2, null, 0, 6, null);
        }
        i1 i1Var = this.f237106p;
        if (i1Var != null) {
            i1Var.t();
        }
        xd2.p bindLinkMicUser = getBindLinkMicUser();
        if (bindLinkMicUser != null) {
            f(bindLinkMicUser.f422732n, bindLinkMicUser.f422740v, false);
        }
    }

    public final void J() throws JSONException {
        if (k4.f304092a.A1()) {
            K();
        } else if (A() && E()) {
            u7.i(getContext(), getContext().getResources().getString(R.string.dvk), R.raw.icons_filled_mic_off);
        }
    }

    public void K() throws JSONException {
        xd2.p bindLinkMicUser = getBindLinkMicUser();
        if (bindLinkMicUser != null) {
            xd2.p bindLinkMicUser2 = getBindLinkMicUser();
            int i16 = bindLinkMicUser2 != null ? bindLinkMicUser2.f422740v : 0;
            Pattern pattern = ah0.v.f3296a;
            bindLinkMicUser.f422740v = i16 & (-17);
        }
        u7.i(getContext(), getContext().getResources().getString(R.string.d4e), R.raw.icons_filled_mike);
        yc2.m2 m2Var = yc2.m2.f434119u;
        m2.j("FinderLiveMicReportUtil", "report21054 op: 22 ", null);
        ((h0) n0.c(h0.class)).rd(m2Var, "", -1, -1);
    }

    public void L() {
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x016a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M(android.widget.TextView r15) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gb2.m.M(android.widget.TextView):void");
    }

    public void N(int i16) {
        boolean z16 = false;
        if (this.f237106p == null) {
            i1 i1Var = new i1(getContext(), 0, true);
            i1Var.L1 = true;
            i1Var.M1 = true;
            this.f237106p = i1Var;
        }
        i1 i1Var2 = this.f237106p;
        if (i1Var2 != null) {
            i1Var2.f198461i = new g(this);
        }
        if (i1Var2 != null) {
            i1Var2.f198469q = this;
        }
        m0 m0Var = this.f237102i;
        int iF = m0Var.Y().F();
        int i17 = m0Var.Y().i();
        if (iF == 2 && i17 == 8) {
            z16 = true;
        }
        if (z16) {
            i1 i1Var3 = this.f237106p;
            if (i1Var3 != null) {
                i1Var3.f198463m = new h(this);
            }
            if (i1Var3 != null) {
                i1Var3.f198475t = this;
            }
        }
        this.f237108r = i16;
        i1 i1Var4 = this.f237106p;
        if (i1Var4 != null) {
            i1Var4.u();
        }
        a4 a4Var = i16 == 1 ? a4.f433753y : a4.f433748t;
        m2.j("FinderLiveMicReportUtil", "reportLink21084 action: " + a4Var.f433755d, null);
        bv4.m mVarC = n0.c(p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        p0.Xd((p0) mVarC, a4Var, null, 0, 6, null);
    }

    public final void P(TextView giftCountText, ImageView giftIcon) {
        kotlin.jvm.internal.o.g(giftCountText, "giftCountText");
        kotlin.jvm.internal.o.g(giftIcon, "giftIcon");
        k0 k0VarY = this.f237102i.Y();
        h4 h4VarG = k0VarY != null ? k0VarY.G() : null;
        xd2.p bindLinkMicUser = getBindLinkMicUser();
        if (h4VarG == null || bindLinkMicUser == null) {
            return;
        }
        k4.f304092a.a3(giftCountText);
        xd2.k kVarD = h4VarG.d(bindLinkMicUser);
        long j16 = kVarD != null ? kVarD.f422679i : 0L;
        if (j16 > 0) {
            giftCountText.setText("x" + j16);
        } else {
            giftCountText.setText("0");
        }
        giftCountText.setVisibility(0);
        z52.h hVarE = w6.f335063a.e(h4VarG.f334442i);
        if (hVarE != null) {
            giftIcon.setVisibility(0);
            ((gj0.b) new m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(new z3(hVarE.field_thumbnailFileUrl, f40.f119622f))).c(giftIcon);
        }
    }

    public final void Q(TextView textView) {
        k0 k0VarY = this.f237102i.Y();
        f0 f0Var = null;
        h4 h4VarG = k0VarY != null ? k0VarY.G() : null;
        xd2.p bindLinkMicUser = getBindLinkMicUser();
        if (h4VarG != null && bindLinkMicUser != null) {
            xd2.k kVarD = h4VarG.d(bindLinkMicUser);
            long j16 = kVarD != null ? kVarD.f422679i : 0L;
            if (textView != null) {
                textView.setText(k4.f304092a.T(j16, 4));
            }
            if (textView != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(textView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverBaseWidget", "showPkMicBattleValueText", "(Landroid/widget/TextView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                textView.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(textView, "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverBaseWidget", "showPkMicBattleValueText", "(Landroid/widget/TextView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            f0Var = f0.f319900a;
        }
        if (f0Var != null || textView == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(textView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverBaseWidget", "showPkMicBattleValueText", "(Landroid/widget/TextView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textView.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(textView, "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicCoverBaseWidget", "showPkMicBattleValueText", "(Landroid/widget/TextView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void R() {
        /*
            r10 = this;
            d05.u r0 = d05.u.f207372a
            android.content.Context r1 = r10.getContext()
            java.lang.String r2 = "getContext(...)"
            kotlin.jvm.internal.o.f(r1, r2)
            d05.v r1 = r0.b(r1)
            java.lang.Class<bd2.v> r3 = bd2.v.class
            androidx.lifecycle.c1 r1 = r1.a(r3)
            bd2.v r1 = (bd2.v) r1
            boolean r1 = r1.f14521e
            if (r1 == 0) goto L50
            android.content.Context r1 = r10.getContext()
            kotlin.jvm.internal.o.f(r1, r2)
            d05.v r1 = r0.b(r1)
            androidx.lifecycle.c1 r1 = r1.a(r3)
            bd2.v r1 = (bd2.v) r1
            bd2.q r4 = r1.f14522f
            if (r4 == 0) goto L38
            r5 = 0
            r7 = 0
            r8 = 3
            r9 = 0
            bd2.q.e(r4, r5, r7, r8, r9)
        L38:
            android.content.Context r1 = r10.getContext()
            kotlin.jvm.internal.o.f(r1, r2)
            d05.v r0 = r0.b(r1)
            androidx.lifecycle.c1 r0 = r0.a(r3)
            bd2.v r0 = (bd2.v) r0
            bd2.u r0 = r0.f14525i
            r1 = 3
            r0.f14517h = r1
            goto Ld8
        L50:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            xd2.p r1 = r10.getBindLinkMicUser()
            r2 = 0
            if (r1 == 0) goto L65
            wq4.th1 r1 = r1.f422736r
            if (r1 == 0) goto L65
            byte[] r1 = r1.toByteArray()
            goto L66
        L65:
            r1 = r2
        L66:
            java.lang.String r3 = "PARAM_MEMBERS_PROFILE_CONTACT"
            r0.putByteArray(r3, r1)
            java.lang.String r1 = "PARAM_MEMBERS_PROFILE_NEED_NOTIFY_CLOSE"
            r3 = 0
            r0.putBoolean(r1, r3)
            java.lang.String r1 = "PARAM_MEMBERS_PROFILE_SOURCE_TYPE"
            int r4 = r10.getProfileSourceType()
            r0.putInt(r1, r4)
            xd2.p r1 = r10.getBindLinkMicUser()
            if (r1 == 0) goto L82
            java.lang.String r2 = r1.f422721c
        L82:
            java.lang.String r1 = "PARAM_MEMBERS_PROFILE_USERNAME"
            r0.putString(r1, r2)
            xd2.p r1 = r10.getBindLinkMicUser()
            if (r1 == 0) goto L91
            java.lang.String r1 = r1.f422719a
            if (r1 != 0) goto L93
        L91:
            java.lang.String r1 = ""
        L93:
            java.lang.String r2 = "PARAM_MEMBERS_PROFILE_USER_MIC_ID"
            r0.putString(r2, r1)
            xd2.p r1 = r10.getBindLinkMicUser()
            if (r1 == 0) goto La1
            boolean r1 = r1.f422726h
            goto La2
        La1:
            r1 = r3
        La2:
            java.lang.String r2 = "PARAM_MEMBERS_PROFILE_REPLAY_GIFT"
            r0.putBoolean(r2, r1)
            xd2.p r1 = r10.getBindLinkMicUser()
            if (r1 == 0) goto Lb0
            boolean r1 = r1.f422726h
            goto Lb1
        Lb0:
            r1 = r3
        Lb1:
            if (r1 != 0) goto Lc5
            xd2.p r1 = r10.getBindLinkMicUser()
            if (r1 == 0) goto Lc2
            java.lang.Boolean r1 = r1.f422738t
            if (r1 == 0) goto Lc2
            boolean r1 = r1.booleanValue()
            goto Lc3
        Lc2:
            r1 = r3
        Lc3:
            if (r1 == 0) goto Lc6
        Lc5:
            r3 = 1
        Lc6:
            java.lang.String r1 = "PARAM_MEMBERS_PROFILE_IS_OTHER_ROOM_USER"
            r0.putBoolean(r1, r3)
            wa2.m0 r1 = r10.f237102i
            aj0.c r1 = r1.n()
            if (r1 == 0) goto Ld8
            aj0.b r2 = aj0.b.f3794p1
            r1.statusChange(r2, r0)
        Ld8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gb2.m.R():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z16 = false;
        a0 a0Var = this.f237109s;
        if (a0Var != null && a0Var.a(motionEvent)) {
            z16 = true;
        }
        if (z16) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void f(boolean z16, int i16, boolean z17) {
        String str;
        m0 m0Var = this.f237102i;
        if (z17 && E() && !k4.f304092a.A1()) {
            xd2.p bindLinkMicUser = getBindLinkMicUser();
            if ((bindLinkMicUser == null || bindLinkMicUser.f422726h) ? false : true) {
                boolean zA = A();
                Bundle bundle = new Bundle();
                if (!zA && !m0Var.Y().C()) {
                    z = false;
                }
                bundle.putBoolean("PARAM_FINDER_LIVE_IS_MUTE_MIC", z);
                bundle.putBoolean("PARAM_FINDER_LIVE_IS_NEED_SET_MUTE_MIC", false);
                aj0.c cVarN = m0Var.n();
                if (cVarN != null) {
                    cVarN.statusChange(aj0.b.f3739a4, bundle);
                }
                if (zA) {
                    u7.i(getContext(), getContext().getResources().getString(R.string.dvk), R.raw.icons_filled_mic_off);
                } else {
                    u7.i(getContext(), getContext().getResources().getString(R.string.dwy), R.raw.icons_filled_mike);
                }
                ku1 ku1Var = new ku1();
                ku1Var.set(3, 10001);
                ku1Var.set(2, zA ? getContext().getResources().getString(R.string.dvk) : getContext().getResources().getString(R.string.dwy));
                m0Var.Y().J(new vc(ku1Var));
                return;
            }
        }
        if (z17) {
            xd2.p bindLinkMicUser2 = getBindLinkMicUser();
            if (!(bindLinkMicUser2 != null && bindLinkMicUser2.f422726h) || k4.f304092a.A1()) {
                return;
            }
            boolean zA2 = A();
            aj0.c cVarN2 = m0Var.n();
            if (cVarN2 != null) {
                aj0.b bVar = aj0.b.N4;
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("PARAM_FINDER_LIVE_PK_ANCHOR_IS_MUTE", zA2);
                xd2.p bindLinkMicUser3 = getBindLinkMicUser();
                if (bindLinkMicUser3 == null || (str = bindLinkMicUser3.f422721c) == null) {
                    str = "";
                }
                bundle2.putString("PARAM_FINDER_LIVE_MIC_USER_NAME", str);
                cVarN2.statusChange(bVar, bundle2);
            }
            if (zA2) {
                u7.i(getContext(), getContext().getResources().getString(R.string.d4n), R.raw.icons_filled_mic_off);
            }
        }
    }

    public /* bridge */ /* synthetic */ ViewGroup getAnchorAudioModeLayout() {
        return null;
    }

    public /* bridge */ /* synthetic */ FrameLayout getAnchorCriticalLayout() {
        return null;
    }

    public /* bridge */ /* synthetic */ o92.a getBattleResultWidget() {
        return null;
    }

    public /* bridge */ /* synthetic */ s1 getBattleTipsWidget() {
        return null;
    }

    public /* bridge */ /* synthetic */ FrameLayout getCriticalGiftLayout() {
        return null;
    }

    public xd2.p getCurBindLinkMicUser() {
        return getBindLinkMicUser();
    }

    public /* bridge */ /* synthetic */ ValueAnimator getGiftInAnimator() {
        return null;
    }

    public /* bridge */ /* synthetic */ ViewGroup getGiftRootView() {
        return null;
    }

    public /* bridge */ /* synthetic */ ViewGroup getLotteryBubbleRootView() {
        return null;
    }

    public /* bridge */ /* synthetic */ ViewGroup getLuckyMoneyRootView() {
        return null;
    }

    public cb2.m getMicGiftCallback() {
        return this;
    }

    public final Integer getMicType() {
        xd2.p bindLinkMicUser = getBindLinkMicUser();
        if (bindLinkMicUser != null) {
            return Integer.valueOf(bindLinkMicUser.f422723e);
        }
        return null;
    }

    public final m0 getPluginAbility() {
        return this.f237102i;
    }

    public int getProfileSourceType() {
        if (k4.f304092a.B1()) {
            return ((getCurWidgetMode() == be2.a.f14706m || getCurWidgetMode() == be2.a.f14710q || getCurWidgetMode() == be2.a.f14707n) && this.f237102i.Y().u()) ? 9 : 3;
        }
        return 3;
    }

    public final o0 getService() {
        return this.f237103m;
    }

    @Override // wa2.i
    public String getTagText() {
        l92.a bindMicData = getBindMicData();
        return bindMicData != null ? this.f237102i.Y().D(bindMicData.f296807b.f296835e) : "";
    }

    public /* bridge */ /* synthetic */ ViewGroup getVoteBubbleRootView() {
        return null;
    }

    public final int getWidgetType() {
        return this.f237104n;
    }

    @Override // wa2.i
    public void l(be2.a widgetMode, l92.a data) {
        kotlin.jvm.internal.o.g(widgetMode, "widgetMode");
        kotlin.jvm.internal.o.g(data, "data");
        super.l(widgetMode, data);
        x();
        L();
    }

    /* JADX WARN: Removed duplicated region for block: B:266:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0160  */
    @Override // tw4.t4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMMMenuItemSelected(android.view.MenuItem r23, int r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 805
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gb2.m.onMMMenuItemSelected(android.view.MenuItem, int):void");
    }

    public final void setTouchDelegate(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        view.post(new l(view));
    }

    public void x() {
    }

    public boolean y() {
        return !(this instanceof f92.i);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean z() {
        /*
            r7 = this;
            x52.nl r0 = x52.nl.f420402a
            oh5.g r0 = x52.nl.f420565u2
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            o32.g r0 = (o32.g) r0
            java.lang.Object r0 = r0.p()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != 0) goto L1a
            return r1
        L1a:
            wa2.m0 r0 = r7.f237102i
            wa2.k0 r2 = r0.Y()
            boolean r3 = r2.c()
            r4 = 0
            if (r3 == 0) goto L2f
            boolean r2 = r2.M()
            if (r2 == 0) goto L2f
            r2 = r1
            goto L30
        L2f:
            r2 = r4
        L30:
            java.lang.String r3 = r7.getTAG()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "isEnableMicMemberPanelClick enableMicPanelOpen: "
            r5.<init>(r6)
            r5.append(r2)
            java.lang.String r5 = r5.toString()
            r6 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r3, r5, r6)
            if (r2 != 0) goto L8d
            wa2.k0 r2 = r0.Y()
            java.lang.String r2 = r2.o()
            xd2.p r3 = r7.getBindLinkMicUser()
            if (r3 == 0) goto L59
            java.lang.String r3 = r3.f422719a
            goto L5a
        L59:
            r3 = r6
        L5a:
            boolean r2 = kotlin.jvm.internal.o.b(r2, r3)
            if (r2 != 0) goto L85
            wa2.k0 r2 = r0.Y()
            java.lang.String r2 = r2.o()
            xd2.p r3 = r7.getBindLinkMicUser()
            if (r3 == 0) goto L70
            java.lang.String r6 = r3.f422719a
        L70:
            boolean r2 = kotlin.jvm.internal.o.b(r2, r6)
            if (r2 == 0) goto L82
            wa2.k0 r0 = r0.Y()
            boolean r0 = r0.E()
            if (r0 == 0) goto L82
            r0 = r1
            goto L83
        L82:
            r0 = r4
        L83:
            if (r0 == 0) goto L8c
        L85:
            boolean r0 = r7.E()
            if (r0 == 0) goto L8c
            goto L8d
        L8c:
            r1 = r4
        L8d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: gb2.m.z():boolean");
    }
}
