package com.tencent.mm.ui.conversation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.widget.ImageView;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.base.MMSlideDelView;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.wcdb.core.Database;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.UnknownFormatConversionException;
import java.util.concurrent.ConcurrentHashMap;
import wq4.q47;
import x52.nl;

/* loaded from: classes7.dex */
public class r3 extends com.tencent.mm.ui.l3 implements ht4.x0 {

    /* renamed from: p1 */
    public static final HashMap f195168p1 = new HashMap();
    public final tw4.c6 A;
    public final float B;
    public final float C;
    public final float D;
    public com.tencent.mm.pluginsdk.ui.b0 E;
    public boolean F;
    public IListener G;
    public z3 H;
    public boolean I;

    /* renamed from: J */
    public final HashMap f195169J;
    public boolean K;
    public ListView L;
    public final HashSet M;
    public boolean N;
    public boolean P;
    public boolean Q;
    public final Drawable R;
    public final o5 S;
    public final tw4.w8 T;
    public long U;
    public String V;
    public final y2 W;
    public final ht4.o0 X;
    public final int Y;
    public final int Z;

    /* renamed from: l1 */
    public c4 f195170l1;

    /* renamed from: p0 */
    public long f195171p0;

    /* renamed from: w */
    public List f195172w;

    /* renamed from: x */
    public final ColorStateList[] f195173x;

    /* renamed from: x0 */
    public boolean f195174x0;

    /* renamed from: y */
    public ConcurrentHashMap f195175y;

    /* renamed from: y0 */
    public boolean f195176y0;

    /* renamed from: z */
    public final boolean f195177z;

    public r3(Context context, o5 o5Var, com.tencent.mm.ui.e3 e3Var) throws Resources.NotFoundException {
        super(context, 800, 2000);
        this.f195172w = null;
        ColorStateList[] colorStateListArr = new ColorStateList[5];
        this.f195173x = colorStateListArr;
        this.f195177z = true;
        this.A = MMSlideDelView.getItemStatusCallBack();
        this.B = -1.0f;
        this.C = -1.0f;
        this.D = -1.0f;
        this.F = false;
        this.G = null;
        this.H = null;
        this.I = false;
        this.K = false;
        new HashMap();
        this.N = false;
        this.P = false;
        this.Q = false;
        this.T = new s3(this);
        this.U = 0L;
        this.V = "";
        this.W = new y2();
        this.X = new t3(this);
        this.f195171p0 = 0L;
        this.f195174x0 = false;
        this.f195176y0 = false;
        this.S = o5Var;
        this.f195893d = "MicroMsg.ConversationWithCacheAdapter";
        this.f195898i = e3Var;
        colorStateListArr[0] = is4.a.e(context, R.color.tk);
        colorStateListArr[1] = is4.a.e(context, R.color.a31);
        colorStateListArr[3] = is4.a.e(context, R.color.a0c);
        colorStateListArr[2] = is4.a.e(context, R.color.a5);
        colorStateListArr[2] = is4.a.e(context, R.color.a5);
        colorStateListArr[4] = is4.a.e(context, R.color.tk);
        if (is4.a.E(context)) {
            context.getResources().getDimensionPixelSize(R.dimen.as);
            context.getResources().getDimensionPixelSize(R.dimen.at);
        } else if (is4.a.D(context)) {
            context.getResources().getDimensionPixelSize(R.dimen.ar);
            context.getResources().getDimensionPixelSize(R.dimen.at);
        } else {
            context.getResources().getDimensionPixelSize(R.dimen.aq);
            context.getResources().getDimensionPixelSize(R.dimen.au);
        }
        this.Y = (int) (context.getResources().getDimension(R.dimen.i9) + 0.5f);
        this.Z = (int) (context.getResources().getDimension(R.dimen.hl) + 0.5f);
        this.f195175y = new ConcurrentHashMap();
        this.f195169J = new HashMap();
        this.M = new HashSet();
        this.B = is4.a.h(context, R.dimen.ia);
        this.C = is4.a.h(context, R.dimen.h2);
        is4.a.h(context, R.dimen.ja);
        this.D = is4.a.h(context, R.dimen.j9);
        ArrayList arrayList = new ArrayList();
        this.f195172w = arrayList;
        arrayList.add("qmessage");
        if (nt0.w1.y()) {
            this.f195172w.add("masssendapp");
        }
        boolean zO = O();
        this.Q = zO;
        if (!zO) {
            this.f195172w.add("appbrand_notify_message");
        }
        this.R = gk.e(context, R.raw.icons_outlined_bellring_off, context.getResources().getColor(R.color.eb));
    }

