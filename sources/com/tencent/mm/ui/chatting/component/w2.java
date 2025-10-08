package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderChatEnterStruct;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.az;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.vv;
import com.tencent.mm.plugin.finder.viewmodel.component.wv;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.ui.chatting.viewitems.pp$$a;
import com.tencent.wechat.aff.finder.FinderPrefetchManager;
import gf5.ld0;
import java.util.ArrayList;
import java.util.Collections;
import wq4.uf1;

@ym.c(exportInterface = hx4.r.class)
/* loaded from: classes7.dex */
class w2 extends a implements hx4.r {

    /* renamed from: e */
    public final ht4.o0 f188283e = new x2(this);

    /* renamed from: f */
    public final ht4.o0 f188284f = new y2(this);

    /* renamed from: g */
    public View f188285g = null;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v2, types: [com.tencent.mm.feature.finder.live.v4] */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v10 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r20v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v10, types: [int[]] */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r21v6 */
    public void B() {
        String strK2;
        hx4.r0 r0Var;
        String str;
        String str2;
        SpannableString spannableString;
        String str3;
        boolean z16;
        String string;
        String str4;
        ?? r212;
        ?? list;
        boolean z17;
        String string2;
        int i16;
        String string3;
        StringBuilder sb6;
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
        String strH = com.tencent.mm.plugin.finder.service.m4.f118706a.h(this.f186947d.v());
        if (Boolean.valueOf(com.tencent.mm.storage.d3.L3(strH)).booleanValue()) {
            pp2.ua uaVarMa = ((com.tencent.mm.plugin.finder.service.t1) ((pp2.i5) bv4.n0.c(pp2.i5.class))).Ma(strH);
            strK2 = uaVarMa != null ? ((b32.s1) uaVarMa).J0() : "";
            if (uaVarMa != null) {
                b32.s1 s1Var = (b32.s1) uaVarMa;
                if (s1Var.field_authInfo != null) {
                    ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                    b32.g1.f11555a.b(((tb) ((hx4.r0) this.f186947d.f315255c.a(hx4.r0.class))).f188114p.f195799q, s1Var.field_authInfo, 1);
                }
            }
        } else {
            com.tencent.mm.storage.d3 d3VarQ = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().q(strH);
            strK2 = d3VarQ != null ? d3VarQ.k2() : "";
        }
        if (strK2 == null) {
            ((tb) ((hx4.r0) this.f186947d.f315255c.a(hx4.r0.class))).y0("");
        } else {
            ((tb) ((hx4.r0) this.f186947d.f315255c.a(hx4.r0.class))).y0(strK2);
        }
        pp2.ua uaVarKa = ((com.tencent.mm.plugin.finder.service.t1) ((pp2.i5) bv4.n0.c(pp2.i5.class))).Ka(strH);
        if (uaVarKa != null) {
            hx4.r0 r0Var2 = (hx4.r0) this.f186947d.f315255c.a(hx4.r0.class);
            StringBuilder sb7 = new StringBuilder();
            ArrayList arrayList = new ArrayList(32);
            StringBuilder sb8 = new StringBuilder();
            try {
                try {
                    if (uaVarKa instanceof b32.s1) {
                        b32.s1 s1Var2 = (b32.s1) uaVarKa;
                        uf1 uf1Var = s1Var2.field_badgeInfoList;
                        if (uf1Var == null || uf1Var.getList(0) == null || s1Var2.field_badgeInfoList.getList(0).size() == 0) {
                            r0Var = r0Var2;
                            str3 = "";
                        } else {
                            if (rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_HAS_GET_REWARD_BOOLEAN_SYNC, false)) {
                                s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
                                r0Var = r0Var2;
                                str3 = "";
                                r212 = new int[]{2, 4, 13, 15};
                                list = s1Var2.field_badgeInfoList.getList(0);
                                arrayList.addAll(((com.tencent.mm.feature.finder.live.v4) x0Var).Oe(null, list, r212, 2, 0));
                            } else {
                                r0Var = r0Var2;
                                str3 = "";
                                arrayList.addAll(((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Oe(null, s1Var2.field_badgeInfoList.getList(0), new int[]{4, 13, 15}, 2, 0));
                            }
                            boolean z18 = s1Var2.field_badgeInfoList.getList(0).size() <= 1;
                            sb8.append("isLocalFinderContact=true;");
                            z16 = z18;
                        }
                        sb8.append("isLocalFinderContact=true;");
                        z16 = z18;
                    } else {
                        r0Var = r0Var2;
                        str3 = "";
                        z16 = false;
                    }
                    boolean z19 = ((b32.s1) uaVarKa).field_is_my_member;
                    boolean z26 = ((b32.s1) uaVarKa).field_follow_Flag == 1;
                    if (z19) {
                        String string4 = this.f186947d.g().getResources().getString(R.string.cnl);
                        sb8.append("isMember=true;isFinderContact=true;");
                        str4 = string4;
                        string = str3;
                    } else if (z26 && z16) {
                        string = this.f186947d.g().getResources().getString(R.string.cnj);
                        sb8.append("isFinderContact=true;followed;");
                        str4 = str3;
                    } else {
                        sb8.append("isFinderContact=true;no follow;");
                        string = str3;
                        str4 = string;
                    }
                    long j16 = ((b32.s1) uaVarKa).field_rewardTotalAmountInWecoin;
                    try {
                        if (j16 > 0) {
                            list = "MicroMsg.ChattingBypComponent";
                            try {
                                r212 = "buildFinderCustomerInfo:";
                                z17 = z16;
                                string2 = this.f186947d.g().getResources().getString(R.string.cnm, Long.valueOf(j16));
                                sb8.append("isFinderContact=true;have wecoin;");
                                list = list;
                            } catch (Exception e16) {
                                e = e16;
                                r212 = "buildFinderCustomerInfo:";
                                str2 = list;
                                str = r212;
                                com.tencent.mm.sdk.platformtools.m2.e(str2, str + e.getMessage(), null);
                                spannableString = new SpannableString(sb7);
                                ((tb) r0Var).f188114p.e(spannableString);
                            }
                        } else {
                            r212 = "buildFinderCustomerInfo:";
                            list = "MicroMsg.ChattingBypComponent";
                            z17 = z16;
                            sb8.append("isFinderContact=true;no wecoin;");
                            string2 = str3;
                        }
                        long j17 = ((b32.s1) uaVarKa).field_interactionCount;
                        if (j16 != 0 || j17 <= 0) {
                            i16 = 0;
                            sb8.append("interactionCount=0;");
                            string3 = str3;
                        } else {
                            i16 = 0;
                            string3 = this.f186947d.g().getResources().getString(R.string.cnk, Long.valueOf(j17));
                            sb8.append("interactionCount=" + j17 + ";");
                        }
                        int size = arrayList.size();
                        sb8.append("spanSize=" + size);
                        for (int i17 = i16; i17 < size; i17++) {
                            sb7.append(" ");
                        }
                        sb7.append(str4);
                        sb7.append(string);
                        if ((string.length() > 0 || str4.length() > 0) && (string2.length() > 0 || string3.length() > 0)) {
                            sb7.append("  ");
                        }
                        sb7.append(string2);
                        sb7.append(string3);
                        if (TextUtils.isEmpty(str4) && TextUtils.isEmpty(string) && TextUtils.isEmpty(string2) && TextUtils.isEmpty(string3) && size > 0) {
                            sb7.append(" ");
                        }
                        spannableString = new SpannableString(sb7);
                        int i18 = i16;
                        while (i18 < size) {
                            int i19 = size;
                            int i26 = i18 + 1;
                            spannableString.setSpan(arrayList.get(i18), i18, i26, 33);
                            i18 = i26;
                            size = i19;
                            arrayList = arrayList;
                        }
                        if (z19) {
                            int iIndexOf = sb7.indexOf(str4);
                            int length = str4.length() + iIndexOf;
                            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#C5984C")), iIndexOf, length, 33);
                            spannableString.setSpan(new AbsoluteSizeSpan(is4.a.f(this.f186947d.g(), R.dimen.f9)), iIndexOf, length, 33);
                        } else if (z26 && z17) {
                            int iIndexOf2 = sb7.indexOf(string);
                            int length2 = string.length() + iIndexOf2;
                            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#07C160")), iIndexOf2, length2, 33);
                            spannableString.setSpan(new AbsoluteSizeSpan(is4.a.f(this.f186947d.g(), R.dimen.f9)), iIndexOf2, length2, 33);
                        }
                        if (j16 > 0) {
                            int iIndexOf3 = sb7.indexOf(string2);
                            int length3 = string2.length() + iIndexOf3;
                            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF6146")), iIndexOf3, length3, 33);
                            spannableString.setSpan(new AbsoluteSizeSpan(is4.a.f(this.f186947d.g(), R.dimen.f9)), iIndexOf3, length3, 33);
                        }
                        if (j16 == 0 && j17 > 0) {
                            int iIndexOf4 = sb7.indexOf(string3);
                            int length4 = string3.length() + iIndexOf4;
                            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FA9D3B")), iIndexOf4, length4, 33);
                            spannableString.setSpan(new AbsoluteSizeSpan(is4.a.f(this.f186947d.g(), R.dimen.f9)), iIndexOf4, length4, 33);
                        }
                        sb6 = new StringBuilder();
                        str = r212;
                        try {
                            sb6.append(str);
                            sb6.append((Object) sb8);
                            str2 = list;
                        } catch (Exception e17) {
                            e = e17;
                            str2 = list;
                        }
                    } catch (Exception e18) {
                        e = e18;
                    }
                } catch (Exception e19) {
                    e = e19;
                    str = "buildFinderCustomerInfo:";
                    str2 = "MicroMsg.ChattingBypComponent";
                    com.tencent.mm.sdk.platformtools.m2.e(str2, str + e.getMessage(), null);
                    spannableString = new SpannableString(sb7);
                    ((tb) r0Var).f188114p.e(spannableString);
                }
            } catch (Exception e26) {
                e = e26;
                r0Var = r0Var2;
            }
            try {
                com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
            } catch (Exception e27) {
                e = e27;
                com.tencent.mm.sdk.platformtools.m2.e(str2, str + e.getMessage(), null);
                spannableString = new SpannableString(sb7);
                ((tb) r0Var).f188114p.e(spannableString);
            }
            ((tb) r0Var).f188114p.e(spannableString);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        ChatFooterPanel chatFooterPanel;
        ChatFooter chatFooter = ((n8) ((hx4.k0) this.f186947d.f315255c.a(hx4.k0.class))).f187816e;
        if (chatFooter == null || !com.tencent.mm.storage.d3.O3(this.f186947d.s().h1()) || (chatFooterPanel = chatFooter.getChatFooterPanel()) == null) {
            return;
        }
        chatFooterPanel.setShowSearch(false);
        chatFooterPanel.j();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        t32.r1 r1Var = (t32.r1) ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).sd();
        int intExtra = 0;
        r1Var.f360510i = false;
        r1Var.c(500L, t32.c1.f360405f);
        ((f12.s1) ((pp2.a7) bv4.n0.c(pp2.a7.class))).sa(false);
        if (t()) {
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Jc().x0(this.f186947d.v());
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).pe().remove(this.f188283e);
            ((com.tencent.mm.plugin.finder.service.t1) ((pp2.i5) bv4.n0.c(pp2.i5.class))).hb(this.f188284f);
            ((com.tencent.mm.plugin.finder.extension.reddot.b1) ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().U()).h(com.tencent.mm.storage.d3.L3(this.f186947d.r()) ? this.f186947d.r() : null, pp2.y7.E);
            String strV = this.f186947d.v();
            String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
            nx4.c cVar = this.f186947d;
            if (cVar != null && cVar.g() != null) {
                intExtra = this.f186947d.g().getIntent().getIntExtra("key_from_comment_scene", 0);
            }
            ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).getClass();
            String strA = jz.f126821y1.a(intExtra + 100);
            ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).getClass();
            fk2.n nVar = fk2.p.f230539f;
            nVar.getClass();
            FinderChatEnterStruct finderChatEnterStruct = new FinderChatEnterStruct();
            finderChatEnterStruct.f53745d = intExtra;
            if (strYa == null) {
                strYa = "";
            }
            finderChatEnterStruct.f53748g = finderChatEnterStruct.b("sessionid", strYa, true);
            if (strA == null) {
                strA = "";
            }
            finderChatEnterStruct.f53749h = finderChatEnterStruct.b("clicktabcontextid", strA, true);
            finderChatEnterStruct.f53746e = nVar.f230485b;
            finderChatEnterStruct.f53747f = finderChatEnterStruct.b("talkerUsername", nVar.f230486c, true);
            finderChatEnterStruct.f53751j = finderChatEnterStruct.b("chatSessionid", nVar.f230488e, true);
            finderChatEnterStruct.f53750i = finderChatEnterStruct.b("chatListSessionid", nVar.f230487d, true);
            finderChatEnterStruct.f53752k = nt0.kc.c() - nVar.f230492i;
            finderChatEnterStruct.f53753l = finderChatEnterStruct.b("chatName", nVar.f230489f, true);
            finderChatEnterStruct.f53754m = nVar.f230490g;
            finderChatEnterStruct.f53757p = nVar.f230491h;
            nVar.f230484a.post(new fk2.m(strV, nVar.f230492i, finderChatEnterStruct, nVar));
            nVar.f230485b = 0L;
            nVar.f230486c = "";
            nVar.f230487d = "";
            nVar.f230488e = "";
            nVar.f230489f = "";
            nVar.f230490g = 0L;
            nVar.f230491h = 0L;
            nVar.f230492i = 0L;
        }
    }

    @Override // ym.d
    public boolean J() {
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        return FinderPrefetchManager.getInstance().canShowEduTipsWithKey(ld0.emFinderNewbieGuideType_PrivateMsgTips) && t();
    }

    @Override // ym.d
    public void K(int i16, int i17, Intent intent) {
        if (i16 == 1010 && intent != null && intent.getBooleanExtra("KEY_HAS_CHANGE_ROLE", false)) {
            this.f186947d.g().finish();
            this.f186947d.g().overridePendingTransition(R.anim.p, R.anim.e1);
        }
    }

    @Override // ym.d
    public boolean Z() {
        boolean z16;
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        Activity context = this.f186947d.g();
        kotlin.jvm.internal.o.g(context, "context");
        FinderPrefetchManager finderPrefetchManager = FinderPrefetchManager.getInstance();
        ld0 ld0Var = ld0.emFinderNewbieGuideType_PrivateMsgTips;
        if (finderPrefetchManager.canShowEduTipsWithKey(ld0Var)) {
            com.tencent.mm.plugin.finder.view.w2 w2Var = new com.tencent.mm.plugin.finder.view.w2(context);
            w2Var.f(R.layout.e6o);
            View view = w2Var.f125216f;
            TextView textView = (TextView) view.findViewById(R.id.t4k);
            kotlin.jvm.internal.o.d(textView);
            com.tencent.mm.ui.sj.a(textView);
            TextView textView2 = (TextView) view.findViewById(R.id.t4i);
            textView2.setOnClickListener(new vv(w2Var));
            com.tencent.mm.ui.sj.a(textView2);
            ((TextView) view.findViewById(R.id.t4j)).setOnClickListener(new wv(context));
            w2Var.i();
            FinderPrefetchManager.getInstance().markShowOnceEduTipsWithKey(ld0Var);
            z16 = true;
        } else {
            z16 = false;
        }
        return z16 && t();
    }

    @Override // hx4.r
    public boolean d(final hx4.q qVar) {
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
        az azVar = az.f125793a;
        if (azVar.b()) {
            azVar.c(this.f186947d.g(), this.f186947d.r(), 2, new di5.a() { // from class: com.tencent.mm.ui.chatting.component.w2$$a
                @Override // di5.a
                public final Object invoke() {
                    pp$$a pp__a = (pp$$a) qVar;
                    pp__a.f192106a.d0(pp__a.f192107b);
                    return null;
                }
            });
            return false;
        }
        pp$$a pp__a = (pp$$a) qVar;
        pp__a.f192106a.d0(pp__a.f192107b);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i0() {
        /*
            Method dump skipped, instructions count: 586
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.w2.i0():void");
    }

    @Override // hx4.r
    public boolean k(String str) {
        return com.tencent.mm.storage.d3.N3(str);
    }

    @Override // hx4.r
    public boolean m(String str) {
        return com.tencent.mm.storage.d3.L3(str);
    }

    @Override // hx4.r
    public boolean t() {
        return com.tencent.mm.storage.d3.O3(this.f186947d.v());
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        View view;
        if (t()) {
            if (((l2) ((hx4.f) this.f186947d.f315255c.a(hx4.f.class))).j0() && (view = this.f188285g) != null) {
                view.setBackgroundResource(R.drawable.md);
            }
            i0();
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        ((t32.r1) ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).sd()).f360510i = true;
        ((f12.s1) ((pp2.a7) bv4.n0.c(pp2.a7.class))).sa(true);
        if (t()) {
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).pe().add(this.f188283e);
            ((com.tencent.mm.plugin.finder.service.t1) ((pp2.i5) bv4.n0.c(pp2.i5.class))).aa(this.f188284f);
            this.f186947d.f315264l.getStringExtra("Chat_User");
            B();
            pp2.k5 k5Var = (pp2.k5) bv4.n0.c(pp2.k5.class);
            String strV = this.f186947d.v();
            ((com.tencent.mm.plugin.finder.service.w1) k5Var).getClass();
            if (!(strV.length() == 0)) {
                if (!com.tencent.mm.storage.d3.O3(strV)) {
                    throw new RuntimeException("sessionId[" + strV + "] is not session");
                }
                ((dz0.w6) bv4.n0.c(dz0.w6.class)).Jc().x0(strV);
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f186947d.v())) {
                ((rd5.t0) rd5.t0.f344539d).p(new z2(this, this.f186947d.t()));
            }
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
            com.tencent.mm.plugin.finder.service.m4 m4Var = com.tencent.mm.plugin.finder.service.m4.f118706a;
            String strH = m4Var.h(this.f186947d.v());
            if (com.tencent.mm.storage.d3.L3(this.f186947d.r())) {
                Intent intent = this.f186947d.g().getIntent();
                int intExtra = intent != null ? intent.getIntExtra("key_finder_enter_scene", 0) : 0;
                pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
                String strV2 = this.f186947d.v();
                ((dz0.w6) f5Var).getClass();
                ah0.v.J(null, new dz0.u2(strV2, intExtra));
            }
            pp2.i9 i9Var = (pp2.i9) bv4.n0.c(pp2.i9.class);
            long j16 = com.tencent.mm.storage.d3.L3(strH) ? 2L : 1L;
            String strV3 = this.f186947d.v();
            ((dz0.a8) i9Var).getClass();
            fk2.n nVar = fk2.p.f230539f;
            nVar.getClass();
            nVar.f230485b = j16;
            nVar.f230486c = strH;
            nVar.f230489f = strV3;
            long jC = nt0.kc.c();
            nVar.f230492i = jC;
            nVar.f230488e = String.valueOf(jC);
            fk2.o5 o5Var = fk2.p.f230536c;
            if (o5Var.f230527a) {
                nVar.f230487d = o5Var.f230528b.f230367b;
            } else {
                fk2.o5 o5Var2 = fk2.p.f230535b;
                if (o5Var2.f230527a) {
                    nVar.f230487d = o5Var2.f230528b.f230367b;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("RecordFinderChatEnter", "onEnterChat:talkUserNameL" + nVar.f230486c + ", chatNameL" + nVar.f230489f + "\uff0c accountTypeL" + nVar.f230485b, null);
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
            boolean z16 = m4Var.e().R0(this.f186947d.v()).field_actionPermission == 0;
            ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).getClass();
            if (((Number) ((o32.g) ((oh5.n) a20.f119148o).getValue()).p()).intValue() == 1 && z16 && this.f188285g == null) {
                w3.d(this.f186947d.f315264l, R.id.s_n);
                View viewC = this.f186947d.c(R.id.s7o);
                this.f188285g = viewC;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewC, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/ChattingFinderComponent", "onChattingEnterAnimStart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewC.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewC, "com/tencent/mm/ui/chatting/component/ChattingFinderComponent", "onChattingEnterAnimStart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                int iB = is4.a.b(this.f186947d.g(), 60);
                ViewGroup viewGroupD = this.f186947d.o().d();
                if (!(viewGroupD.getTag(R.id.bgd) instanceof Integer)) {
                    viewGroupD.setTag(R.id.bgd, Integer.valueOf(iB));
                    viewGroupD.setPadding(viewGroupD.getPaddingLeft(), viewGroupD.getPaddingTop() + iB, viewGroupD.getPaddingRight(), viewGroupD.getPaddingBottom());
                    return;
                }
                int iIntValue = ((Integer) viewGroupD.getTag(R.id.bgd)).intValue();
                if (iB != iIntValue) {
                    int i16 = iB - iIntValue;
                    viewGroupD.setTag(R.id.bgd, Integer.valueOf(i16));
                    viewGroupD.setPadding(viewGroupD.getPaddingLeft(), viewGroupD.getPaddingTop() + i16, viewGroupD.getPaddingRight(), viewGroupD.getPaddingBottom());
                }
            }
        }
    }
}
