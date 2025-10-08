package ld2;

import android.content.Context;
import android.text.Layout;
import android.text.StaticLayout;
import android.widget.TextView;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import md2.j4;
import qb2.id;
import wq4.kg1;
import wq4.ob1;
import wq4.th1;
import wq4.uc1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class t {

    /* renamed from: a */
    public static final t f297797a = new t();

    /* JADX WARN: Removed duplicated region for block: B:64:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.util.List r11, java.util.Map r12) {
        /*
            r10 = this;
            java.lang.String r0 = "toUsers"
            kotlin.jvm.internal.o.g(r11, r0)
            java.lang.String r0 = "newChnlExtra"
            kotlin.jvm.internal.o.g(r12, r0)
            tb2.e r0 = tb2.e.f363001m
            r1 = 0
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L43
            x52.c2 r0 = x52.c2.f420104a
            oh5.g r0 = x52.c2.f420119p
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            o32.g r0 = (o32.g) r0
            java.lang.Object r0 = r0.p()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 != r2) goto L2b
            r0 = r2
            goto L2c
        L2b:
            r0 = r3
        L2c:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "local enable:"
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "Finder.BoxCommon"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r4, r1)
            if (r0 != r2) goto L43
            r0 = r2
            goto L44
        L43:
            r0 = r3
        L44:
            if (r0 == 0) goto Ld0
            tb2.e r0 = tb2.e.f363001m
            if (r0 == 0) goto Ld0
            java.lang.Class<zd2.e0> r4 = zd2.e0.class
            androidx.lifecycle.c1 r0 = r0.a(r4)
            zd2.e0 r0 = (zd2.e0) r0
            androidx.lifecycle.j0 r4 = r0.f443734m
            java.lang.Object r4 = r4.getValue()
            wq4.kg1 r4 = (wq4.kg1) r4
            if (r4 == 0) goto L62
            java.lang.String r4 = r4.getString(r2)
            if (r4 != 0) goto L64
        L62:
            java.lang.String r4 = ""
        L64:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r11 = r11.iterator()
        L6d:
            boolean r6 = r11.hasNext()
            r7 = 2
            if (r6 == 0) goto L87
            java.lang.Object r6 = r11.next()
            r8 = r6
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r9 = "@chatroom"
            boolean r7 = wk5.i0.m(r8, r9, r3, r7, r1)
            if (r7 == 0) goto L6d
            r5.add(r6)
            goto L6d
        L87:
            java.lang.Object r11 = ph5.n0.i0(r5)
            java.lang.String r11 = (java.lang.String) r11
            if (r11 == 0) goto Ld0
            androidx.lifecycle.j0 r0 = r0.f443734m
            java.lang.Object r0 = r0.getValue()
            wq4.kg1 r0 = (wq4.kg1) r0
            if (r0 == 0) goto La3
            int r0 = r0.getInteger(r3)
            int r1 = xb5.v.f422314a
            if (r0 != r7) goto La3
            r0 = r2
            goto La4
        La3:
            r0 = r3
        La4:
            if (r0 != 0) goto Lab
            java.lang.String r0 = "group_box_number"
            r12.put(r0, r4)
        Lab:
            int r0 = r11.length()
            if (r0 != 0) goto Lb2
            goto Lb3
        Lb2:
            r2 = r3
        Lb3:
            if (r2 == 0) goto Lb6
            goto Lc4
        Lb6:
            java.lang.Class<iw.i> r0 = iw.i.class
            bv4.m r0 = bv4.n0.c(r0)
            iw.i r0 = (iw.i) r0
            hw.a r0 = (hw.a) r0
            int r3 = r0.aa(r11)
        Lc4:
            java.lang.String r11 = java.lang.String.valueOf(r3)
            java.lang.String r0 = "group_users_number"
            java.lang.Object r11 = r12.put(r0, r11)
            java.lang.String r11 = (java.lang.String) r11
        Ld0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ld2.t.a(java.util.List, java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final wq4.xa1 b(wq4.xa1 r10, int r11, int r12) {
        /*
            r9 = this;
            java.lang.String r0 = "likeMsg"
            kotlin.jvm.internal.o.g(r10, r0)
            r0 = 8
            com.tencent.mm.protobuf.f r0 = r10.getCustom(r0)
            r8 = r0
            wq4.kg1 r8 = (wq4.kg1) r8
            r0 = 0
            if (r8 == 0) goto L58
            r1 = 1
            java.lang.String r2 = r8.getString(r1)
            r3 = 0
            if (r2 == 0) goto L22
            int r2 = r2.length()
            if (r2 != 0) goto L20
            goto L22
        L20:
            r2 = r3
            goto L23
        L22:
            r2 = r1
        L23:
            if (r2 == 0) goto L26
            goto L58
        L26:
            r2 = 12
            long r4 = r10.getLong(r2)
            r2 = 14
            java.lang.String r2 = r10.getString(r2)
            if (r2 == 0) goto L40
            int r6 = r2.length()
            if (r6 <= 0) goto L3b
            r3 = r1
        L3b:
            if (r3 == 0) goto L3e
            r0 = r2
        L3e:
            if (r0 != 0) goto L45
        L40:
            r0 = 2
            java.lang.String r0 = r10.getString(r0)
        L45:
            int r10 = r10.getInteger(r1)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r1 = r9
            r2 = r4
            r4 = r0
            r5 = r10
            r6 = r11
            r7 = r12
            wq4.xa1 r10 = r1.c(r2, r4, r5, r6, r7, r8)
            return r10
        L58:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ld2.t.b(wq4.xa1, int, int):wq4.xa1");
    }

    public final xa1 c(long j16, String str, Integer num, int i16, int i17, kg1 kg1Var) {
        int i18 = (num != null && num.intValue() == 20124) ? 1 : (num != null && num.intValue() == 20002) ? 2 : 0;
        xa1 xa1Var = new xa1();
        xa1Var.set(1, 20062);
        uc1 uc1Var = new uc1();
        uc1Var.f411478d = j16;
        uc1Var.f411479e = kg1Var;
        uc1Var.f411480f = i17;
        uc1Var.f411481g = i16;
        uc1Var.f411484m = str;
        uc1Var.f411485n = i18;
        int i19 = xb5.u.f422313a;
        if (i17 == 1) {
            uc1Var.f411481g = i16 + 1;
        } else if (i17 == 2) {
            uc1Var.f411481g = i16 - 1;
        }
        uc1Var.f411481g = Math.max(0, uc1Var.f411481g);
        xa1Var.set(4, com.tencent.mm.protobuf.g.b(uc1Var.toByteArray()));
        xa1Var.set(13, f297797a.g(kg1Var != null ? kg1Var.getString(1) : null));
        xa1Var.set(8, kg1Var);
        xa1Var.set(2, j4.f304079a.m());
        xa1Var.set(3, Long.valueOf(j16));
        return xa1Var;
    }

    public final xa1 d(kg1 boxId, String content) {
        kotlin.jvm.internal.o.g(boxId, "boxId");
        kotlin.jvm.internal.o.g(content, "content");
        xa1 xa1Var = new xa1();
        xa1Var.set(1, 20057);
        ob1 ob1Var = new ob1();
        ob1Var.f406412d = content;
        xa1Var.set(4, com.tencent.mm.protobuf.g.b(ob1Var.toByteArray()));
        xa1Var.set(13, f297797a.g(boxId.getString(1)));
        xa1Var.set(8, boxId);
        xa1Var.set(2, j4.f304079a.m());
        return xa1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x007a A[Catch: all -> 0x01fe, Exception -> 0x0200, TryCatch #6 {Exception -> 0x0200, all -> 0x01fe, blocks: (B:117:0x0045, B:120:0x0050, B:142:0x00af, B:144:0x00b9, B:149:0x00c2, B:160:0x00f6, B:163:0x012a, B:122:0x005a, B:124:0x0064, B:126:0x006a, B:134:0x007a, B:136:0x0082, B:138:0x0088), top: B:221:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x018f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String e(java.lang.String r20, java.lang.String r21, java.lang.String r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 591
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ld2.t.e(java.lang.String, java.lang.String, java.lang.String, boolean):java.lang.String");
    }

    public final CharSequence f(TextView tv5, CharSequence spanText, int i16) {
        kotlin.jvm.internal.o.g(tv5, "tv");
        kotlin.jvm.internal.o.g(spanText, "spanText");
        Context context = tv5.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        int iB = is4.a.b(context, (i16 * 15) + 1);
        Context context2 = tv5.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        int iB2 = is4.a.b(context2, ((i16 + 1) * 15) + 1);
        StaticLayout staticLayout = new StaticLayout(spanText, 0, spanText.length(), tv5.getPaint(), iB, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        if (new StaticLayout(spanText, 0, spanText.length(), tv5.getPaint(), iB2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount() <= 1) {
            return spanText;
        }
        int lineEnd = staticLayout.getLineEnd(0);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context3 = tv5.getContext();
        String strSubstring = spanText.toString().substring(0, lineEnd);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        String strConcat = strSubstring.concat("...");
        ((w90.e) xVar).getClass();
        return com.tencent.mm.pluginsdk.ui.span.a0.i(context3, strConcat);
    }

    public final th1 g(String str) {
        String strM;
        th1 th1Var = new th1();
        FinderContact finderContact = new FinderContact();
        finderContact.setUsername(nt0.w1.s());
        tb2.e eVar = tb2.e.f363001m;
        if (eVar == null || (strM = ((zd2.v0) eVar.a(zd2.v0.class)).q4()) == null) {
            strM = nt0.w1.m();
        }
        finderContact.setNickname(strM);
        finderContact.setHeadUrl("");
        th1Var.set(0, finderContact);
        return th1Var;
    }

    public final boolean h(String str) {
        ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).getClass();
        boolean z16 = false;
        if (!x8.K0(str) && d3.E4(str) && ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).c(str)) {
            z16 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveBoxUtil", "isChatRoomDismiss " + str + ", " + z16, null);
        return z16;
    }

    public final boolean i(String str) {
        ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).getClass();
        boolean z16 = false;
        if (!x8.K0(str) && d3.E4(str) && !nt0.s1.x(str, false)) {
            z16 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveBoxUtil", "isNotInChatRoom " + str + ", " + z16, null);
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(qb2.fd r12, boolean r13, tb2.e r14, android.content.Context r15) {
        /*
            r11 = this;
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.o.g(r12, r0)
            java.lang.String r0 = "buContext"
            kotlin.jvm.internal.o.g(r14, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r15, r0)
            boolean r0 = r12 instanceof qb2.id
            if (r0 != 0) goto L14
            return
        L14:
            r0 = 0
            r1 = 0
            r2 = 1
            if (r13 == 0) goto L47
            long r4 = r12.l()
            java.lang.String r3 = r12.e()
            if (r3 == 0) goto L2f
            int r6 = r3.length()
            if (r6 <= 0) goto L2a
            r1 = r2
        L2a:
            if (r1 == 0) goto L2d
            r0 = r3
        L2d:
            if (r0 != 0) goto L33
        L2f:
            java.lang.String r0 = r12.t()
        L33:
            r6 = r0
            int r0 = r12.getType()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            r8 = 0
            int r0 = xb5.u.f422313a
            r9 = 1
            r10 = 0
            r3 = r11
            wq4.xa1 r0 = r3.c(r4, r6, r7, r8, r9, r10)
            goto L74
        L47:
            long r4 = r12.l()
            java.lang.String r3 = r12.e()
            if (r3 == 0) goto L5d
            int r6 = r3.length()
            if (r6 <= 0) goto L58
            r1 = r2
        L58:
            if (r1 == 0) goto L5b
            r0 = r3
        L5b:
            if (r0 != 0) goto L61
        L5d:
            java.lang.String r0 = r12.t()
        L61:
            r6 = r0
            int r0 = r12.getType()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            r8 = 0
            int r0 = xb5.u.f422313a
            r9 = 2
            r10 = 0
            r3 = r11
            wq4.xa1 r0 = r3.c(r4, r6, r7, r8, r9, r10)
        L74:
            r1 = r12
            qb2.id r1 = (qb2.id) r1
            r11.k(r13, r1)
            java.lang.Class<zd2.b2> r1 = zd2.b2.class
            androidx.lifecycle.c1 r1 = r14.a(r1)
            zd2.b2 r1 = (zd2.b2) r1
            r1.W3(r12)
            g32.f2 r1 = new g32.f2
            d05.z r3 = d05.z.f207384a
            boolean r4 = r15 instanceof androidx.appcompat.app.AppCompatActivity
            if (r4 == 0) goto Ld8
            androidx.appcompat.app.AppCompatActivity r15 = (androidx.appcompat.app.AppCompatActivity) r15
            d05.v r15 = r3.a(r15)
            java.lang.Class<pp2.k9> r3 = pp2.k9.class
            d05.c r15 = r15.c(r3)
            pp2.k9 r15 = (pp2.k9) r15
            com.tencent.mm.plugin.finder.viewmodel.component.jz r15 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) r15
            wq4.al2 r15 = r15.J3()
            r1.<init>(r0, r14, r15)
            md2.k4 r15 = md2.k4.f304092a
            boolean r15 = r15.A1()
            r0 = 7
            wq4.qh2 r3 = r1.f235451u
            if (r15 == 0) goto Lb7
            java.lang.Integer r15 = java.lang.Integer.valueOf(r2)
            r3.set(r0, r15)
            goto Lcb
        Lb7:
            java.lang.Class<zd2.v0> r15 = zd2.v0.class
            androidx.lifecycle.c1 r15 = r14.a(r15)
            zd2.v0 r15 = (zd2.v0) r15
            boolean r15 = r15.Q
            if (r15 == 0) goto Lcb
            r15 = 3
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            r3.set(r0, r15)
        Lcb:
            ma5.g r15 = r1.j()
            ld2.s r0 = new ld2.s
            r0.<init>(r13, r12, r14)
            r15.K(r0)
            return
        Ld8:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "Check failed."
            java.lang.String r13 = r13.toString()
            r12.<init>(r13)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: ld2.t.j(qb2.fd, boolean, tb2.e, android.content.Context):void");
    }

    public final void k(boolean z16, id idVar) {
        if (z16) {
            idVar.u(Math.max(1, idVar.q() + 1));
        } else {
            idVar.u(Math.max(0, idVar.q() - 1));
        }
        idVar.c(z16);
        idVar.z(true);
        if (j4.f304079a.E()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveBoxUtil", "updateLikeMsg msg:" + idVar.hashCode() + ",likeCount:" + idVar.q() + ",selfLike:" + idVar.n() + '!', null);
        }
    }
}