    public static String C(String str) {
        if (str == null || str.length() != 32) {
            return null;
        }
        return ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).u(str);
    }

    public static void E(ImageView imageView, com.tencent.mm.storage.p3 p3Var) {
        if (xv0.d.a() != null) {
            if (((x03.x0) xv0.d.a()).f(p3Var.l1())) {
                imageView.setVisibility(0);
                return;
            }
        }
        imageView.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void F(android.widget.ImageView r6, com.tencent.mm.storage.p3 r7) {
        /*
            android.content.Context r0 = r6.getContext()
            java.lang.String r1 = r7.l1()
            boolean r1 = com.tencent.mm.storage.d3.E4(r1)
            if (r1 == 0) goto L90
            java.lang.Class<com.tencent.mm.plugin.multitalk.model.y> r1 = com.tencent.mm.plugin.multitalk.model.y.class
            bv4.m r2 = bv4.n0.c(r1)
            if (r2 == 0) goto L90
            bv4.m r2 = bv4.n0.c(r1)
            com.tencent.mm.plugin.multitalk.model.y r2 = (com.tencent.mm.plugin.multitalk.model.y) r2
            java.lang.String r3 = r7.l1()
            com.tencent.mm.plugin.multitalk.model.d2 r2 = (com.tencent.mm.plugin.multitalk.model.d2) r2
            java.util.HashSet r4 = r2.f141107f
            if (r4 != 0) goto L29
            r2.Ka()
        L29:
            java.util.HashSet r2 = r2.f141107f
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L37
            boolean r2 = r2.contains(r3)
            if (r2 == 0) goto L37
            r2 = r4
            goto L38
        L37:
            r2 = r5
        L38:
            if (r2 == 0) goto L90
            bv4.m r2 = bv4.n0.c(r1)
            com.tencent.mm.plugin.multitalk.model.y r2 = (com.tencent.mm.plugin.multitalk.model.y) r2
            com.tencent.mm.plugin.multitalk.model.d2 r2 = (com.tencent.mm.plugin.multitalk.model.d2) r2
            r2.getClass()
            com.tencent.mm.plugin.multitalk.model.v0 r2 = com.tencent.mm.plugin.multitalk.model.e3.sa()
            boolean r2 = r2.z()
            if (r2 == 0) goto L77
            bv4.m r1 = bv4.n0.c(r1)
            com.tencent.mm.plugin.multitalk.model.y r1 = (com.tencent.mm.plugin.multitalk.model.y) r1
            java.lang.String r7 = r7.l1()
            java.lang.String r2 = nt0.w1.s()
            com.tencent.mm.plugin.multitalk.model.d2 r1 = (com.tencent.mm.plugin.multitalk.model.d2) r1
            r1.getClass()
            h83.d r1 = com.tencent.mm.plugin.multitalk.model.e3.ya()
            h83.c r7 = r1.G0(r7, r2)
            if (r7 == 0) goto L6d
            goto L6e
        L6d:
            r4 = r5
        L6e:
            if (r4 == 0) goto L77
            r7 = 2131689929(0x7f0f01c9, float:1.9008887E38)
            r6.setImageResource(r7)
            goto L8c
        L77:
            android.content.res.Resources r7 = r0.getResources()
            r1 = 2131100509(0x7f06035d, float:1.7813401E38)
            int r7 = r7.getColor(r1)
            r1 = 2131690851(0x7f0f0563, float:1.9010757E38)
            android.graphics.drawable.Drawable r7 = com.tencent.mm.ui.gk.e(r0, r1, r7)
            r6.setImageDrawable(r7)
        L8c:
            r6.setVisibility(r5)
            goto L95
        L90:
            r7 = 8
            r6.setVisibility(r7)
        L95:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.r3.F(android.widget.ImageView, com.tencent.mm.storage.p3):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:182:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.ui.conversation.a4 A(com.tencent.mm.storage.p3 r12) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.r3.A(com.tencent.mm.storage.p3):com.tencent.mm.ui.conversation.a4");
    }

    /* JADX WARN: Removed duplicated region for block: B:396:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x0822  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x08a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.CharSequence B(com.tencent.mm.storage.p3 r28, com.tencent.mm.ui.conversation.a4 r29, int r30, android.text.SpannableStringBuilder r31, java.lang.CharSequence r32, boolean r33, wq4.q47 r34) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.r3.B(com.tencent.mm.storage.p3, com.tencent.mm.ui.conversation.a4, int, android.text.SpannableStringBuilder, java.lang.CharSequence, boolean, wq4.q47):java.lang.CharSequence");
    }

    public final void D(com.tencent.mm.storage.p3 p3Var, a4 a4Var) {
        if (a4Var.f194523h == 1 && p3Var.S0() == 0) {
            String string = this.f195897h.getString(R.string.zm);
            String string2 = a4Var.f194519d.toString();
            int iLastIndexOf = string2.lastIndexOf(string);
            if (iLastIndexOf >= 0) {
                try {
                    a4Var.f194531p.f408038d = 101;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a4Var.f194519d);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f195897h.getResources().getColor(R.color.a31)), iLastIndexOf, spannableStringBuilder.length(), 33);
                    q47 q47Var = a4Var.f194531p;
                    if (q47Var.f408039e == null) {
                        q47Var.f408039e = string2.substring(iLastIndexOf);
                    } else {
                        StringBuilder sb6 = new StringBuilder();
                        q47 q47Var2 = a4Var.f194531p;
                        sb6.append(q47Var2.f408039e);
                        sb6.append(string2.substring(iLastIndexOf));
                        q47Var2.f408039e = sb6.toString();
                    }
                    a4Var.f194519d = spannableStringBuilder;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ConversationWithCacheAdapter", e16, null, new Object[0]);
                }
            }
        }
    }

    public final void G(b4 b4Var, com.tencent.mm.storage.p3 p3Var) {
        if (com.tencent.mm.storage.d3.E4(p3Var.l1())) {
            ((r00.i) ((ac.e) bv4.n0.c(ac.e.class))).getClass();
            if (((Number) ((o32.g) ((oh5.n) nl.f420410b).getValue()).p()).intValue() != 0) {
                zb5.c0 c0Var = (zb5.c0) bv4.n0.c(zb5.c0.class);
                String chatroomId = p3Var.l1();
                v52.u0 u0Var = (v52.u0) c0Var;
                u0Var.getClass();
                kotlin.jvm.internal.o.g(chatroomId, "chatroomId");
                dd2.v vVarAa = dd2.v.f210270i != null ? u0Var.aa() : null;
                if (vVarAa != null) {
                    int iO0 = vVarAa.O0(p3Var.l1());
                    if (iO0 != 0) {
                        b4Var.f194564l.setVisibility(0);
                        if (iO0 == 2) {
                            WeImageView weImageView = b4Var.f194564l;
                            weImageView.setIconColor(is4.a.d(weImageView.getContext(), R.color.yz));
                            return;
                        } else {
                            WeImageView weImageView2 = b4Var.f194564l;
                            weImageView2.setIconColor(is4.a.d(weImageView2.getContext(), R.color.FG_2));
                            return;
                        }
                    }
                } else {
                    zb5.c0 c0Var2 = (zb5.c0) bv4.n0.c(zb5.c0.class);
                    String chatroomId2 = p3Var.l1();
                    v52.u0 u0Var2 = (v52.u0) c0Var2;
                    u0Var2.getClass();
                    kotlin.jvm.internal.o.g(chatroomId2, "chatroomId");
                    ((rd5.t0) rd5.t0.f344539d).h(new v52.s0(u0Var2, chatroomId2), u0Var2.f378669f);
                }
            }
        }
        b4Var.f194564l.setVisibility(8);
    }

    public CharSequence H(com.tencent.mm.storage.p3 p3Var) {
        return p3Var.e1() == 1 ? this.f195897h.getString(R.string.gqx) : p3Var.F0() == Database.DictDefaultMatchValue ? "" : qp4.m1.f(this.f195897h, p3Var.F0(), true);
    }

    public final SpannableStringBuilder I(com.tencent.mm.storage.p3 p3Var) {
        int iG1 = p3Var.g1();
        String string = this.f195897h.getString(R.string.gpz, Integer.valueOf(iG1), "");
        if (iG1 >= 1000) {
            string = this.f195897h.getString(R.string.nyt);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(is4.a.d(this.f195897h, R.color.Red_100)), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public final String J(com.tencent.mm.storage.p3 p3Var) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(p3Var.I0())) {
            return p3Var.G0();
        }
        try {
            return String.format(p3Var.G0(), K(p3Var));
        } catch (UnknownFormatConversionException unused) {
            return ql.a0.l(p3Var.S0(), p3Var.l1(), p3Var.j(), M(p3Var.Y0()), this.f195897h);
        } catch (Exception unused2) {
            return ql.a0.l(p3Var.S0(), p3Var.l1(), p3Var.j(), M(p3Var.Y0()), this.f195897h);
        }
    }

    public final String K(com.tencent.mm.storage.p3 p3Var) {
        if (p3Var.S0() != 0 || !com.tencent.mm.storage.d3.E4(p3Var.l1())) {
            p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
            String strI0 = p3Var.I0();
            ((o53.a) u0Var).getClass();
            return nt0.x1.c(strI0);
        }
        p53.u0 u0Var2 = (p53.u0) bv4.n0.c(p53.u0.class);
        String strI02 = p3Var.I0();
        String strL1 = p3Var.l1();
        ((o53.a) u0Var2).getClass();
        return nt0.x1.d(strI02, strL1);
    }

    public final com.tencent.mm.storage.p3 L(String str, HashMap map) {
        return (map == null || !map.containsKey(str)) ? (com.tencent.mm.storage.p3) n(str) : (com.tencent.mm.storage.p3) map.get(str);
    }

    public int M(String str) {
        if (str == null || str.length() <= 0) {
            return 1;
        }
        try {
            return Integer.valueOf(str).intValue();
        } catch (NumberFormatException unused) {
            return 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:299:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x060d  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x03f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.CharSequence N(com.tencent.mm.storage.p3 r20, com.tencent.mm.ui.conversation.a4 r21, int r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 1721
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.r3.N(com.tencent.mm.storage.p3, com.tencent.mm.ui.conversation.a4, int, boolean):java.lang.CharSequence");
    }

    public final boolean O() {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_android_appbrand_notify_msg_enable, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationWithCacheAdapter", "isShowAppBrandNotifyMsgEntry: %b", Boolean.valueOf(zNa));
        return zNa;
    }

    /* JADX WARN: Removed duplicated region for block: B:221:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:254:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void P(android.view.View r21, int r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.r3.P(android.view.View, int, java.lang.String):void");
    }

    public void Q(int i16) {
        com.tencent.mm.storage.p3 p3Var;
        if (i16 < 0 || i16 >= getCount()) {
            return;
        }
        try {
            p3Var = (com.tencent.mm.storage.p3) getItem(i16);
        } catch (NullPointerException unused) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ConversationWithCacheAdapter", "preLoad position:%s is null!", Integer.valueOf(i16));
            p3Var = null;
        }
        if (p3Var == null) {
            return;
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).getClass();
        com.tencent.mm.pluginsdk.ui.u.c().loadBitmap(p3Var.l1());
    }

    public final void R(a4 a4Var, com.tencent.mm.storage.d3 d3Var) {
        if (a4Var.f194526k && com.tencent.mm.sdk.platformtools.x8.K0(a4Var.f194517b)) {
            a4Var.f194516a = this.f195897h.getString(R.string.b5v);
            return;
        }
        if (a4Var.f194517b.equalsIgnoreCase("conversationboxservice")) {
            a4Var.f194516a = this.f195897h.getString(R.string.fu1);
            return;
        }
        if (com.tencent.mm.storage.d3.d4(d3Var.h1())) {
            mx0.b0 b0Var = (mx0.b0) bv4.n0.c(mx0.b0.class);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            String str = a4Var.f194517b;
            ((ox0.i2) b0Var).getClass();
            a4Var.f194516a = com.tencent.mm.pluginsdk.ui.span.a0.i(context, str);
            return;
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context2 = this.f195897h;
        String str2 = a4Var.f194517b;
        ((w90.e) xVar).getClass();
        a4Var.f194516a = com.tencent.mm.pluginsdk.ui.span.a0.n(context2, str2, this.B);
    }

    @Override // com.tencent.mm.ui.l3
    public yu4.e f() {
        com.tencent.mm.storage.o7 o7VarS = nt0.n8.b().s();
        List list = this.f195172w;
        ht4.e0 e0Var = no.a.K1;
        return (yu4.e) ((com.tencent.mm.storage.q3) o7VarS).C(1, list, null, true);
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        ConcurrentHashMap concurrentHashMap;
        HashMap map;
        if (obj == null || !(obj instanceof String)) {
            return;
        }
        String str = (String) obj;
        com.tencent.mm.storage.d3 d3VarN = null;
        if (y0Var instanceof com.tencent.mm.storage.o7) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationWithCacheAdapter", "unreadcheck onConversationStorageNotifyChange event type %d, username %s", Integer.valueOf(i16), str);
            if ((!str.contains("@") || str.endsWith("@chatroom") || str.endsWith("@im.chatroom") || str.endsWith("@micromsg.qq.com") || com.tencent.mm.storage.d3.d4(str)) ? false : true) {
                return;
            }
            if (this.f195175y != null) {
                if (!obj.equals("")) {
                    this.M.add(str);
                } else if (i16 == 5) {
                    this.N = true;
                    s(null, 1);
                    return;
                }
            }
            boolean z16 = i16 != 8;
            if (i16 == 3 || i16 == 8) {
                i16 = 2;
            }
            t(str, i16, null, z16);
            return;
        }
        if (y0Var instanceof com.tencent.mm.storage.h7) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationWithCacheAdapter", "unreadcheck onContactStorageNotifyChange event type %d, username %s, isIniting %b", Integer.valueOf(i16), obj, Boolean.valueOf(this.f195174x0));
            if (this.f195174x0) {
                return;
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && (d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true)) != null && ((int) d3VarN.f61774x2) > 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationWithCacheAdapter", "unreadcheck onContactStorageNotifyChange contact isMute %s, ChatRoomNotify %d", Boolean.valueOf(nt0.b2.N(d3VarN)), Integer.valueOf(d3VarN.T));
            }
            if (i16 == 5 || i16 == 2 || (concurrentHashMap = this.f195175y) == null || !concurrentHashMap.containsKey(str) || (map = this.f195169J) == null || d3VarN == null) {
                return;
            }
            map.put(str, d3VarN);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:467:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x050b A[Catch: Exception -> 0x051e, TRY_LEAVE, TryCatch #0 {Exception -> 0x051e, blocks: (B:542:0x04e7, B:550:0x0503, B:545:0x04f0, B:547:0x04fa, B:553:0x050b), top: B:738:0x04e7 }] */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r28, android.view.View r29, android.view.ViewGroup r30) {
        /*
            Method dump skipped, instructions count: 2964
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.r3.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // com.tencent.mm.ui.l3
    public com.tencent.mm.ui.g3 h(yu4.e eVar) {
        return new com.tencent.mm.ui.g3(this, eVar);
    }

    @Override // com.tencent.mm.ui.l3
    public yu4.a j() {
        return new com.tencent.mm.storage.p3();
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        if (!this.f195176y0) {
            super.notifyDataSetChanged();
            f195168p1.clear();
            o5 o5Var = this.S;
            if (o5Var != null && o5Var.f195060z) {
                o5Var.f195060z = false;
                o5Var.A = false;
                ConversationListView conversationListView = o5Var.f195043f;
                if (conversationListView != null) {
                    conversationListView.postDelayed(new m5(o5Var), o5Var.f195057w > 50 ? 100L : 0L);
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationWithCacheAdapter", "clear usernamePositionMap %s", Boolean.valueOf(this.f195176y0));
    }

    @Override // com.tencent.mm.ui.l3
    public ArrayList u(ArrayList arrayList) {
        arrayList.size();
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Cursor cursorB = null;
        try {
            com.tencent.mm.storage.o7 o7VarS = nt0.n8.b().s();
            List list = this.f195172w;
            ht4.e0 e0Var = no.a.K1;
            cursorB = ((com.tencent.mm.storage.q3) o7VarS).B(arrayList, 1, list, null);
            while (cursorB.moveToNext()) {
                com.tencent.mm.storage.p3 p3Var = new com.tencent.mm.storage.p3();
                p3Var.convertFrom(cursorB);
                arrayList2.add(p3Var);
            }
            return arrayList2;
        } finally {
            com.tencent.mm.sdk.platformtools.x8.v1(cursorB);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:247:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0290  */
    @Override // com.tencent.mm.ui.l3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.util.SparseArray[] w(java.util.HashSet r24, android.util.SparseArray[] r25) {
        /*
            Method dump skipped, instructions count: 705
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.r3.w(java.util.HashSet, android.util.SparseArray[]):android.util.SparseArray[]");
    }
}
