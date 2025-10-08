package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GameCenterOperationEvent;
import com.tencent.mm.ui.chatting.AppBrandServiceChattingUI;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import com.tencent.mm.ui.chatting.view.ChattingAvatarImageView;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.neattextview.textview.layout.NeatLayout;
import java.util.Map;
import java.util.concurrent.Future;

/* loaded from: classes7.dex */
public abstract class a0 {

    /* renamed from: d */
    public q0 f190461d;

    /* renamed from: e */
    public r55.r f190462e;

    /* renamed from: f */
    public r0 f190463f;

    /* renamed from: h */
    public com.tencent.mm.ui.chatting.n5 f190465h;

    /* renamed from: i */
    public com.tencent.mm.ui.chatting.p5 f190466i;

    /* renamed from: m */
    public com.tencent.mm.ui.chatting.o5 f190467m;

    /* renamed from: n */
    public com.tencent.mm.ui.chatting.c6 f190468n;

    /* renamed from: o */
    public com.tencent.mm.ui.chatting.u5 f190469o;

    /* renamed from: p */
    public com.tencent.mm.ui.chatting.x5 f190470p;

    /* renamed from: q */
    public com.tencent.mm.ui.chatting.q5 f190471q;

    /* renamed from: g */
    public boolean f190464g = false;

    /* renamed from: r */
    public Future f190472r = null;

