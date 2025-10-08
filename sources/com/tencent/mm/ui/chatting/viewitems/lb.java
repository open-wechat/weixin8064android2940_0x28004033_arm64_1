package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.SpannableString;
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

/* loaded from: classes7.dex */
public class lb extends a0 implements com.tencent.neattextview.textview.view.f {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f191707s;

    /* renamed from: u, reason: collision with root package name */
    public vb f191709u;

    /* renamed from: t, reason: collision with root package name */
    public CharSequence f191708t = "";

    /* renamed from: v, reason: collision with root package name */
    public int f191710v = -1;

    /* renamed from: w, reason: collision with root package name */
    public int f191711w = -1;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44609v9);
        db dbVar = new db();
        dbVar.a(ziVar, true);
        ziVar.setTag(dbVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x014d  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean K(android.view.MenuItem r13, nx4.c r14, com.tencent.mm.storage.i8 r15) {
        /*
            Method dump skipped, instructions count: 522
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.lb.K(android.view.MenuItem, nx4.c, com.tencent.mm.storage.i8):boolean");
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        String str = i8Var.G;
        if (str != null) {
            str.contains("announcement@all");
        }
        iq iqVar = (iq) view.getTag();
        int iC = iqVar.c();
        int i16 = iqVar.R;
        if (i16 == 1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgGroupSolitatireFrom", "\u63a5\u9f99\u6d88\u606f\u53f3\u952e\u83dc\u5355", null);
            if (gx2.g.G(i8Var)) {
                g4Var.c(iC, 151, 0, this.f191707s.q().getString(R.string.fsr), R.raw.icons_filled_continued_form);
            }
            if (!nt0.s9.w(i8Var)) {
                g4Var.c(iC, 102, 0, this.f191707s.q().getString(R.string.b3m), R.raw.icons_filled_copy);
                g4Var.c(iC, 111, 0, this.f191707s.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
            }
            oq4.l.g("favorite");
            g4Var.c(iC, 116, 0, this.f191707s.q().getString(R.string.hjg), R.raw.icons_filled_favorites);
            if (com.tencent.mm.app.plugin.k.a()) {
                if (i8Var.l2() && i8Var.e2()) {
                    g4Var.c(iC, 163, 0, view.getContext().getString(R.string.b46), R.raw.translate_off_filled);
                } else {
                    g4Var.c(iC, 124, 0, view.getContext().getString(R.string.b4a), R.raw.icons_filled_translate);
                }
            }
            if (!this.f191707s.D()) {
                g4Var.c(iC, 100, 0, this.f191707s.q().getString(R.string.b3p), R.raw.icons_filled_delete);
            }
            if (nt0.s9.z(i8Var)) {
                g4Var.clear();
                if (!this.f191707s.D()) {
                    g4Var.c(iC, 100, 0, view.getContext().getString(R.string.b3p), R.raw.icons_filled_delete);
                }
            }
        } else if (i16 == 2) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgGroupSolitatireFrom", "\u7ffb\u8bd1\u6d88\u606f\u53f3\u952e\u83dc\u5355", null);
            g4Var.c(iC, 141, 0, view.getContext().getString(R.string.b3m), R.raw.icons_filled_copy);
            g4Var.c(iC, TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS, 0, view.getContext().getString(R.string.f48634i24), R.raw.icons_filled_share);
            oq4.l.g("favorite");
            g4Var.c(iC, TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER, 0, view.getContext().getString(R.string.hjg), R.raw.icons_filled_favorites);
            if (!com.tencent.mm.app.plugin.k.a() || !i8Var.l2() || !i8Var.e2()) {
                return false;
            }
            g4Var.c(iC, 163, 0, view.getContext().getString(R.string.b46), R.raw.translate_off_filled);
            g4Var.c(iC, 164, 0, view.getContext().getString(R.string.lsg), R.raw.language_transfer_filled);
            g4Var.c(iC, 152, 0, view.getContext().getString(R.string.b3s), R.raw.icons_filled_feedback_error);
            return false;
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.neattextview.textview.view.f
    public boolean e(View view, MotionEvent motionEvent) {
        if (wb.b(view)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgGroupSolitatireFrom", "onDoubleTap solitaire fold double click", null);
            return true;
        }
        Intent intent = new Intent(view.getContext(), (Class<?>) TextPreviewUI.class);
        intent.putExtra("key_chat_from", view.getContext().getClass().getName());
        intent.addFlags(67108864);
        gt gtVar = (gt) view.getTag();
        if (gtVar != null) {
            CharSequence charSequenceA = ((MMNeat7extView) view).a();
            intent.putExtra("Chat_Msg_Id", gtVar.f180291a.getMsgId());
            intent.putExtra("Chat_User", gtVar.f180291a.V0());
            intent.putExtra("key_chat_text", charSequenceA);
            nx4.c cVar = this.f191707s;
            if (cVar != null) {
                intent.putExtra("is_group_chat", cVar.B());
            }
            Context context = view.getContext();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgGroupSolitatire$ChattingItemAppMsgGroupSolitatireFrom", "onDoubleTap", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgGroupSolitatire$ChattingItemAppMsgGroupSolitatireFrom", "onDoubleTap", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            tw4.f.h(view.getContext());
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public com.tencent.mm.storage.d8 g(com.tencent.mm.storage.i8 i8Var, Context context, nx4.p pVar) {
        return new wp(i8Var);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) throws Exception {
        kq kqVarP0;
        String strC1;
        ViewStub viewStub;
        int i16;
        String str2;
        this.f191707s = cVar;
        ((com.tencent.mm.ui.chatting.component.d6) ((hx4.y) cVar.f315255c.a(hx4.y.class))).j0(i8Var);
        db dbVar = (db) g0Var;
        dbVar.f190794b.setTag(R.id.bon, Long.valueOf(i8Var.getMsgId()));
        dbVar.f190794b.setTag(R.id.rfh, i8Var.V0());
        dbVar.f190794b.setTag(R.id.bom, Boolean.TRUE);
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        wb.a(cVar, dbVar);
        if (qVarU == null || qVarU.f347435i != 53) {
            return;
        }
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str3 = qVarU.f347415d;
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str3);
        String str4 = (mVarG == null || (str2 = mVarG.field_appName) == null || str2.trim().length() <= 0) ? qVarU.G : mVarG.field_appName;
        String str5 = qVarU.f347415d;
        if (str5 == null || str5.length() <= 0 || !com.tencent.mm.ui.chatting.l5.t(str4)) {
            dbVar.f190795c.setVisibility(8);
        } else {
            dbVar.f190795c.setText(cVar.q().getString(R.string.f46858b65, ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ba(cVar.g(), mVarG, str4)));
            dbVar.f190795c.setVisibility(0);
            com.tencent.mm.ui.chatting.l5.o(cVar, dbVar.f190795c, qVarU.f347415d);
            com.tencent.mm.ui.chatting.l5.s(cVar, dbVar.f190795c, qVarU.f347415d);
        }
        if (gx2.g.G(i8Var)) {
            dbVar.f190795c.setText(cVar.q().getString(R.string.fsw));
            dbVar.f190795c.setVisibility(0);
            dbVar.f190795c.setOnClickListener(new eb(this, i8Var, cVar));
        }
        String str6 = qVarU.f347495x;
        if (str6 == null || str6.length() <= 0) {
            dbVar.f190796d.setVisibility(8);
        } else {
            C(cVar, dbVar.f190796d, gt.a(qVarU.f347495x));
            dbVar.f190796d.setVisibility(0);
        }
        wy4.h.f418166a.a(dbVar.f190794b, i8Var, cVar.B(), str);
        Bundle bundleC = dq.c(i8Var, cVar, str);
        com.tencent.mm.pluginsdk.ui.span.j1.f180778g.b(bundleC, vt0.d.a(i8Var.V0()));
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = dbVar.f190794b.getContext();
        String str7 = qVarU.f347423f;
        int textSize = (int) dbVar.f190794b.getTextSize();
        x90.r rVar = x90.x.f421566i1;
        SpannableString spannableStringMa = ((w90.e) xVar).Ma(context, str7, textSize, 1, bundleC, rVar);
        String strC = wb.c(dbVar.f190794b.getContext(), cVar, qVarU.f347423f, spannableStringMa, dbVar.f190794b, i8Var, 1);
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
        iq iqVar = new iq(i8Var, cVar.B(), dbVar, null);
        boolean zM = l73.i.m(i8Var);
        Context context2 = dbVar.f190794b.getContext();
        dbVar.f190794b.setTag(R.id.nwp, Boolean.TRUE);
        if (dbVar.f190797e == null) {
            o55.r rVar2 = new o55.r(context2, dbVar.f190794b);
            dbVar.f190797e = rVar2;
            rVar2.L = new fb(this, cVar, dbVar, i8Var);
            rVar2.C = true;
            rVar2.f316751y = new gb(this, context2, dbVar, zM);
            rVar2.f316750x = new hb(this, dbVar, context2, cVar);
        }
        if (nt0.s9.z(i8Var)) {
            dbVar.f190794b.setTag(R.id.nwp, Boolean.FALSE);
            dbVar.f190794b.setOnTouchListener(dbVar.f190799g);
            dbVar.f190794b.setOnLongClickListener(q(cVar));
            MMNeat7extView mMNeat7extView = dbVar.f190794b;
            if (this.f191709u == null) {
                this.f191709u = new vb(this.f191707s);
            }
            mMNeat7extView.setOnClickListener(this.f191709u);
        } else {
            int i17 = nt0.s9.i(i8Var);
            if (i17 <= 0 || i17 >= r55.u.m(dbVar.f190794b).length()) {
                i17 = 0;
            }
            q0 q0VarQ = q(cVar);
            r55.r rVarT = t(q0VarQ);
            r55.t tVar = dbVar.f190798f;
            if (tVar != null) {
                tVar.b();
            }
            int[] iArr2 = new int[2];
            MMNeat7extView mMNeat7extView2 = dbVar.f190794b;
            if (mMNeat7extView2 != null) {
                mMNeat7extView2.getLocationInWindow(iArr2);
                int i18 = iArr2[0];
                if (i18 == 0) {
                    Rect rect = new Rect();
                    dbVar.f190794b.getGlobalVisibleRect(rect);
                    i18 = rect.left;
                }
                i16 = i18;
            } else {
                i16 = 0;
            }
            MMNeat7extView mMNeat7extView3 = dbVar.f190794b;
            o55.r rVar3 = dbVar.f190797e;
            if (this.f191709u == null) {
                this.f191709u = new vb(this.f191707s);
            }
            r55.m mVar = new r55.m(mMNeat7extView3, rVar3, rVarT, this.f191709u, dbVar.f190799g);
            mVar.f342633g = R.color.a3y;
            mVar.f342634h = 18;
            mVar.f342632f = R.color.f35692j6;
            if (i16 != 0) {
                mVar.a(i16 + com.tencent.mm.ui.lk.e(dbVar.f190794b.getContext(), R.dimen.f36506cn));
            }
            r55.t tVar2 = new r55.t(mVar);
            dbVar.f190798f = tVar2;
            dbVar.f190800h = new ub(tVar2);
            tVar2.f342662d = new ib(this);
            if (arrayList.size() > 0) {
                ArrayList arrayList2 = dbVar.f190798f.f342671m;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
            }
            q0VarQ.f192130i = new jb(this, dbVar);
            r55.t tVar3 = dbVar.f190798f;
            tVar3.f342683y = i17;
            tVar3.R = dbVar.f190800h;
        }
        dbVar.f190794b.setOnDoubleClickListener(this);
        dbVar.f190794b.setTag(iqVar);
        dbVar.f190794b.setTextListener(new kb(this, dbVar));
        dbVar.f190794b.setMaxLines(Integer.MAX_VALUE);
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
                return;
            }
            return;
        }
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
        i2VarC.i("preUsername", w(this.f191707s, i8Var));
        i2VarC.i("preChatName", v(this.f191707s, i8Var));
        x90.r rVar4 = x90.x.f421566i1;
        ((w90.e) xVar2).getClass();
        SpannableString spannableStringS = com.tencent.mm.pluginsdk.ui.span.a0.s(context3, strC1, textSize2, 1, bundleA, strA, 0, rVar4, true);
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgGroupSolitatireFrom", "spannableString\uff1a%s", spannableStringS);
        dbVar.f190804l.e(spannableStringS, kqVarP0, i8Var.getMsgId());
        dbVar.f190804l.setBrandWording(com.tencent.mm.sdk.platformtools.x8.K0(i8Var.Z0()) ? cVar.q().getString(R.string.jxn) : i8Var.Z0());
        if (com.tencent.mm.sdk.platformtools.x8.K0(strC1)) {
            return;
        }
        iq iqVar2 = new iq(i8Var, cVar.B(), dbVar, null);
        iqVar2.R = 2;
        dbVar.f190804l.setTag(iqVar2);
        ChattingItemTranslate chattingItemTranslate3 = dbVar.f190804l;
        if (this.f191709u == null) {
            this.f191709u = new vb(this.f191707s);
        }
        chattingItemTranslate3.setOnClickListener(this.f191709u);
        dbVar.f190804l.setOnDoubleClickListener(this);
        dbVar.f190804l.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) iVar.a(hx4.w.class))).f186784s1);
        dbVar.f190804l.setOnLongClickListener(q(cVar));
        dbVar.f190804l.setVisibility(0);
    }
}
