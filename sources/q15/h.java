package q15;

import android.app.Activity;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.widget.FrameLayout;
import bk0.m;
import c70.c3;
import com.tencent.mm.feature.performance.q;
import com.tencent.mm.magicbrush.plugin.emoji.ui.MEHolderView;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.c9;
import com.tencent.mm.ui.chatting.component.g8;
import com.tencent.mm.ui.chatting.component.j8;
import com.tencent.mm.ui.chatting.component.u7;
import com.tencent.mm.ui.chatting.v8;
import di5.l;
import j23.e0;
import j23.i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import oh5.f0;
import oh5.n;
import p23.r0;
import ph5.b0;
import ph5.c0;
import ph5.d0;
import ph5.n0;
import sp.s;
import wk5.h0;

/* loaded from: classes8.dex */
public final class h extends ek0.c {

    /* renamed from: i */
    public final nx4.c f332324i;

    /* renamed from: m */
    public final MEHolderView f332325m;

    /* renamed from: n */
    public final FrameLayout f332326n;

    /* renamed from: o */
    public final l f332327o;

    /* renamed from: p */
    public final Handler f332328p;

    /* renamed from: q */
    public a f332329q;

    /* renamed from: r */
    public p15.b f332330r;

    /* renamed from: s */
    public boolean f332331s;

    /* renamed from: t */
    public final ArrayList f332332t;

    /* renamed from: u */
    public final Runnable f332333u;

    /* renamed from: v */
    public final Runnable f332334v;

    /* renamed from: w */
    public final Runnable f332335w;

    /* renamed from: x */
    public final oh5.g f332336x;

    public h(nx4.c chattingContext, MEHolderView holder, FrameLayout beneathInputHolder, l checkMsgExist) {
        o.g(chattingContext, "chattingContext");
        o.g(holder, "holder");
        o.g(beneathInputHolder, "beneathInputHolder");
        o.g(checkMsgExist, "checkMsgExist");
        this.f332324i = chattingContext;
        this.f332325m = holder;
        this.f332326n = beneathInputHolder;
        this.f332327o = checkMsgExist;
        holder.setClickHandler(new b(this));
        this.f332328p = new Handler(Looper.getMainLooper());
        p15.b bVar = p15.b.f323707d;
        this.f332330r = p15.b.f323707d;
        this.f332332t = new ArrayList();
        this.f332333u = new f(this);
        this.f332334v = new g(this);
        this.f332335w = new d(this);
        this.f332336x = oh5.h.a(e.f332321d);
    }

    @Override // l23.e
    public Activity B() {
        Activity activityG = this.f332324i.g();
        o.f(activityG, "getContext(...)");
        return activityG;
    }

    @Override // ek0.c, l23.s
    public i E(String containerTag) {
        o.g(containerTag, "containerTag");
        if (this.f221844f == null) {
            m2.e("MicroMsg.MEChattingMgr", "trigger show but already destroyed", null);
            return null;
        }
        int iHashCode = containerTag.hashCode();
        if (iHashCode != -1791438311) {
            MEHolderView mEHolderView = this.f332325m;
            if (iHashCode != 116147433) {
                if (iHashCode == 1894816597 && containerTag.equals("aboveCanvas")) {
                    return new m(mEHolderView.a(false));
                }
            } else if (containerTag.equals("belowCanvas")) {
                return new m(mEHolderView.a(true));
            }
        } else if (containerTag.equals("belowInput")) {
            FrameLayout parentView = this.f332326n;
            o.g(parentView, "parentView");
            return new m(parentView);
        }
        throw new IllegalArgumentException("Not legal containerTag");
    }

    @Override // ek0.c
    public List F() {
        return n0.r0(super.F(), c0.i(new r15.f(), new r15.c(), new r15.b(), new ck0.b(), new ck0.e(), new ck0.c()));
    }

    @Override // ek0.c
    public oh5.l G() {
        int[] iArr = new int[2];
        MEHolderView mEHolderView = this.f332325m;
        mEHolderView.getLocationOnScreen(iArr);
        int i16 = iArr[1];
        return new oh5.l(Integer.valueOf(i16), Integer.valueOf(B().getResources().getDisplayMetrics().heightPixels - (mEHolderView.getBottom() + i16)));
    }

    @Override // ek0.c
    public MEHolderView H() {
        return this.f332325m;
    }

    @Override // ek0.c
    public ek0.b I(String msgTalker, String id6, boolean z16) {
        o.g(msgTalker, "msgTalker");
        o.g(id6, "id");
        Long lH = h0.h(id6);
        if (lH != null) {
            return s15.a.b(msgTalker, lH.longValue(), id6, "", z16, true, this.f332324i, this.f332325m);
        }
        return null;
    }