    public static boolean F(String str) {
        return !(com.tencent.mm.storage.d3.q4(str) || com.tencent.mm.storage.d3.K3(str) || nt0.b2.E(str) || nt0.b2.S(str)) || com.tencent.mm.storage.d3.E4(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean H(com.tencent.mm.storage.i8 r15, nx4.c r16) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.a0.H(com.tencent.mm.storage.i8, nx4.c):boolean");
    }

    public static void O(nx4.c cVar, com.tencent.mm.storage.i8 i8Var, int i16) {
        if (cVar == null || i8Var == null) {
            return;
        }
        com.tencent.mm.ui.chatting.manager.i iVar = cVar.f315255c;
        bu0.a1.d(i8Var, ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) iVar.a(hx4.g.class))).f187073p, ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) iVar.a(hx4.g.class))).r0(), i16);
    }

    public static void P(ImageView imageView, String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            imageView.setImageResource(R.drawable.bhm);
        } else {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(imageView, str);
        }
    }

    public static void Q(ImageView imageView, String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            imageView.setImageResource(R.drawable.bgo);
        } else {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ga(imageView, str);
        }
    }

    public static void f(Intent intent, String str) {
        if (intent == null || !com.tencent.mm.storage.d3.H4(str)) {
            return;
        }
        intent.putExtra(com.tencent.mm.ui.x2.f199149r, true);
    }

    public static void m(int i16, CharSequence charSequence, MMNeat7extView mMNeat7extView, boolean z16, com.tencent.mm.storage.i8 i8Var, h0 h0Var) throws Exception {
        rb5.a aVarI;
        int i17;
        Map mapC;
        if (i16 == 0 || charSequence == null || charSequence.length() != mMNeat7extView.a().length() || (aVarI = mMNeat7extView.i((int) (((mMNeat7extView.getContext().getResources().getDimensionPixelSize(R.dimen.sa) / js4.e.f284028g) - mMNeat7extView.getPaddingLeft()) - mMNeat7extView.getPaddingRight()), Integer.MAX_VALUE)) == null || (i17 = ((NeatLayout) aVarI).L) <= 0) {
            return;
        }
        int iG = i17 <= 2 ? ((rb5.c) aVarI).g(0, (int) ((mMNeat7extView.getContext().getResources().getDimensionPixelSize(R.dimen.sa) / 2) * js4.e.f284028g)) : ((rb5.c) aVarI).g(2, 0.0f);
        if (iG < 1 || iG >= charSequence.length()) {
            return;
        }
        String string = mMNeat7extView.getContext().getString(R.string.w_);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = mMNeat7extView.getContext();
        int textSize = (int) mMNeat7extView.getTextSize();
        ((w90.e) xVar).getClass();
        SpannableString spannableStringU = com.tencent.mm.pluginsdk.ui.span.a0.u(context, charSequence, textSize, 1, null, null, z16);
        SpannableString spannableStringValueOf = SpannableString.valueOf(string);
        f0 f0Var = new f0(1, null, h0Var);
        spannableStringValueOf.setSpan(f0Var, 0, string.length(), 17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) spannableStringU);
        spannableStringBuilder.delete(iG, spannableStringU.length());
        spannableStringBuilder.append((CharSequence) "...");
        spannableStringBuilder.append((CharSequence) spannableStringValueOf);
        SpannableString spannableString = new SpannableString(spannableStringBuilder.subSequence(0, spannableStringBuilder.length()));
        mMNeat7extView.c(spannableString, TextView.BufferType.SPANNABLE, null);
        if (i8Var != null) {
            spannableString.removeSpan(f0Var);
            h0Var.a(spannableString);
            if (i16 == 2 && nt0.s9.i(i8Var) == 0) {
                int i18 = iG + 2;
                if (com.tencent.mm.sdk.platformtools.x8.K0(i8Var.G) || (mapC = com.tencent.mm.sdk.platformtools.da.c(i8Var.G, "msgsource", null)) == null) {
                    return;
                }
                mapC.put(".msgsource.sec_msg_node.clip-len", String.valueOf(i18));
                nt0.s9.N(i8Var, nt0.s9.H(mapC), true);
            }
        }
    }

    public static String p(nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        String strV = cVar.v();
        return com.tencent.mm.storage.d3.E4(strV) ? nt0.g9.s(i8Var.j()) : strV;
    }

    public static String r(com.tencent.mm.storage.i8 i8Var, boolean z16, boolean z17) {
        String strD0 = null;
        if (i8Var == null) {
            return null;
        }
        if (i8Var.J0() == 1) {
            return nt0.w1.s();
        }
        if (z16) {
            strD0 = nt0.g9.s(i8Var.j());
        } else if (z17) {
            strD0 = i8Var.D0();
        }
        return com.tencent.mm.sdk.platformtools.x8.K0(strD0) ? i8Var.V0() : strD0;
    }

    public static int u(com.tencent.mm.pluginsdk.ui.span.x0 x0Var) {
        int type = x0Var.getType();
        if (type == 1 || type == 27 || type == 30) {
            return 2;
        }
        if (type == 45) {
            return 6;
        }
        if (type == 58) {
            return 5;
        }
        if (type == 60) {
            return 7;
        }
        if (type != 24) {
            return type != 25 ? 0 : 3;
        }
        return 4;
    }

    public void A(nx4.c cVar, com.tencent.mm.storage.i8 i8Var, final int i16, boolean z16, final String str, boolean z17, final String str2, final int i17, final kj1.w wVar) {
        final int i18 = cVar.A() ? 2 : 1;
        final String strV = cVar.A() ? cVar.v() : "0";
        final String strW = w(cVar, i8Var);
        final String str3 = i8Var.P0() + "";
        final String strBa = ((kj1.y) ((kj1.x) bv4.n0.c(kj1.x.class))).Ba();
        ((kj1.y) ((kj1.x) bv4.n0.c(kj1.x.class))).getClass();
        final long jMax = Math.max(kj1.v.f290546n, 1);
        int i19 = z17 ? 65 : 34;
        if (!z16) {
            mh4.e3.d(i16, str2, i19, 0, "", strBa, str3, strW, i18, strV, jMax, str.length(), i17, "", "", -1, 0);
        } else {
            final int i26 = i19;
            ((rd5.t0) rd5.t0.f344539d).g(new Runnable() { // from class: com.tencent.mm.ui.chatting.viewitems.a0$$a
                @Override // java.lang.Runnable
                public final void run() {
                    int i27 = i16;
                    String str4 = str2;
                    int i28 = i26;
                    String str5 = strBa;
                    String str6 = str3;
                    String str7 = strW;
                    int i29 = i18;
                    String str8 = strV;
                    long j16 = jMax;
                    int i36 = i17;
                    kj1.w wVar2 = wVar;
                    String str9 = str;
                    if (wVar2 != null) {
                        mh4.e3.d(i27, str4, i28, 1, wVar2.f290550c, str5, str6, str7, i29, str8, j16, str9.length(), i36, wVar2.f290548a, wVar2.f290551d, wVar2.f290549b, wVar2.f290552e);
                    } else {
                        kj1.w wVarAa = ((kj1.y) ((kj1.x) bv4.n0.c(kj1.x.class))).aa(str9);
                        mh4.e3.d(i27, str4, i28, 1, wVarAa.f290550c, str5, str6, str7, i29, str8, j16, str9.length(), i36, wVarAa.f290548a, wVarAa.f290551d, wVarAa.f290549b, wVarAa.f290552e);
                    }
                }
            });
        }
    }

    public abstract View B(LayoutInflater layoutInflater, View view);

    public void C(nx4.c cVar, View view, Object obj) {
        view.setTag(obj);
        if (this.f190469o == null) {
            this.f190469o = new com.tencent.mm.ui.chatting.u5(cVar);
        }
        view.setOnClickListener(this.f190469o);
    }

    public void D(g0 g0Var, com.tencent.mm.storage.i8 i8Var) {
        ProgressBar progressBar = g0Var.uploadingPB;
        if (progressBar == null) {
            return;
        }
        progressBar.setTag(R.id.bpk, null);
        Future future = this.f190472r;
        if (future != null) {
            future.cancel(false);
        }
        g0Var.uploadingPB.setVisibility(8);
        g0Var.uploadingPB.setTag(R.id.bpi, Long.valueOf(i8Var.getCreateTime()));
    }

    public boolean E(hx4.w wVar, long j16) {
        if (j16 <= 0) {
            return false;
        }
        com.tencent.mm.ui.chatting.adapter.k kVar = (com.tencent.mm.ui.chatting.adapter.k) wVar;
        long j17 = kVar.f186780p0;
        if (j17 == kVar.Z) {
            kVar.f186780p0 = 0L;
            int count = kVar.getCount() - 1;
            while (true) {
                if (-1 < count) {
                    com.tencent.mm.storage.i8 item = kVar.getItem(count);
                    if ((item != null && item.J0() == 1) && (item.F & 4) != 4) {
                        kVar.f186780p0 = item.getMsgId();
                        break;
                    }
                    count--;
                } else {
                    break;
                }
            }
            j17 = kVar.f186780p0;
        }
        return j17 == j16;
    }

    public boolean G() {
        return this instanceof g4;
    }

    public abstract boolean I();

    public boolean J() {
        return !(this instanceof h1);
    }

    public abstract boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var);

    public boolean L(MenuItem menuItem, nx4.c cVar, gt gtVar) {
        return false;
    }

    public abstract boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var);

    public abstract boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var);

    public void R(g0 g0Var, com.tencent.mm.storage.i8 i8Var, String str, boolean z16, nx4.c cVar, com.tencent.mm.ui.chatting.a6 a6Var) {
        S(g0Var, i8Var, str, true, z16, cVar, a6Var);
    }

    public void S(g0 g0Var, com.tencent.mm.storage.i8 i8Var, String str, boolean z16, boolean z17, nx4.c cVar, com.tencent.mm.ui.chatting.a6 a6Var) {
        int i16;
        if (i8Var.J0() == 1) {
            int iS0 = i8Var.S0();
            if (iS0 == 1 || iS0 == 2 || iS0 == 3 || iS0 == 4) {
                i16 = -1;
            } else if (iS0 != 5) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItem", "getMsgStateResId: not found this state", null);
                i16 = -1;
            } else {
                i16 = R.drawable.b3i;
            }
            if (i16 != -1) {
                V(g0Var, false, z16);
            }
            ImageView imageView = g0Var.stateIV;
            if (imageView == null) {
                return;
            }
            imageView.setTag(new gt(i8Var, z17, g0Var, str));
            ImageView imageView2 = g0Var.stateIV;
            if (this.f190471q == null) {
                this.f190471q = new c0(this, cVar, a6Var);
            }
            imageView2.setOnClickListener(this.f190471q);
            if (i16 == -1) {
                g0Var.stateIV.setVisibility(8);
                return;
            }
            g0Var.stateIV.setImageResource(i16);
            g0Var.stateIV.setVisibility(0);
            g0Var.stateIV.setContentDescription(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.gza));
        }
    }

    public void T(g0 g0Var, CharSequence charSequence) {
        TextView textView;
        if (g0Var == null || (textView = g0Var.userTV) == null) {
            return;
        }
        if (charSequence == null) {
            textView.setVisibility(8);
            return;
        }
        textView.setEllipsize(TextUtils.TruncateAt.END);
        g0Var.userTV.setText(charSequence);
        g0Var.userTV.setVisibility(0);
    }

    public boolean U(int i16) {
        return true;
    }

    public void V(g0 g0Var, boolean z16, boolean z17) {
        if (g0Var.uploadingPB == null) {
            return;
        }
        if (!z16) {
            g0Var.uploadingPB.setTag(R.id.bpk, Boolean.FALSE);
            Future future = this.f190472r;
            if (future != null) {
                future.cancel(false);
            }
            g0Var.uploadingPB.setVisibility(8);
            return;
        }
        if (!z17) {
            g0Var.uploadingPB.setVisibility(0);
            g0Var.uploadingPB.setTag(R.id.bpk, Boolean.TRUE);
            return;
        }
        Object tag = g0Var.uploadingPB.getTag(R.id.bpi);
        if (tag != null && ((Long) tag).longValue() < nt0.kc.c() - 1000) {
            g0Var.uploadingPB.setVisibility(0);
            g0Var.uploadingPB.setTag(R.id.bpk, Boolean.TRUE);
            return;
        }
        Object tag2 = g0Var.uploadingPB.getTag(R.id.bpk);
        if (tag2 != null && ((Boolean) tag2).booleanValue()) {
            g0Var.uploadingPB.setVisibility(0);
            return;
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        d0 d0Var = new d0(this, g0Var);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        this.f190472r = t0Var.z(d0Var, 1000L, false);
    }

    public boolean W() {
        return this instanceof t2;
    }

    public boolean X() {
        return !(this instanceof h1);
    }

    public boolean Y(nx4.c cVar) {
        if (I()) {
            return false;
        }
        return cVar.B() || ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) cVar.f315255c.a(hx4.g.class))).f187075r;
    }

    public com.tencent.mm.storage.d8 g(com.tencent.mm.storage.i8 i8Var, Context context, nx4.p pVar) {
        return null;
    }

    public boolean h(nx4.c cVar, com.tencent.mm.pluginsdk.model.app.m mVar) {
        vt2.b1 b1VarA = vt2.a1.a();
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        Activity activityG = cVar.g();
        ((cs.c) i0Var).getClass();
        if (com.tencent.mm.pluginsdk.model.app.w.p(activityG, mVar) || b1VarA == null) {
            return false;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(mVar.Q)) {
            boolean zAa = ((m70.c) ((n70.y) bv4.n0.c(n70.y.class))).aa(cVar.g(), mVar.Q);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItem", "oversea game info and gpdownload url is not empty, jump to google play directy:[%s], jump result: [%b]", mVar.Q, Boolean.valueOf(zAa));
            if (zAa) {
                return true;
            }
        }
        int i16 = cVar.B() ? 2 : 1;
        GameCenterOperationEvent gameCenterOperationEvent = new GameCenterOperationEvent();
        dl.je jeVar = gameCenterOperationEvent.f51702g;
        jeVar.f213270a = 2;
        jeVar.f213275f = i16;
        jeVar.f213272c = mVar.field_appId;
        jeVar.f213271b = cVar.g();
        gameCenterOperationEvent.e();
        ((com.tencent.mm.plugin.game.h0) b1VarA).ga(cVar.g(), mVar.field_appId, 1, i16, i16);
        return true;
    }

    public void i(g0 g0Var, int i16, nx4.c cVar, com.tencent.mm.storage.i8 msg) {
        vj.o oVarP0;
        if (cVar.s() == null || !cVar.s().o2() || (oVarP0 = ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) cVar.f315255c.a(hx4.g.class))).p0()) == null || !oVarP0.V0()) {
            return;
        }
        int count = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).getCount();
        long j16 = ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) cVar.f315255c.a(hx4.g.class))).f187073p;
        ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) cVar.f315255c.a(hx4.g.class))).r0();
        com.tencent.mm.storage.d3 talker = cVar.s();
        long j17 = bu0.a1.f17782j;
        int i17 = bu0.a1.f17783k;
        int i18 = bu0.a1.f17784l;
        bu0.j jVar = bu0.j.f17871a;
        kotlin.jvm.internal.o.g(talker, "talker");
        kotlin.jvm.internal.o.g(msg, "msg");
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Object obj = bu0.j.f17872b;
            if (((com.tencent.mm.sdk.platformtools.u2) obj).get(Long.valueOf(msg.getMsgId())) != null) {
                Object obj2 = ((com.tencent.mm.sdk.platformtools.u2) obj).get(Long.valueOf(msg.getMsgId()));
                kotlin.jvm.internal.o.f(obj2, "get(...)");
                if (jCurrentTimeMillis - ((Number) obj2).longValue() < 1000) {
                    return;
                }
            }
            ((com.tencent.mm.sdk.platformtools.u2) obj).put(Long.valueOf(msg.getMsgId()), Long.valueOf(jCurrentTimeMillis));
            ((rd5.t0) rd5.t0.f344539d).h(new bu0.i(talker, msg, i16, count, j17, i17, i18), "BizServicesReportThread");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.BizChattingItemReportHelper", e16, "reportServiceMsgExpose exception", new Object[0]);
        }
    }

    public abstract void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str);

    public void k(g0 g0Var, nx4.c cVar, String str, com.tencent.mm.storage.i8 i8Var) {
        gt gtVar;
        String str2;
        com.tencent.mm.ui.chatting.sa saVar;
        Bitmap bitmap;
        String str3 = str;
        if (g0Var.avatarIV == null) {
            return;
        }
        if (str3 == null || (str3.equals(cVar.v()) && cVar.A())) {
            str3 = "";
        }
        if (nt0.b2.B(str3) && !str3.equals(nt0.b2.f314110p[0])) {
            g0Var.avatarIV.setVisibility(8);
            return;
        }
        if (i8Var != null && !com.tencent.mm.sdk.platformtools.x8.K0(i8Var.U1())) {
            com.tencent.mm.modelavatar.e eVar = new com.tencent.mm.modelavatar.e();
            eVar.f66334a = false;
            eVar.f66335b = 0.1f;
            gtVar = new gt(str3, cVar.B() ? cVar.v() : null);
            gtVar.f191166x = i8Var.U1();
            gtVar.f191167y = i8Var.T1();
            rt.z zVar = (rt.z) bv4.n0.c(rt.z.class);
            ChattingAvatarImageView chattingAvatarImageView = g0Var.avatarIV;
            String strU1 = i8Var.U1();
            ((com.tencent.mm.feature.avatar.w) zVar).getClass();
            if (chattingAvatarImageView != null) {
                Drawable drawable = chattingAvatarImageView.getDrawable();
                com.tencent.mm.pluginsdk.ui.z zVar2 = (drawable == null || !(drawable instanceof com.tencent.mm.pluginsdk.ui.z)) ? new com.tencent.mm.pluginsdk.ui.z(strU1) : (com.tencent.mm.pluginsdk.ui.z) drawable;
                com.tencent.mm.pluginsdk.ui.y yVar = zVar2.f181640r;
                if (yVar != null) {
                    yVar.f181638f = eVar;
                }
                if (zVar2.f181641s != R.drawable.bgm || yVar == null || (bitmap = yVar.f181637e) == null || bitmap.isRecycled()) {
                    zVar2.f181641s = R.drawable.bgm;
                    Bitmap bitmapX = com.tencent.mm.sdk.platformtools.x.X(R.drawable.bgm);
                    if (yVar != null) {
                        yVar.f181637e = bitmapX;
                        yVar.f181637e = yVar.a(bitmapX);
                    }
                }
                zVar2.a(strU1);
                chattingAvatarImageView.setImageDrawable(zVar2);
                chattingAvatarImageView.invalidate();
                com.tencent.mm.pluginsdk.ui.u.d(chattingAvatarImageView, strU1);
            }
            if (bu0.a0.y0(i8Var)) {
                bu0.e0 e0VarMa = bu0.x2.Ma();
                if (!e0VarMa.f17814f && bv4.n0.c(com.tencent.mm.plugin.appbrand.service.h4.class) != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizKFService", "checkAndPreloadKFGuideAppBrand", null);
                    e0VarMa.f17814f = true;
                    ((com.tencent.mm.plugin.appbrand.service.h4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.h4.class)).ze(com.tencent.mm.plugin.appbrand.service.r5.C);
                }
            }
        } else if (i8Var != null && ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) cVar.f315255c.a(hx4.g.class))).f187075r) {
            gtVar = new gt(i8Var.D0(), (String) null);
            hx4.g gVar = (hx4.g) cVar.f315255c.a(hx4.g.class);
            vu0.a aVarB = vu0.a.b();
            cu0.a0 a0VarD0 = ((com.tencent.mm.ui.chatting.component.biz.a) gVar).f187066f.D0(i8Var.D0());
            String str4 = a0VarD0 != null ? a0VarD0.field_headImageUrl : null;
            ChattingAvatarImageView chattingAvatarImageView2 = g0Var.avatarIV;
            com.tencent.mm.ui.chatting.adapter.k kVar = (com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class));
            if (kVar.Y == null) {
                kVar.N0();
            }
            aVarB.h(str4, chattingAvatarImageView2, kVar.Y);
        } else if (i8Var != null && i8Var.J0() == 0 && cVar.f315255c.a(hx4.a.class) != null && !com.tencent.mm.sdk.platformtools.x8.K0(((hx4.a) cVar.f315255c.a(hx4.a.class)).D())) {
            gtVar = new gt(str3, (String) null);
            vu0.a aVarB2 = vu0.a.b();
            String strD = ((hx4.a) cVar.f315255c.a(hx4.a.class)).D();
            ChattingAvatarImageView chattingAvatarImageView3 = g0Var.avatarIV;
            com.tencent.mm.ui.chatting.adapter.k kVar2 = (com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class));
            if (kVar2.Y == null) {
                kVar2.N0();
            }
            aVarB2.h(strD, chattingAvatarImageView3, kVar2.Y);
        } else if (i8Var == null || i8Var.J0() != 1 || cVar.s() == null || !cVar.s().q2() || cVar.f315255c.a(hx4.g.class) == null || !((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) cVar.f315255c.a(hx4.g.class))).l0()) {
            gtVar = new gt(str3, cVar.B() ? cVar.v() : null);
            P(g0Var.avatarIV, str3);
        } else {
            gtVar = new gt(((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) cVar.f315255c.a(hx4.g.class))).s0());
            wu0.f fVar = new wu0.f();
            fVar.f417294o = R.raw.default_avatar;
            fVar.f417299t = true;
            wu0.g gVarA = fVar.a();
            vu0.a aVarB3 = vu0.a.b();
            ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) cVar.f315255c.a(hx4.g.class))).getClass();
            com.tencent.wechat.mm.biz.b bVar = bu0.v0.f17960d;
            if (bVar == null || !bVar.f203057p || com.tencent.mm.sdk.platformtools.x8.K0(bVar.f203052h)) {
                Object[] objArr = new Object[3];
                objArr[0] = Boolean.valueOf(bVar == null);
                objArr[1] = bVar == null ? "null" : Boolean.valueOf(bVar.f203057p);
                objArr[2] = bVar != null ? bVar.f203052h : "null";
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.BizComponent", "acctResp is illegal, acctResp is null: %b, interactive_identity: %b, headimgurl: %s", objArr);
                str2 = "";
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.BizComponent", "acctResp is valid, biz: %s, acctResp.interactive_identity: %s, acctResp.headimgurl: %s", bVar.f203049e, Boolean.valueOf(bVar.f203057p), bVar.f203052h);
                str2 = bVar.f203052h;
            }
            aVarB3.h(str2, g0Var.avatarIV, gVarA);
        }
        g0Var.avatarIV.setVisibility(0);
        g0Var.avatarIV.setTag(gtVar);
        g0Var.avatarIV.setTagUsername(str3);
        g0Var.avatarIV.setTagTalker(cVar.v());
        if (com.tencent.mm.storage.d3.A4(cVar.v())) {
            g0Var.avatarIV.setTagScene(2);
        } else {
            g0Var.avatarIV.setTagScene(1);
        }
        if (!this.f190464g) {
            this.f190464g = true;
            if (!(cVar.f315264l instanceof AppBrandServiceChattingUI.AppBrandServiceChattingFmUI) && !nt0.b2.J(cVar.v())) {
                if (i8Var == null || com.tencent.mm.sdk.platformtools.x8.K0(i8Var.U1())) {
                    this.f190465h = new com.tencent.mm.ui.chatting.n5(cVar);
                    this.f190466i = new com.tencent.mm.ui.chatting.p5(cVar);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItem", "attachAvatarClickListener: getBizKfWorker:%s", i8Var.U1());
                    this.f190465h = new com.tencent.mm.ui.chatting.m5(cVar);
                }
                g0Var.avatarIV.setOnClickListener(this.f190465h);
                g0Var.avatarIV.setOnLongClickListener(this.f190466i);
            }
        }
        ChattingAvatarImageView chattingAvatarImageView4 = g0Var.avatarIV;
        if (this.f190467m == null) {
            this.f190467m = new com.tencent.mm.ui.chatting.o5(cVar);
        }
        chattingAvatarImageView4.setOnDoubleClickListener(this.f190467m);
        if (com.tencent.mm.ui.chatting.g5.b()) {
            ChattingAvatarImageView chattingAvatarImageView5 = g0Var.avatarIV;
            com.tencent.mm.ui.chatting.f5 f5Var = com.tencent.mm.ui.chatting.g5.f188566b;
            if (chattingAvatarImageView5 == null || f5Var == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OnHoverCompatibleHelper", "view or callback is null.", null);
            } else {
                synchronized (com.tencent.mm.ui.chatting.sa.class) {
                    if (com.tencent.mm.ui.chatting.sa.f190149b == null) {
                        com.tencent.mm.ui.chatting.sa.f190149b = new com.tencent.mm.ui.chatting.sa();
                    }
                    saVar = com.tencent.mm.ui.chatting.sa.f190149b;
                }
                if (saVar.f190150a == null) {
                    saVar.f190150a = new com.tencent.mm.ui.chatting.qa(f5Var);
                }
                Object obj = saVar.f190150a;
                if (obj != null && (obj instanceof View.OnHoverListener)) {
                    chattingAvatarImageView5.setOnHoverListener((View.OnHoverListener) obj);
                }
            }
        }
        ChattingAvatarImageView chattingAvatarImageView6 = g0Var.avatarIV;
        StringBuilder sb6 = new StringBuilder();
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        sb6.append(nt0.x1.c(str3));
        sb6.append(cVar.g().getString(R.string.a6x));
        chattingAvatarImageView6.setContentDescription(sb6.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l(com.tencent.mm.ui.chatting.viewitems.g0 r9, nx4.c r10, com.tencent.mm.storage.i8 r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.a0.l(com.tencent.mm.ui.chatting.viewitems.g0, nx4.c, com.tencent.mm.storage.i8, java.lang.String):void");
    }

    public void n(nx4.c cVar, rn0.q qVar, com.tencent.mm.storage.i8 i8Var) {
        vt2.b1 b1VarA = vt2.a1.a();
        if (b1VarA != null) {
            int i16 = cVar.B() ? 2 : 1;
            String strP = p(cVar, i8Var);
            com.tencent.mm.pluginsdk.ui.tools.k0 k0Var = (com.tencent.mm.pluginsdk.ui.tools.k0) qVar.x(com.tencent.mm.pluginsdk.ui.tools.k0.class);
            ((com.tencent.mm.plugin.game.h0) b1VarA).ma(cVar.g(), qVar.f347415d, strP, qVar.f347435i, i16, qVar.W, i8Var.P0(), cVar.v(), k0Var != null ? k0Var.f181291b : 0);
        }
    }

    public com.tencent.mm.ui.chatting.x5 o(nx4.c cVar) {
        if (this.f190470p == null) {
            this.f190470p = new com.tencent.mm.ui.chatting.x5(cVar);
        }
        return this.f190470p;
    }

    public q0 q(nx4.c cVar) {
        if (this.f190461d == null) {
            this.f190461d = new q0(this, cVar);
        }
        return this.f190461d;
    }

    public r0 s(nx4.c cVar) {
        if (this.f190463f == null) {
            BaseChattingUIFragment baseChattingUIFragment = cVar.f315264l;
            if (baseChattingUIFragment instanceof AppBrandServiceChattingUI.AppBrandServiceChattingFmUI) {
                AppBrandServiceChattingUI.AppBrandServiceChattingFmUI appBrandServiceChattingFmUI = (AppBrandServiceChattingUI.AppBrandServiceChattingFmUI) baseChattingUIFragment;
                appBrandServiceChattingFmUI.getClass();
                this.f190463f = new com.tencent.mm.ui.chatting.n0(appBrandServiceChattingFmUI, appBrandServiceChattingFmUI.f186525f, this);
            } else {
                this.f190463f = new r0(cVar, this);
            }
        }
        return this.f190463f;
    }

    public r55.r t(q0 q0Var) {
        if (this.f190462e == null) {
            this.f190462e = new s0(q0Var);
        }
        return this.f190462e;
    }

    public String v(nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        cu0.h hVar;
        String strV0 = i8Var.V0();
        hx4.g gVar = (hx4.g) cVar.f315255c.a(hx4.g.class);
        return (!((com.tencent.mm.ui.chatting.component.biz.a) gVar).f187075r || (hVar = ((com.tencent.mm.ui.chatting.component.biz.a) gVar).f187066f) == null) ? strV0 : hVar.field_bizChatServId;
    }

    public String w(nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        if (I()) {
            return cVar.r();
        }
        String strV = cVar.v();
        if (!Y(cVar)) {
            return strV;
        }
        if (!cVar.B()) {
            return i8Var != null ? i8Var.D0() : strV;
        }
        String strS = nt0.g9.s(i8Var.j());
        return (strS == null || strS.length() <= 0) ? strV : strS;
    }

    public com.tencent.mm.ui.chatting.c6 x(nx4.c cVar) {
        if (this.f190468n == null) {
            this.f190468n = new com.tencent.mm.ui.chatting.c6(cVar);
        }
        return this.f190468n;
    }

    public boolean y() {
        return !(this instanceof h1);
    }

    public void z(nx4.c cVar, com.tencent.mm.storage.i8 i8Var, int i16, boolean z16, String str, boolean z17, String str2, int i17) {
        A(cVar, i8Var, i16, z16, str, z17, str2, i17, null);
    }
}
