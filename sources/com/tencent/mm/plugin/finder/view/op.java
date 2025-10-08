package com.tencent.mm.plugin.finder.view;

import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.List;
import org.json.JSONException;
import wq4.ac1;
import wq4.al2;
import wq4.be1;
import wq4.ku1;
import wq4.sd1;
import wq4.th1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class op {

    /* renamed from: a, reason: collision with root package name */
    public static final op f124776a = new op();

    public final void a(tb2.e buContext, qb2.fd msg) throws Resources.NotFoundException {
        xd2.q qVar;
        xd2.q qVar2;
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(msg, "msg");
        if (!(msg instanceof qb2.vc) && !(msg instanceof qb2.w8) && !(msg instanceof qb2.y4)) {
            if (!(msg instanceof qb2.b7)) {
                return;
            }
            Object objB = msg.B();
            sd1 sd1Var = objB instanceof sd1 ? (sd1) objB : null;
            if (!(sd1Var != null && sd1Var.getInteger(5) == 1)) {
                return;
            }
        }
        al2 al2Var = new al2();
        qb2.nc ncVar = qb2.nc.f334681a;
        xd2.n nVar = qb2.nc.D;
        al2Var.set(7, Integer.valueOf((nVar == null || (qVar2 = nVar.f422707c) == null) ? 0 : qVar2.f422755k));
        xd2.n nVar2 = qb2.nc.D;
        al2Var.set(5, Integer.valueOf((nVar2 == null || (qVar = nVar2.f422707c) == null) ? 0 : qVar.f422755k));
        new i62.m0(i62.m0.f267338w.a(msg), buContext, al2Var, null).j();
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.daj);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        tw4.u7.f(com.tencent.mm.sdk.platformtools.a3.f181960a, string, fp.f124214a);
        String strT = msg.t();
        if (strT != null) {
            if (!(strT.length() > 0)) {
                strT = null;
            }
            if (strT != null) {
            }
        }
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        com.tencent.mm.plugin.finder.live.plugin.vf vfVar = k0Var != null ? (com.tencent.mm.plugin.finder.live.plugin.vf) k0Var.getPlugin(com.tencent.mm.plugin.finder.live.plugin.vf.class) : null;
        ((zd2.t4) buContext.a(zd2.t4.class)).f444085f.remove(msg);
        if (vfVar != null) {
            List list = ((zd2.t4) buContext.a(zd2.t4.class)).f444085f;
            kotlin.jvm.internal.o.f(list, "<get-msgList>(...)");
            com.tencent.mm.plugin.finder.live.plugin.vf.P1(vfVar, list, false, false, null, 14, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0708  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0714  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(int r28, tb2.e r29, kotlinx.coroutines.x0 r30, android.view.View r31, com.tencent.mm.plugin.finder.live.plugin.vf r32, android.view.View r33, android.view.MenuItem r34, int r35, qb2.fd r36) {
        /*
            Method dump skipped, instructions count: 1882
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.op.b(int, tb2.e, kotlinx.coroutines.x0, android.view.View, com.tencent.mm.plugin.finder.live.plugin.vf, android.view.View, android.view.MenuItem, int, qb2.fd):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x0626  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0684  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0690  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(int r28, tb2.e r29, kotlinx.coroutines.x0 r30, android.view.View r31, com.tencent.mm.plugin.finder.live.plugin.vf r32, android.view.View r33, android.view.MenuItem r34, int r35, qb2.fd r36) {
        /*
            Method dump skipped, instructions count: 1736
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.op.c(int, tb2.e, kotlinx.coroutines.x0, android.view.View, com.tencent.mm.plugin.finder.live.plugin.vf, android.view.View, android.view.MenuItem, int, qb2.fd):void");
    }

    public final void d(int i16, Context context, tb2.e buContext, kotlinx.coroutines.x0 x0Var, View view, com.tencent.mm.plugin.finder.live.plugin.vf commentPlugin, MenuItem menuItem, int i17, qb2.fd msg) {
        sd1 sd1Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(commentPlugin, "commentPlugin");
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        kotlin.jvm.internal.o.g(msg, "msg");
        int itemId = menuItem.getItemId();
        if (itemId == 163) {
            String strA = msg.a();
            if (strA == null || strA.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("LiveCommentPopupWindowItemClick", "goToFinderProfile finderUsername:" + strA, null);
                return;
            }
            boolean zV0 = commentPlugin.v0();
            com.tencent.mm.sdk.platformtools.m2.j("LiveCommentPopupWindowItemClick", "goToFinderProfile isLandscape:" + zV0, null);
            if (zV0) {
                Bundle bundle = new Bundle();
                bundle.putString("PORTRAIT_ACTION_KEY_FINDER_USERNAME", strA);
                com.tencent.mm.plugin.finder.live.plugin.i.q1(commentPlugin, "PORTRAIT_ACTION_GOTO_PROFILE_COMMENT", bundle, 0, 4, null);
                return;
            } else {
                qb2.d4 d4Var = qb2.d4.f334257a;
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                qb2.d4.k(d4Var, context, buContext, false, strA, ((jz) ((pp2.k9) zVar.a((AppCompatActivity) context).c(pp2.k9.class))).J3(), false, null, 96, null);
                return;
            }
        }
        if (itemId == 165 || itemId == 166) {
            o62.u.f316865a.k(x0Var, msg, view, buContext, context);
            return;
        }
        op opVar = f124776a;
        if (itemId == 170) {
            Object objB = msg.B();
            ac1 ac1Var = objB instanceof ac1 ? (ac1) objB : null;
            if (ac1Var != null) {
                opVar.h(context, ac1Var);
            }
            Object objB2 = msg.B();
            sd1Var = objB2 instanceof sd1 ? (sd1) objB2 : null;
            if (sd1Var != null) {
                opVar.i(context, sd1Var);
            }
            if (md2.k4.f304092a.A1()) {
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).Zb(13, msg);
                return;
            } else {
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).Qb(30, msg);
                return;
            }
        }
        if (itemId == 171) {
            Object objB3 = msg.B();
            ac1 ac1Var2 = objB3 instanceof ac1 ? (ac1) objB3 : null;
            if (ac1Var2 != null) {
                opVar.e(context, ac1Var2);
            }
            Object objB4 = msg.B();
            sd1Var = objB4 instanceof sd1 ? (sd1) objB4 : null;
            if (sd1Var != null) {
                opVar.f(context, sd1Var);
            }
            if (md2.k4.f304092a.A1()) {
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).Zb(14, msg);
                return;
            } else {
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).Qb(31, msg);
                return;
            }
        }
        aj0.c cVar = commentPlugin.f108687p;
        switch (itemId) {
            case 154:
                com.tencent.mm.sdk.platformtools.m2.j("LiveCommentPopupWindowItemClick", "[LONGCLICK_MENU_FINDER_LIVE_REPLY],riskControlEnableComment:" + ((zd2.v0) buContext.a(zd2.v0.class)).f444214s + ",enableLiveRoomComment:" + ((zd2.v0) buContext.a(zd2.v0.class)).f444232v + ", enableCustomerComment:" + ((zd2.v0) buContext.a(zd2.v0.class)).f444226u, null);
                if (((zd2.v0) buContext.a(zd2.v0.class)).f444214s && ((zd2.v0) buContext.a(zd2.v0.class)).f444232v && ((zd2.v0) buContext.a(zd2.v0.class)).f444226u) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putBoolean("PARAM_IS_ENTERING_COMMENT", true);
                    qb2.vc vcVar = msg instanceof qb2.vc ? (qb2.vc) msg : null;
                    boolean zS = vcVar != null ? vcVar.s() : false;
                    if (!zS) {
                        th1 th1VarP = msg.p();
                        bundle2.putByteArray("PARAM_ENTER_COMMENT_AT_NAME", th1VarP != null ? th1VarP.toByteArray() : null);
                        bundle2.putLong("PARAM_ENTER_COMMENT_REPLY_MSG_SEQ", msg.l());
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("LiveCommentPopupWindowItemClick", "AnchorWelcomeAudienceNotify:" + zS, null);
                    cVar.statusChange(aj0.b.X, bundle2);
                } else {
                    tw4.u7.f(context, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.f47700eb4), kp.f124521a);
                }
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).Qb(4, msg);
                int iA = zd2.b2.G.a(msg.o());
                String strC = msg.C();
                if (strC == null) {
                    strC = "";
                }
                l(i16, 0, 4, iA, strC);
                return;
            case 155:
                Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("clipboard");
                kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                ((ClipboardManager) systemService).setText(msg.j());
                if (cVar.getLiveRole() == 0) {
                    yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
                    p0Var.getClass();
                    yc2.p0.Ma(p0Var, yc2.q3.f434373q, null, 0L, null, null, null, null, null, 252, null);
                }
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).Qb(5, msg);
                int iA2 = zd2.b2.G.a(msg.o());
                String strC2 = msg.C();
                if (strC2 == null) {
                    strC2 = "";
                }
                l(i16, 0, 5, iA2, strC2);
                return;
            case 156:
                a(buContext, msg);
                if (cVar.getLiveRole() == 0) {
                    ((yc2.p0) bv4.n0.c(yc2.p0.class)).lc(msg.a(), yc2.n1.f434153e);
                }
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).Qb(6, msg);
                int iA3 = zd2.b2.G.a(msg.o());
                String strC3 = msg.C();
                if (strC3 == null) {
                    strC3 = "";
                }
                l(i16, 0, 6, iA3, strC3);
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(android.content.Context r4, wq4.ac1 r5) {
        /*
            r3 = this;
            r0 = 0
            java.lang.String r1 = r5.getString(r0)
            r2 = 1
            if (r1 == 0) goto L11
            int r1 = r1.length()
            if (r1 != 0) goto Lf
            goto L11
        Lf:
            r1 = r0
            goto L12
        L11:
            r1 = r2
        L12:
            if (r1 != 0) goto L21
            com.tencent.mm.protobuf.g r1 = r5.getByteString(r2)
            if (r1 == 0) goto L1c
            r1 = r2
            goto L1d
        L1c:
            r1 = r0
        L1d:
            if (r1 == 0) goto L21
            r1 = r2
            goto L22
        L21:
            r1 = r0
        L22:
            if (r1 == 0) goto L25
            goto L26
        L25:
            r5 = 0
        L26:
            if (r5 == 0) goto L46
            java.lang.Class<com.tencent.mm.feature.emoji.api.n6> r1 = com.tencent.mm.feature.emoji.api.n6.class
            bv4.m r1 = bv4.n0.c(r1)
            com.tencent.mm.feature.emoji.api.n6 r1 = (com.tencent.mm.feature.emoji.api.n6) r1
            java.lang.String r0 = r5.getString(r0)
            kotlin.jvm.internal.o.d(r0)
            com.tencent.mm.protobuf.g r5 = r5.getByteString(r2)
            com.tencent.mm.feature.emoji.l2 r1 = (com.tencent.mm.feature.emoji.l2) r1
            com.tencent.mm.api.IEmojiInfo r5 = r1.fa(r0, r5)
            md2.k4 r0 = md2.k4.f304092a
            r0.F2(r4, r5)
        L46:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.op.e(android.content.Context, wq4.ac1):void");
    }

    public final void f(Context context, sd1 sd1Var) {
        String string = sd1Var.getString(6);
        boolean z16 = false;
        if (!(string == null || string.length() == 0)) {
            if (sd1Var.getByteString(7) != null) {
                z16 = true;
            }
        }
        if (!z16) {
            sd1Var = null;
        }
        if (sd1Var != null) {
            com.tencent.mm.feature.emoji.api.n6 n6Var = (com.tencent.mm.feature.emoji.api.n6) bv4.n0.c(com.tencent.mm.feature.emoji.api.n6.class);
            String string2 = sd1Var.getString(6);
            kotlin.jvm.internal.o.d(string2);
            md2.k4.f304092a.F2(context, ((com.tencent.mm.feature.emoji.l2) n6Var).fa(string2, sd1Var.getByteString(7)));
        }
    }

    public final void g(com.tencent.mm.plugin.finder.live.plugin.vf commentPlugin, ku1 msg) {
        kotlin.jvm.internal.o.g(commentPlugin, "commentPlugin");
        kotlin.jvm.internal.o.g(msg, "msg");
        if (commentPlugin.f108687p.getLiveRole() == 1) {
            lf0.g gVar = new lf0.g();
            gVar.h("content", msg.getString(2));
            gVar.o("msgtype", msg.getInteger(3));
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC, yc2.i4.f434014q, gVar.toString(), null, 4, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(android.content.Context r6, wq4.ac1 r7) {
        /*
            r5 = this;
            r0 = 0
            java.lang.String r1 = r7.getString(r0)
            r2 = 1
            if (r1 == 0) goto L11
            int r1 = r1.length()
            if (r1 != 0) goto Lf
            goto L11
        Lf:
            r1 = r0
            goto L12
        L11:
            r1 = r2
        L12:
            if (r1 != 0) goto L21
            com.tencent.mm.protobuf.g r1 = r7.getByteString(r2)
            if (r1 == 0) goto L1c
            r1 = r2
            goto L1d
        L1c:
            r1 = r0
        L1d:
            if (r1 == 0) goto L21
            r1 = r2
            goto L22
        L21:
            r1 = r0
        L22:
            r3 = 0
            if (r1 == 0) goto L26
            goto L27
        L26:
            r7 = r3
        L27:
            if (r7 == 0) goto L8a
            java.lang.Class<com.tencent.mm.feature.emoji.api.n6> r1 = com.tencent.mm.feature.emoji.api.n6.class
            bv4.m r4 = bv4.n0.c(r1)
            com.tencent.mm.feature.emoji.api.n6 r4 = (com.tencent.mm.feature.emoji.api.n6) r4
            java.lang.String r0 = r7.getString(r0)
            kotlin.jvm.internal.o.d(r0)
            com.tencent.mm.protobuf.g r7 = r7.getByteString(r2)
            com.tencent.mm.feature.emoji.l2 r4 = (com.tencent.mm.feature.emoji.l2) r4
            com.tencent.mm.api.IEmojiInfo r7 = r4.fa(r0, r7)
            java.lang.Class<com.tencent.mm.feature.emoji.api.v5> r0 = com.tencent.mm.feature.emoji.api.v5.class
            bv4.m r0 = bv4.n0.c(r0)
            com.tencent.mm.feature.emoji.api.v5 r0 = (com.tencent.mm.feature.emoji.api.v5) r0
            r2 = r7
            com.tencent.mm.storage.emotion.EmojiInfo r2 = (com.tencent.mm.storage.emotion.EmojiInfo) r2
            java.lang.String r4 = r2.getMd5()
            com.tencent.mm.feature.emoji.k0 r0 = (com.tencent.mm.feature.emoji.k0) r0
            com.tencent.mm.api.IEmojiInfo r0 = r0.fa(r4)
            if (r0 != 0) goto L7a
            bv4.m r0 = bv4.n0.c(r1)
            com.tencent.mm.feature.emoji.api.n6 r0 = (com.tencent.mm.feature.emoji.api.n6) r0
            java.lang.String r1 = r2.getMd5()
            java.lang.String r2 = "getMd5(...)"
            kotlin.jvm.internal.o.f(r1, r2)
            com.tencent.mm.feature.emoji.l2 r0 = (com.tencent.mm.feature.emoji.l2) r0
            r0.aa(r1, r7)
            java.lang.Class<com.tencent.mm.feature.emoji.api.z5> r0 = com.tencent.mm.feature.emoji.api.z5.class
            bv4.m r0 = bv4.n0.c(r0)
            com.tencent.mm.feature.emoji.api.z5 r0 = (com.tencent.mm.feature.emoji.api.z5) r0
            com.tencent.mm.feature.emoji.q0 r0 = (com.tencent.mm.feature.emoji.q0) r0
            r0.ya(r7)
        L7a:
            java.lang.Class<com.tencent.mm.feature.emoji.api.y5> r0 = com.tencent.mm.feature.emoji.api.y5.class
            bv4.m r0 = bv4.n0.c(r0)
            com.tencent.mm.feature.emoji.api.y5 r0 = (com.tencent.mm.feature.emoji.api.y5) r0
            r1 = 1000077(0xf428d, float:1.401406E-39)
            com.tencent.mm.feature.emoji.s0 r0 = (com.tencent.mm.feature.emoji.s0) r0
            r0.aa(r6, r7, r1, r3)
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.op.h(android.content.Context, wq4.ac1):void");
    }

    public final void i(Context context, sd1 sd1Var) {
        String string = sd1Var.getString(6);
        boolean z16 = false;
        if (!(string == null || string.length() == 0)) {
            if (sd1Var.getByteString(7) != null) {
                z16 = true;
            }
        }
        if (!z16) {
            sd1Var = null;
        }
        if (sd1Var != null) {
            com.tencent.mm.feature.emoji.api.n6 n6Var = (com.tencent.mm.feature.emoji.api.n6) bv4.n0.c(com.tencent.mm.feature.emoji.api.n6.class);
            String string2 = sd1Var.getString(6);
            kotlin.jvm.internal.o.d(string2);
            IEmojiInfo iEmojiInfoFa = ((com.tencent.mm.feature.emoji.l2) n6Var).fa(string2, sd1Var.getByteString(7));
            EmojiInfo emojiInfo = (EmojiInfo) iEmojiInfoFa;
            if (((com.tencent.mm.feature.emoji.k0) ((com.tencent.mm.feature.emoji.api.v5) bv4.n0.c(com.tencent.mm.feature.emoji.api.v5.class))).fa(emojiInfo.getMd5()) == null) {
                com.tencent.mm.feature.emoji.api.n6 n6Var2 = (com.tencent.mm.feature.emoji.api.n6) bv4.n0.c(com.tencent.mm.feature.emoji.api.n6.class);
                String md52 = emojiInfo.getMd5();
                kotlin.jvm.internal.o.f(md52, "getMd5(...)");
                ((com.tencent.mm.feature.emoji.l2) n6Var2).aa(md52, iEmojiInfoFa);
                ((com.tencent.mm.feature.emoji.q0) ((com.tencent.mm.feature.emoji.api.z5) bv4.n0.c(com.tencent.mm.feature.emoji.api.z5.class))).ya(iEmojiInfoFa);
            }
            ((com.tencent.mm.feature.emoji.s0) ((com.tencent.mm.feature.emoji.api.y5) bv4.n0.c(com.tencent.mm.feature.emoji.api.y5.class))).aa(context, iEmojiInfoFa, 1000077, null);
        }
    }

    public final void j(tb2.e eVar, com.tencent.mm.plugin.finder.live.plugin.vf vfVar, View view, th1 th1Var) {
        String username;
        xd2.q qVar;
        xd2.q qVar2;
        String username2;
        rj.l lVar = ((zd2.v0) eVar.a(zd2.v0.class)).f444191o2;
        int i16 = 0;
        FinderContact finderContact = (FinderContact) th1Var.getCustom(0);
        String str = "";
        if (finderContact == null || (username = finderContact.getUsername()) == null) {
            username = "";
        }
        Long l16 = (Long) lVar.get(username);
        if (System.currentTimeMillis() - (l16 == null ? 0L : l16.longValue()) < 10000) {
            tw4.u7.makeText(view.getContext(), view.getContext().getString(R.string.egh), 0).show();
            rj.l lVar2 = ((zd2.v0) eVar.a(zd2.v0.class)).f444191o2;
            FinderContact finderContact2 = (FinderContact) th1Var.getCustom(0);
            lVar2.put(finderContact2 != null ? finderContact2.getUsername() : null, Long.valueOf(System.currentTimeMillis()));
            return;
        }
        rj.l lVar3 = ((zd2.v0) eVar.a(zd2.v0.class)).f444191o2;
        FinderContact finderContact3 = (FinderContact) th1Var.getCustom(0);
        lVar3.put(finderContact3 != null ? finderContact3.getUsername() : null, Long.valueOf(System.currentTimeMillis()));
        i62.l0 l0Var = i62.m0.f267338w;
        xa1 xa1Var = new xa1();
        xa1Var.set(0, th1Var);
        be1 be1Var = new be1();
        FinderContact finderContact4 = (FinderContact) th1Var.getCustom(0);
        if (finderContact4 != null && (username2 = finderContact4.getUsername()) != null) {
            str = username2;
        }
        be1Var.set(0, ce3.p.a(str));
        xa1Var.set(4, com.tencent.mm.protobuf.g.b(be1Var.toByteArray()));
        xa1Var.set(1, 20001);
        xa1Var.set(2, md2.j4.f304079a.m());
        al2 al2Var = new al2();
        xd2.n nVar = qb2.nc.D;
        al2Var.set(7, Integer.valueOf((nVar == null || (qVar2 = nVar.f422707c) == null) ? 0 : qVar2.f422755k));
        xd2.n nVar2 = qb2.nc.D;
        if (nVar2 != null && (qVar = nVar2.f422707c) != null) {
            i16 = qVar.f422755k;
        }
        al2Var.set(5, Integer.valueOf(i16));
        new i62.m0(xa1Var, eVar, al2Var, new np(view)).j();
        md2.k4 k4Var = md2.k4.f304092a;
        kotlin.jvm.internal.o.g(view, "view");
        view.performHapticFeedback(1, 3);
        k4Var.b(xa1Var, eVar);
        aj0.c.e(vfVar.f108687p, aj0.b.N, null, 2, null);
        if (vfVar.f108687p.getLiveRole() == 1) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC, yc2.i4.f434016r, "", null, 4, null);
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            yc2.h0.f433913i.T.f434271x++;
        }
    }

    public final void k(int i16, int i17, int i18) {
        if (i16 == 2) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.i4 i4Var = yc2.i4.f434035z1;
            lf0.g gVar = new lf0.g();
            gVar.o("type", i17);
            gVar.o("barrage_type", i18);
            pp2.qa.L6(qaVar, i4Var, gVar.toString(), null, 4, null);
        }
    }

    public final void l(int i16, int i17, int i18, int i19, String productId) throws JSONException {
        kotlin.jvm.internal.o.g(productId, "productId");
        if (i16 == 2) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).mc(i17, i18, i19, productId);
        }
    }
}