    @Override // ek0.c
    public Map J(boolean z16) {
        ek0.b bVarA;
        nx4.c cVar = this.f332324i;
        List<Pair> listC = s15.a.c(cVar, false);
        HashMap map = new HashMap();
        if (listC == null || ((ArrayList) listC).size() <= 0) {
            m2.s("MicroMsg.MEChattingMgr", "getVisibleMetaDict failed", null);
            return map;
        }
        for (Pair pair : listC) {
            sp.b bVar = ((j8) ((hx4.h0) cVar.f315255c.a(hx4.h0.class))).f187591x;
            Object first = pair.first;
            o.f(first, "first");
            i8 i8Var = (i8) first;
            com.tencent.mm.ui.chatting.component.i8 i8Var2 = (com.tencent.mm.ui.chatting.component.i8) bVar;
            i8Var2.getClass();
            LinkedList linkedList = new LinkedList();
            j8 j8Var = i8Var2.f187538b;
            if (((Boolean) ((g8) j8Var.f187585r).invoke(i8Var)).booleanValue()) {
                List listC2 = s.f357820a.c(i8Var);
                ArrayList arrayList = new ArrayList(d0.q(listC2, 10));
                int i16 = 0;
                for (Object obj : listC2) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        c0.p();
                        throw null;
                    }
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(i8Var.getMsgId());
                    sb6.append('_');
                    sb6.append(i16);
                    arrayList.add(sb6.toString());
                    i16 = i17;
                }
                linkedList.addAll(arrayList);
            } else if (((Boolean) ((u7) j8Var.f187584q).invoke(i8Var)).booleanValue()) {
                linkedList.add(String.valueOf(i8Var.getMsgId()));
            }
            boolean zIsEmpty = linkedList.isEmpty();
            Collection<String> collectionC = linkedList;
            if (zIsEmpty) {
                collectionC = b0.c("");
            }
            for (String str : collectionC) {
                if (z16) {
                    RectF rectFD = s15.a.d((i8) pair.first, str, true, cVar, this.f332325m);
                    bVarA = rectFD != null ? s15.a.a((i8) pair.first, str, "", rectFD) : null;
                } else {
                    bVarA = s15.a.a((i8) pair.first, str, "", null);
                }
                if (bVarA != null) {
                    map.put(String.valueOf(((i8) pair.first).getMsgId()), bVarA);
                }
            }
        }
        return map;
    }

    @Override // ek0.c
    public void K() {
        ((q) ((c3) bv4.n0.c(c3.class))).da("ME");
    }

    @Override // ek0.c
    public void L(MBBuildConfig config) {
        o.g(config, "config");
        String name = r15.a.class.getName();
        String str = z.f182616a;
        config.f139128e.add(name);
    }

    public final void N(p15.b meta, int i16) {
        f0 f0Var;
        o.g(meta, "meta");
        if (S()) {
            m2.j("MicroMsg.MEChattingMgr", "[ME] forceMagicEggStop, meta = " + meta + ", reason = " + i16, null);
            String strA = new hk0.a(meta.f323708a, meta.f323709b, meta.f323710c, i16).a();
            e0 e0Var = this.f221844f;
            if (e0Var != null) {
                ((r0) e0Var).o("OnClientEvent", strA);
                Q();
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.e("MicroMsg.MEChattingMgr", "forceMagicEggStop without biz", null);
            }
        }
    }

    public void O() {
        ((q) ((c3) bv4.n0.c(c3.class))).fa("ME");
    }

    public final void P() {
        if (this.f221844f != null) {
            return;
        }
        m2.j("MicroMsg.MEChattingMgr", "[ME] prepare biz ok: " + M(), null);
        Q();
    }

    public final void Q() {
        Handler handler = this.f332328p;
        Runnable runnable = this.f332335w;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, ((Number) ((n) this.f332336x).getValue()).longValue());
    }

    public final void R(p15.b bVar, boolean z16, p15.a aVar) {
        f0 f0Var;
        m2.j("MicroMsg.MEChattingMgr", "[ME]: sendMagicEgg: " + bVar + ", " + z16 + ", " + aVar, null);
        if (z16 && this.f332331s) {
            m2.s("MicroMsg.MEChattingMgr", "[ME]: only one clickable in a session", null);
            return;
        }
        if (z16) {
            this.f332331s = true;
        }
        String strA = new hk0.c(bVar.f323708a, bVar.f323709b, bVar.f323710c, z16, aVar.a()).a();
        e0 e0Var = this.f221844f;
        if (e0Var != null) {
            WeakReference weakReference = kx4.l.f294538q;
            kx4.l lVar = weakReference != null ? (kx4.l) weakReference.get() : null;
            if (lVar != null) {
                int paddingTop = lVar.f186947d.o().getPaddingTop();
                nx4.c cVar = this.f332324i;
                e0.j(e0Var, "GameGlobal.backgroudParentTopInset=" + is4.a.c(cVar.g(), eo.a.c(cVar.g()) + paddingTop) + ";GameGlobal.androidTipsBarHeight=" + is4.a.c(cVar.g(), paddingTop) + ';', null, 2, null);
            }
            ((r0) e0Var).o("OnClientEvent", strA);
            Q();
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("MicroMsg.MEChattingMgr", "sendMagicEgg without biz", null);
        }
    }

    public final boolean S() {
        p15.b bVar = this.f332330r;
        p15.b bVar2 = p15.b.f323707d;
        p15.b bVar3 = p15.b.f323707d;
        if (o.b(bVar, bVar3)) {
            return false;
        }
        this.f332325m.f64649d = MEHolderView.f64648h;
        Handler handler = this.f332328p;
        handler.removeCallbacks(this.f332333u);
        handler.removeCallbacks(this.f332334v);
        this.f332332t.clear();
        a aVar = this.f332329q;
        if (aVar != null) {
            p15.b bVar4 = this.f332330r;
            m2.j("MicroMsg.EggMgr", "onEnd: %s, %s", bVar4.f323709b, bVar4.f323708a);
            c9 c9Var = ((v8) aVar).f190252a;
            c9Var.f186903s = false;
            c9Var.f186894j = false;
            c9Var.f186902r = null;
        }
        this.f332330r = bVar3;
        this.f332331s = false;
        return true;
    }
}
