package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.SpannableString;
import android.util.Pair;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.TextPreviewUI;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.thumbplayer.api.TPOptionalID;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class tb extends a0 implements com.tencent.neattextview.textview.view.f, com.tencent.mm.ui.chatting.a6 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f192650s;

    /* renamed from: u, reason: collision with root package name */
    public vb f192652u;

    /* renamed from: t, reason: collision with root package name */
    public CharSequence f192651t = "";

    /* renamed from: v, reason: collision with root package name */
    public int f192653v = -1;

    /* renamed from: w, reason: collision with root package name */
    public int f192654w = -1;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44658wt);
        db dbVar = new db();
        dbVar.a(ziVar, true);
        ziVar.setTag(dbVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0152  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean K(android.view.MenuItem r13, nx4.c r14, com.tencent.mm.storage.i8 r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 530
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.tb.K(android.view.MenuItem, nx4.c, com.tencent.mm.storage.i8):boolean");
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) throws Resources.NotFoundException {
        int i16;
        int i17;
        int i18;
        String str = i8Var.G;
        boolean z16 = str != null && str.contains("announcement@all");
        iq iqVar = (iq) view.getTag();
        int iC = iqVar.c();
        int i19 = iqVar.R;
        if (i19 == 1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgGroupSolitatireTo", "\u63a5\u9f99\u6d88\u606f\u53f3\u952e\u83dc\u5355", null);
            if (gx2.g.G(i8Var)) {
                String string = this.f192650s.q().getString(R.string.fsr);
                i16 = 2;
                i17 = R.string.b3m;
                i18 = R.string.f48634i24;
                g4Var.c(iC, 151, 0, string, R.raw.icons_filled_continued_form);
            } else {
                i16 = 2;
                i17 = R.string.b3m;
                i18 = R.string.f48634i24;
            }
            if (!nt0.s9.w(i8Var)) {
                g4Var.c(iC, 102, 0, this.f192650s.q().getString(i17), R.raw.icons_filled_copy);
                g4Var.c(iC, 111, 0, this.f192650s.q().getString(i18), R.raw.icons_filled_share);
            }
            if (i8Var.S0() == 5) {
                g4Var.c(iC, 103, 0, view.getContext().getString(R.string.b5i), R.raw.icons_filled_refresh);
            }
            oq4.l.g("favorite");
            g4Var.c(iC, 116, 0, this.f192650s.q().getString(R.string.hjg), R.raw.icons_filled_favorites);
            if (!z16 && !i8Var.w2() && ((i8Var.S0() == i16 || i8Var.S0() == 3 || i8Var.k2() == 1) && a0.H(i8Var, this.f192650s) && a0.F(i8Var.V0()) && !this.f192650s.y())) {
                g4Var.c(iC, 123, 0, view.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
            }
            if (com.tencent.mm.app.plugin.k.a()) {
                if (i8Var.l2() && i8Var.e2()) {
                    g4Var.c(iC, 163, 0, view.getContext().getString(R.string.b46), R.raw.translate_off_filled);
                } else {
                    g4Var.c(iC, 124, 0, view.getContext().getString(R.string.b4a), R.raw.icons_filled_translate);
                }
            }
            if (!this.f192650s.D()) {
                g4Var.c(iC, 100, 0, this.f192650s.q().getString(R.string.b3p), R.raw.icons_filled_delete);
            }
        } else if (i19 == 2) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgGroupSolitatireTo", "\u7ffb\u8bd1\u6d88\u606f\u53f3\u952e\u83dc\u5355", null);
            g4Var.c(iC, 141, 0, view.getContext().getString(R.string.b3m), R.raw.icons_filled_copy);
            g4Var.c(iC, TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS, 0, view.getContext().getString(R.string.f48634i24), R.raw.icons_filled_share);
            oq4.l.g("favorite");
            g4Var.c(iC, TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER, 0, view.getContext().getString(R.string.hjg), R.raw.icons_filled_favorites);
            if (com.tencent.mm.app.plugin.k.a() && i8Var.l2() && i8Var.e2()) {
                g4Var.c(iC, 163, 0, view.getContext().getString(R.string.b46), R.raw.translate_off_filled);
                g4Var.c(iC, 164, 0, view.getContext().getString(R.string.lsg), R.raw.language_transfer_filled);
                g4Var.c(iC, 152, 0, view.getContext().getString(R.string.b3s), R.raw.icons_filled_feedback_error);
            }
            return false;
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    public final void Z(com.tencent.mm.storage.i8 i8Var) throws Throwable {
        if (i8Var.J2()) {
            hx2.a aVarR0 = ((cx2.e) bv4.n0.c(cx2.e.class)).fa().R0(i8Var.V0(), i8Var.Z1(), true);
            if (aVarR0 != null && com.tencent.mm.sdk.platformtools.x8.B0(aVarR0.field_firstMsgId, i8Var.getMsgId())) {
                aVarR0.field_firstMsgId = 0L;
                ((cx2.e) bv4.n0.c(cx2.e.class)).fa().e1(aVarR0, true);
            }
            Pair pairZ = com.tencent.mm.pluginsdk.model.app.t0.z(i8Var);
            if (pairZ != null) {
                gx2.p pVarDa = ((cx2.e) bv4.n0.c(cx2.e.class)).da();
                long msgId = i8Var.getMsgId();
                long jLongValue = ((Long) pairZ.second).longValue();
                ConcurrentHashMap concurrentHashMap = pVarDa.f256812a;
                Pair pair = (Pair) concurrentHashMap.remove(Long.valueOf(msgId));
                ConcurrentHashMap concurrentHashMap2 = pVarDa.f256813b;
                Boolean bool = (Boolean) concurrentHashMap2.remove(Long.valueOf(msgId));
                if (pair != null) {
                    concurrentHashMap.put(Long.valueOf(jLongValue), pair);
                    concurrentHashMap2.put(Long.valueOf(jLongValue), bool);
                }
            }
            nt0.g9.f(i8Var.getMsgId(), i8Var.V0());
            this.f192650s.H(true);
        }
    }

    @Override // com.tencent.mm.ui.chatting.a6
    public void a(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) throws Throwable {
        Z(i8Var);
    }

    @Override // com.tencent.neattextview.textview.view.f
    public boolean e(View view, MotionEvent motionEvent) {
        gt gtVar;
        if (wb.b(view)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgGroupSolitatireTo", "onDoubleTap solitaire fold double click", null);
            return true;
        }
        CharSequence charSequenceA = ((MMNeat7extView) view).a();
        Intent intent = new Intent(view.getContext(), (Class<?>) TextPreviewUI.class);
        intent.addFlags(67108864);
        intent.putExtra("key_chat_text", charSequenceA);
        intent.putExtra("key_chat_from", view.getContext().getClass().getName());
        if ((view.getTag() instanceof gt) && (gtVar = (gt) view.getTag()) != null) {
            intent.putExtra("Chat_Msg_Id", gtVar.f180291a.getMsgId());
            intent.putExtra("Chat_User", gtVar.f180291a.V0());
        }
        nx4.c cVar = this.f192650s;
        if (cVar != null) {
            intent.putExtra("is_group_chat", cVar.B());
        }
        Context context = view.getContext();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgGroupSolitatire$ChattingItemAppMsgGroupSolitatireTo", "onDoubleTap", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgGroupSolitatire$ChattingItemAppMsgGroupSolitatireTo", "onDoubleTap", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        tw4.f.h(view.getContext());
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public com.tencent.mm.storage.d8 g(com.tencent.mm.storage.i8 i8Var, Context context, nx4.p pVar) {
        return new wp(i8Var);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) throws Exception {
        int i16;
        kq kqVarP0;
        String strC1;
        ViewStub viewStub;
        String str2;
        db dbVar = (db) g0Var;
        this.f192650s = cVar;
        ((com.tencent.mm.ui.chatting.component.d6) ((hx4.y) cVar.f315255c.a(hx4.y.class))).j0(i8Var);
        dbVar.f190794b.setTag(R.id.bon, Long.valueOf(i8Var.getMsgId()));
        dbVar.f190794b.setTag(R.id.rfh, i8Var.V0());
        dbVar.f190794b.setTag(R.id.bom, Boolean.TRUE);
        wb.a(cVar, dbVar);
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        wy4.h.f418166a.a(dbVar.f190794b, i8Var, cVar.B(), str);
        Bundle bundleC = dq.c(i8Var, cVar, str);
        com.tencent.mm.pluginsdk.ui.span.j1.f180778g.b(bundleC, vt0.d.a(i8Var.V0()));
        if (qVarU == null || qVarU.f347435i != 53) {
            return;
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = dbVar.f190794b.getContext();
        String str3 = qVarU.f347423f;
        int textSize = (int) dbVar.f190794b.getTextSize();
        x90.r rVar = x90.x.f421566i1;
        SpannableString spannableStringMa = ((w90.e) xVar).Ma(context, str3, textSize, 4, bundleC, rVar);
        String strC = wb.c(dbVar.f190794b.getContext(), cVar, qVarU.f347423f, spannableStringMa, dbVar.f190794b, i8Var, 4);
        dbVar.f190794b.setClickable(true);
        ArrayList arrayList = dbVar.f190801i;
        if (spannableStringMa != null) {
            SpannableString spannableStringMa2 = ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ma(dbVar.f190794b.getContext(), strC, (int) dbVar.f190794b.getTextSize(), 1, bundleC, rVar);
            com.tencent.mm.pluginsdk.ui.span.x0[] x0VarArr = (com.tencent.mm.pluginsdk.ui.span.x0[]) spannableStringMa2.getSpans(0, spannableStringMa.length(), com.tencent.mm.pluginsdk.ui.span.x0.class);
            arrayList.clear();
            for (com.tencent.mm.pluginsdk.ui.span.x0 x0Var : x0VarArr) {
                int[] iArr = {spannableStringMa2.getSpanStart(x0Var), spannableStringMa2.getSpanEnd(x0Var), a0.u(x0Var)};
                if (iArr[1] - iArr[0] < strC.length()) {
                    arrayList.add(iArr);
                }
            }
        }
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str4 = qVarU.f347415d;
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str4);
        String str5 = (mVarG == null || (str2 = mVarG.field_appName) == null || str2.trim().length() <= 0) ? qVarU.G : mVarG.field_appName;
        String str6 = qVarU.f347415d;
        if (str6 == null || str6.length() <= 0 || !com.tencent.mm.ui.chatting.l5.t(str5)) {
            dbVar.f190795c.setVisibility(8);
        } else {
            dbVar.f190795c.setText(cVar.q().getString(R.string.f46858b65, ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ba(cVar.g(), mVarG, str5)));
            dbVar.f190795c.setVisibility(0);
            com.tencent.mm.ui.chatting.l5.o(cVar, dbVar.f190795c, qVarU.f347415d);
            com.tencent.mm.ui.chatting.l5.s(cVar, dbVar.f190795c, qVarU.f347415d);
        }
        if (gx2.g.G(i8Var)) {
            dbVar.f190795c.setText(cVar.q().getString(R.string.fsw));
            dbVar.f190795c.setVisibility(0);
            dbVar.f190795c.setOnClickListener(new mb(this, i8Var, cVar));
        }
        V(dbVar, i8Var.S0() < 2, true);
        iq iqVar = new iq(i8Var, cVar.B(), dbVar, null);
        boolean zM = l73.i.m(i8Var);
        Context context2 = dbVar.f190794b.getContext();
        dbVar.f190794b.setTag(R.id.nwp, Boolean.TRUE);
        if (dbVar.f190797e == null) {
            o55.r rVar2 = new o55.r(context2, dbVar.f190794b);
            dbVar.f190797e = rVar2;
            rVar2.L = new nb(this, cVar, dbVar, i8Var);
            rVar2.C = true;
            rVar2.f316751y = new ob(this, context2, zM);
            rVar2.f316750x = new pb(this, dbVar, context2, cVar);
        }
        q0 q0VarQ = q(cVar);
        r55.r rVarT = t(q(cVar));
        r55.t tVar = dbVar.f190798f;
        if (tVar != null) {
            tVar.b();
        }
        int[] iArr2 = new int[2];
        MMNeat7extView mMNeat7extView = dbVar.f190794b;
        if (mMNeat7extView != null) {
            mMNeat7extView.getLocationInWindow(iArr2);
            i16 = iArr2[0];
            if (i16 == 0) {
                Rect rect = new Rect();
                dbVar.f190794b.getGlobalVisibleRect(rect);
                i16 = rect.left;
            }
        } else {
            i16 = 0;
        }
        MMNeat7extView mMNeat7extView2 = dbVar.f190794b;
        o55.r rVar3 = dbVar.f190797e;
        if (this.f192652u == null) {
            this.f192652u = new vb(this.f192650s);
        }
        r55.m mVar = new r55.m(mMNeat7extView2, rVar3, rVarT, this.f192652u, dbVar.f190799g);
        mVar.f342633g = R.color.f35647hv;
        mVar.f342634h = 18;
        mVar.f342632f = R.color.f35645ht;
        if (i16 != 0) {
            mVar.a(i16 + com.tencent.mm.ui.lk.e(dbVar.f190794b.getContext(), R.dimen.f36490c9));
        }
        r55.t tVar2 = new r55.t(mVar);
        dbVar.f190798f = tVar2;
        dbVar.f190800h = new ub(tVar2);
        tVar2.f342662d = new qb(this);
        if (arrayList.size() > 0) {
            ArrayList arrayList2 = dbVar.f190798f.f342671m;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        q0VarQ.f192130i = new rb(this, dbVar);
        dbVar.f190798f.R = dbVar.f190800h;
        dbVar.f190794b.setOnDoubleClickListener(this);
        dbVar.f190794b.setTag(iqVar);
        dbVar.f190794b.setTextListener(new sb(this, dbVar));
        kq kqVar = kq.NoTransform;
        boolean zA = com.tencent.mm.app.plugin.k.a();
        com.tencent.mm.ui.chatting.manager.i iVar = cVar.f315255c;
        if (zA) {
            strC1 = (i8Var.l2() && i8Var.e2()) ? i8Var.c1() : null;
            kqVarP0 = ((com.tencent.mm.ui.chatting.component.cj) ((hx4.z1) iVar.a(hx4.z1.class))).p0(i8Var);
        } else {
            kqVarP0 = kqVar;
            strC1 = null;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strC1) && kqVarP0 == kqVar) {
            ChattingItemTranslate chattingItemTranslate = dbVar.f190804l;
            if (chattingItemTranslate != null) {
                chattingItemTranslate.setVisibility(8);
            }
        } else {
            if (dbVar.f190804l == null && (viewStub = dbVar.f190803k) != null) {
                ChattingItemTranslate chattingItemTranslate2 = (ChattingItemTranslate) viewStub.inflate();
                dbVar.f190804l = chattingItemTranslate2;
                chattingItemTranslate2.c();
            }
            Bundle bundleA = com.tencent.mm.pluginsdk.ui.span.j1.f180778g.a(vt0.d.a(i8Var.V0()));
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            Context context3 = dbVar.f190794b.getContext();
            int textSize2 = (int) dbVar.f190794b.getTextSize();
            String strA = nt0.k2.a("" + i8Var.P0());
            nt0.i2 i2VarC = nt0.k2.d().c(strA, true);
            i2VarC.i("prePublishId", "msg_" + i8Var.P0());
            i2VarC.i("preUsername", w(this.f192650s, i8Var));
            i2VarC.i("preChatName", v(this.f192650s, i8Var));
            x90.r rVar4 = x90.x.f421566i1;
            ((w90.e) xVar2).getClass();
            SpannableString spannableStringS = com.tencent.mm.pluginsdk.ui.span.a0.s(context3, strC1, textSize2, 1, bundleA, strA, 0, rVar4, true);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgGroupSolitatireTo", "spannableString\uff1a%s", spannableStringS);
            dbVar.f190804l.e(spannableStringS, kqVarP0, i8Var.getMsgId());
            dbVar.f190804l.setBrandWording(com.tencent.mm.sdk.platformtools.x8.K0(i8Var.Z0()) ? cVar.q().getString(R.string.jxn) : i8Var.Z0());
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strC1)) {
                iq iqVar2 = new iq(i8Var, cVar.B(), dbVar, null);
                iqVar2.R = 2;
                dbVar.f190804l.setTag(iqVar2);
                ChattingItemTranslate chattingItemTranslate3 = dbVar.f190804l;
                if (this.f192652u == null) {
                    this.f192652u = new vb(this.f192650s);
                }
                chattingItemTranslate3.setOnClickListener(this.f192652u);
                dbVar.f190804l.setOnDoubleClickListener(this);
                dbVar.f190804l.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) iVar.a(hx4.w.class))).f186784s1);
                dbVar.f190804l.setOnLongClickListener(q(cVar));
                dbVar.f190804l.setVisibility(0);
            }
        }
        R(dbVar, i8Var, cVar.r(), cVar.B(), cVar, this);
    }
}
