package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.LiveVoiceRoomLayoutView;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.ratio.RatioLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import wq4.jp1;
import wq4.th1;
import wq4.tz3;

/* loaded from: classes3.dex */
public final class qf implements pp2.b7 {

    /* renamed from: a */
    public final View f102960a;

    /* renamed from: b */
    public final RatioLayout f102961b;

    /* renamed from: c */
    public final LiveVoiceRoomLayoutView f102962c;

    /* renamed from: d */
    public final di5.l f102963d;

    /* renamed from: e */
    public FeedData f102964e;

    /* renamed from: f */
    public boolean f102965f;

    /* renamed from: g */
    public pp2.a f102966g;

    /* renamed from: h */
    public final List f102967h;

    /* renamed from: i */
    public final List f102968i;

    /* renamed from: j */
    public final jf f102969j;

    /* renamed from: k */
    public lf0.g f102970k;

    /* renamed from: l */
    public lf0.g f102971l;

    /* renamed from: m */
    public lf0.g f102972m;

    /* renamed from: n */
    public JSONArray f102973n;

    /* renamed from: o */
    public String f102974o;

    /* renamed from: p */
    public th1 f102975p;

    /* renamed from: q */
    public final HashMap f102976q;

    /* renamed from: r */
    public String f102977r;

    /* renamed from: s */
    public FinderItem f102978s;

    /* renamed from: t */
    public final boolean f102979t;

    /* renamed from: u */
    public boolean f102980u;

    /* renamed from: v */
    public kotlinx.coroutines.x0 f102981v;

    /* renamed from: w */
    public pp2.sa f102982w;

    /* renamed from: x */
    public di5.l f102983x;

    /* renamed from: y */
    public final HashMap f102984y;

    /* renamed from: z */
    public long f102985z;

    public qf(View parentView, int i16, RatioLayout ratioLayout, LiveVoiceRoomLayoutView liveVoiceRoomLayoutView, di5.l lVar, di5.l lVar2) {
        kotlin.jvm.internal.o.g(parentView, "parentView");
        this.f102960a = parentView;
        this.f102961b = ratioLayout;
        this.f102962c = liveVoiceRoomLayoutView;
        this.f102963d = lVar;
        this.f102966g = new pp2.a(null, null, false, null, null, 31, null);
        this.f102967h = Collections.synchronizedList(new ArrayList());
        this.f102968i = Collections.synchronizedList(new ArrayList());
        jf jfVar = new jf(this, i16, lVar, lVar2);
        this.f102969j = jfVar;
        this.f102976q = new HashMap();
        this.f102977r = "";
        this.f102979t = true;
        this.f102981v = kotlinx.coroutines.y0.b();
        boolean z16 = ((Number) ((o32.g) ((oh5.n) x52.c2.f420123t).getValue()).p()).intValue() == 1;
        this.f102979t = z16;
        jfVar.D = ratioLayout;
        jfVar.f101198J = parentView;
        jfVar.E = liveVoiceRoomLayoutView;
        l52.v vVar = jfVar.f101209k;
        if (!jfVar.L || vVar == null) {
            if (ratioLayout != null) {
                ratioLayout.setAdapter(jfVar.f101208j);
            }
        } else if (ratioLayout != null) {
            ratioLayout.setAdapter(vVar);
        }
        if (ratioLayout != null) {
            ratioLayout.setLayoutManager(new com.tencent.mm.view.ratio.a());
        }
        if (jfVar.L) {
            sd2.g gVar = jfVar.f101214p;
            if (gVar != null) {
                gVar.b(liveVoiceRoomLayoutView);
            }
        } else {
            jfVar.c().b(liveVoiceRoomLayoutView);
        }
        q();
        com.tencent.mm.sdk.platformtools.m2.j(h(), "feedDecorate enable:" + z16, null);
        this.f102984y = new HashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x00f8 A[Catch: Exception -> 0x00fe, TryCatch #0 {Exception -> 0x00fe, blocks: (B:100:0x002c, B:103:0x003b, B:106:0x0047, B:108:0x0051, B:113:0x0063, B:122:0x0082, B:125:0x0091, B:131:0x009d, B:133:0x00a8, B:135:0x00b0, B:155:0x00ee, B:157:0x00f8, B:158:0x00fb, B:140:0x00b8, B:142:0x00bc, B:144:0x00c6, B:146:0x00cd, B:148:0x00d9, B:150:0x00df, B:153:0x00ea, B:132:0x00a3, B:123:0x0089, B:110:0x0057, B:112:0x005e), top: B:161:0x002c, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(com.tencent.mm.plugin.finder.feed.qf r9, int r10, lf0.g r11, java.lang.ref.WeakReference r12) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.qf.a(com.tencent.mm.plugin.finder.feed.qf, int, lf0.g, java.lang.ref.WeakReference):void");
    }

    public final void b(Point windowSize) {
        kotlin.jvm.internal.o.g(windowSize, "windowSize");
        jf jfVar = this.f102969j;
        jfVar.getClass();
        if (!jfVar.L) {
            jfVar.c().a(windowSize, jfVar.F);
            return;
        }
        sd2.g gVar = jfVar.f101214p;
        if (gVar != null) {
            gVar.a(windowSize, jfVar.F);
        }
    }

    public void c(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j(h(), "checkLinkMicMode videoW: " + i17, null);
        p();
    }

    public final MMActivity d(View view) {
        if (view == null) {
            return null;
        }
        if (!(view.getContext() instanceof MMActivity)) {
            ViewParent parent = view.getParent();
            return d(parent instanceof ViewGroup ? (ViewGroup) parent : null);
        }
        Context context = view.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        return (MMActivity) context;
    }

    public final String e() {
        String headUrl;
        b32.s1 contact;
        FinderObject feedObject;
        FinderContact contact2;
        FinderItem finderItem = this.f102978s;
        String avatarUrl = "";
        if (finderItem == null || (feedObject = finderItem.getFeedObject()) == null || (contact2 = feedObject.getContact()) == null || (headUrl = contact2.getHeadUrl()) == null) {
            headUrl = "";
        }
        if (!(headUrl.length() == 0)) {
            return headUrl;
        }
        FeedData feedData = this.f102964e;
        if (feedData != null && (contact = feedData.getContact()) != null) {
            avatarUrl = contact.getAvatarUrl();
        }
        return avatarUrl;
    }

    public List f() {
        String strH = h();
        StringBuilder sb6 = new StringBuilder("getAnchorPkUserList size: ");
        List pkAnchorData = this.f102967h;
        sb6.append(pkAnchorData.size());
        com.tencent.mm.sdk.platformtools.m2.j(strH, sb6.toString(), null);
        kotlin.jvm.internal.o.f(pkAnchorData, "pkAnchorData");
        return pkAnchorData;
    }

    public k62.a g() {
        k62.a aVar = new k62.a();
        aVar.f286597a = this.f102970k;
        aVar.f286598b = this.f102971l;
        aVar.f286599c = this.f102972m;
        HashMap map = this.f102976q;
        kotlin.jvm.internal.o.g(map, "<set-?>");
        aVar.f286600d = map;
        return aVar;
    }

    public final String h() {
        StringBuilder sb6 = new StringBuilder("FeedDecorator_");
        sb6.append(hashCode());
        sb6.append('_');
        FeedData feedData = this.f102964e;
        sb6.append(feedData != null ? feedData.getNickname() : null);
        return sb6.toString();
    }

    public final void i(String str, WeakReference weakReference) {
        Object next;
        di5.l lVar;
        this.f102974o = str;
        if (str != null) {
            lf0.g gVar = new lf0.g(str);
            String strOptString = gVar.optString("userId");
            if (strOptString == null) {
                strOptString = "";
            }
            int iOptInt = gVar.optInt("userStatus");
            this.f102985z = gVar.optLong("st");
            boolean z16 = true;
            if (weakReference != null && (lVar = (di5.l) weakReference.get()) != null) {
                wq4.y6 y6Var = new wq4.y6();
                y6Var.set(0, Integer.valueOf(iOptInt));
                y6Var.set(1, Integer.valueOf((int) Math.abs(nt0.kc.a() - this.f102985z)));
                lVar.invoke(y6Var);
            }
            boolean zY = ah0.v.y(iOptInt, 2);
            if (ah0.v.y(iOptInt, 4)) {
                zY = false;
            }
            xd2.p pVar = (xd2.p) this.f102976q.get(strOptString);
            if (pVar != null) {
                pVar.f422734p = zY;
            }
            String str2 = this.f102966g.f329396a;
            if (str2 != null && str2.length() != 0) {
                z16 = false;
            }
            if (z16) {
                return;
            }
            if (com.tencent.mm.sdk.platformtools.x8.D0(this.f102966g.f329396a, strOptString)) {
                pp2.a aVar = this.f102966g;
                if (aVar.f329398c != zY) {
                    aVar.f329398c = zY;
                    k(zY, aVar.f329396a);
                    return;
                }
                return;
            }
            List pkAnchorData = this.f102967h;
            kotlin.jvm.internal.o.f(pkAnchorData, "pkAnchorData");
            synchronized (pkAnchorData) {
                Iterator it = pkAnchorData.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (kotlin.jvm.internal.o.b(((pp2.a) next).f329396a, strOptString)) {
                            break;
                        }
                    }
                }
            }
            pp2.a aVar2 = (pp2.a) next;
            if (aVar2 == null || aVar2.f329398c == zY) {
                return;
            }
            aVar2.f329398c = zY;
            k(zY, strOptString);
        }
    }

    public void j(byte[] bArr, int i16, WeakReference weakReference) {
        if (this.f102979t) {
            String str = this.f102966g.f329396a;
            if (str == null || str.length() == 0) {
                return;
            }
            Integer[] numArr = ni0.t.f311572a;
            if (ph5.z.E(ni0.t.f311572a, Integer.valueOf(i16))) {
                ((rd5.t0) rd5.t0.f344539d).h(new lf(bArr, this, weakReference), "Sei_Message_Handler");
            } else if (md2.j4.f304079a.E()) {
                h();
            }
        }
    }

    public final void k(boolean z16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j(h(), "notifyAudioModeChange: isAudioMode" + z16 + " userId: " + str, null);
        ah0.v.V(new mf(this, z16, str));
    }

    public void l() {
        if (this.f102979t) {
            this.f102965f = false;
            this.f102966g = new pp2.a(null, null, false, null, null, 31, null);
            this.f102967h.clear();
            this.f102968i.clear();
            this.f102976q.clear();
        }
    }

    public void m() {
        if (this.f102979t) {
            this.f102965f = false;
            this.f102973n = null;
            this.f102970k = null;
            this.f102971l = null;
            this.f102972m = null;
            com.tencent.mm.sdk.platformtools.m2.j(h(), "resetSeiData", null);
            jf jfVar = this.f102969j;
            com.tencent.mm.sdk.platformtools.m2.j(jfVar.f101203e, "reset", null);
            View view = jfVar.f101198J;
            if (view != null) {
                view.setBackground(null);
            }
            jfVar.f101216r = 0;
            jfVar.f101217s.clear();
            jfVar.G = 0;
            jfVar.I = 0;
            jfVar.f101220v = "";
            jfVar.f101221w = "";
            jfVar.f101207i.clear();
            jfVar.A = null;
            jfVar.B = null;
            jfVar.C = null;
            wf wfVar = jfVar.f101215q;
            wfVar.f105113c = null;
            ((kotlinx.coroutines.flow.g3) wfVar.f105115e).i(null);
            rf rfVar = jfVar.f101208j;
            rfVar.f103062c.clear();
            rfVar.f();
            l52.v vVar = jfVar.f101209k;
            if (vVar != null) {
                vVar.f295998b.clear();
                vVar.f();
            }
            jfVar.c().reset();
            sd2.g gVar = jfVar.f101214p;
            if (gVar != null) {
                gVar.reset();
            }
            jfVar.M = null;
            jfVar.N = false;
            LiveVoiceRoomLayoutView liveVoiceRoomLayoutView = this.f102962c;
            if (liveVoiceRoomLayoutView != null) {
                liveVoiceRoomLayoutView.setVisibility(8);
            }
            if (liveVoiceRoomLayoutView != null) {
                liveVoiceRoomLayoutView.setBackground(null);
            }
            this.f102966g = new pp2.a(null, null, false, null, null, 31, null);
            this.f102967h.clear();
            this.f102968i.clear();
            this.f102976q.clear();
            RatioLayout ratioLayout = this.f102961b;
            if (ratioLayout != null) {
                ratioLayout.removeAllViews();
            }
            this.f102984y.clear();
        }
    }

    public void n(FeedData feedData, FinderItem finderItem) {
        String userName;
        jp1 liveInfo;
        tz3 tz3Var;
        if (this.f102979t) {
            this.f102964e = feedData;
            this.f102978s = finderItem;
            pp2.a aVar = this.f102966g;
            String str = (feedData == null || (liveInfo = feedData.getLiveInfo()) == null || (tz3Var = (tz3) liveInfo.getCustom(23)) == null) ? null : tz3Var.f411178n;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            aVar.getClass();
            aVar.f329396a = str;
            pp2.a aVar2 = this.f102966g;
            if (feedData != null && (userName = feedData.getUserName()) != null) {
                str2 = userName;
            }
            aVar2.getClass();
            aVar2.f329397b = str2;
            this.f102969j.f101206h = feedData;
            FeedData feedData2 = this.f102964e;
            if (feedData2 != null) {
                boolean zY = ah0.v.y(feedData2.getAnchorStatus(), 256);
                com.tencent.mm.sdk.platformtools.m2.j(h(), "checkViewAlpha audioMode: " + zY, null);
                di5.l lVar = this.f102963d;
                if (zY) {
                    if (lVar != null) {
                        lVar.invoke(Boolean.FALSE);
                    }
                } else if (lVar != null) {
                    lVar.invoke(Boolean.TRUE);
                }
            }
            p();
        }
    }

    public final void o(Point size) {
        kotlin.jvm.internal.o.g(size, "size");
        jf jfVar = this.f102969j;
        jfVar.getClass();
        jfVar.f101218t = size;
        com.tencent.mm.sdk.platformtools.m2.j(jfVar.f101203e, "setWindowSize: " + size, null);
        com.tencent.mm.sdk.platformtools.m2.j(h(), "setWindowSize size:" + size, null);
    }

    public final void p() {
        String nonceId;
        FinderObject feedObject;
        if (this.f102965f) {
            com.tencent.mm.sdk.platformtools.m2.j(h(), "isFetching, skip!", null);
            return;
        }
        FinderItem finderItem = this.f102978s;
        if ((((finderItem == null || (feedObject = finderItem.getFeedObject()) == null) ? 0L : feedObject.getBlock_cgi_flag()) & 1) != 0) {
            com.tencent.mm.sdk.platformtools.m2.j(h(), "block_cgi_flag", null);
            return;
        }
        this.f102965f = true;
        String strH = h();
        FeedData feedData = this.f102964e;
        com.tencent.mm.sdk.platformtools.m2.j(strH, "tryFetchMicUserInfo feedId: ".concat(ah0.v.t(feedData != null ? feedData.getFeedId() : 0L)), null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        FeedData feedData2 = this.f102964e;
        Long lValueOf = Long.valueOf(feedData2 != null ? feedData2.getFeedId() : 0L);
        FeedData feedData3 = this.f102964e;
        if (feedData3 == null || (nonceId = feedData3.getNonceId()) == null) {
            nonceId = "";
        }
        arrayList.add(new oh5.l(lValueOf, nonceId));
        RatioLayout ratioLayout = this.f102961b;
        MMActivity mMActivityD = d(ratioLayout);
        e65.d dVarS = ah0.v.S(new g32.q(arrayList, 3, 0, null, null, mMActivityD != null ? ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).aa(mMActivityD) : null, 28, null).j(), new nf(jCurrentTimeMillis, this));
        MMActivity mMActivityD2 = d(ratioLayout);
        if (mMActivityD2 != null) {
            dVarS.m(mMActivityD2);
        }
    }

    public final void q() {
        ViewTreeObserver viewTreeObserver;
        RatioLayout ratioLayout = this.f102961b;
        ViewParent parent = ratioLayout != null ? ratioLayout.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null && (viewTreeObserver = viewGroup.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnPreDrawListener(new of(viewGroup, this));
        }
        this.f102960a.addOnAttachStateChangeListener(new pf(this));
        com.tencent.mm.sdk.platformtools.m2.j(h(), "feedDecorate enable:" + this.f102979t, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:682:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:685:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:696:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:698:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:703:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:715:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:752:0x057b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r(boolean r26) {
        /*
            Method dump skipped, instructions count: 1454
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.qf.r(boolean):void");
    }

    public /* synthetic */ qf(View view, int i16, RatioLayout ratioLayout, LiveVoiceRoomLayoutView liveVoiceRoomLayoutView, di5.l lVar, di5.l lVar2, int i17, kotlin.jvm.internal.i iVar) {
        this(view, i16, ratioLayout, liveVoiceRoomLayoutView, (i17 & 16) != 0 ? null : lVar, (i17 & 32) != 0 ? null : lVar2);
    }
}
