package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.TextPreviewUI;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.thumbplayer.api.TPOptionalID;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public abstract class pp extends a0 implements com.tencent.neattextview.textview.view.f, com.tencent.mm.ui.chatting.a6 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f192101s;

    /* renamed from: t, reason: collision with root package name */
    public bq f192102t;

    /* renamed from: u, reason: collision with root package name */
    public CharSequence f192103u = "";

    /* renamed from: v, reason: collision with root package name */
    public int f192104v = -1;

    /* renamed from: w, reason: collision with root package name */
    public int f192105w = -1;

    private void c0(com.tencent.mm.storage.i8 i8Var) {
        hx4.r rVar = (hx4.r) this.f192101s.f315255c.a(hx4.r.class);
        if (rVar.t()) {
            rVar.d(new pp$$a(this, i8Var));
        } else {
            d0(i8Var);
        }
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44640w7);
        cq cqVar = new cq();
        cqVar.a(ziVar, false);
        ziVar.setTag(cqVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0131  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean L(android.view.MenuItem r16, final nx4.c r17, com.tencent.mm.ui.chatting.viewitems.gt r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 642
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.pp.L(android.view.MenuItem, nx4.c, com.tencent.mm.ui.chatting.viewitems.gt):boolean");
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        String str = i8Var.G;
        if (str != null) {
            str.contains("announcement@all");
        }
        if (!i8Var.a3() && !i8Var.W2() && i8Var.getType() != 1107296305) {
            return true;
        }
        iq iqVar = (iq) view.getTag();
        int iC = iqVar.c();
        int i16 = iqVar.R;
        if (i16 == 1) {
            if (i8Var.a3()) {
                if (gx2.g.G(i8Var)) {
                    g4Var.c(iC, 151, 0, this.f192101s.q().getString(R.string.fsr), R.raw.icons_filled_continued_form);
                }
                if (!nt0.s9.x(i8Var) && !nt0.s9.w(i8Var)) {
                    g4Var.c(iC, 102, 0, view.getContext().getString(R.string.b3m), R.raw.icons_filled_copy);
                }
            }
            if (!nt0.s9.x(i8Var) && !nt0.s9.w(i8Var)) {
                g4Var.c(iC, 108, 0, view.getContext().getString(R.string.f48634i24), R.raw.icons_filled_share);
            }
            if (i8Var.S0() == 5) {
                g4Var.c(iC, 103, 0, view.getContext().getString(R.string.b5i), R.raw.icons_filled_refresh);
            }
            oq4.l.g("favorite");
            g4Var.c(iC, 116, 0, view.getContext().getString(R.string.hjg), R.raw.icons_filled_favorites);
            if (!i8Var.w2() && i8Var.a3() && ((i8Var.L1() || i8Var.k2() == 1) && a0.H(i8Var, this.f192101s) && a0.F(i8Var.V0()) && !this.f192101s.y())) {
                g4Var.c(iC, 123, 0, view.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
            }
            if (com.tencent.mm.app.plugin.k.a() && com.tencent.mm.plugin.record.ui.k2.b(i8Var.j())) {
                if (i8Var.l2() && i8Var.e2()) {
                    g4Var.c(iC, 163, 0, view.getContext().getString(R.string.b46), R.raw.translate_off_filled);
                } else {
                    g4Var.c(iC, 124, 0, view.getContext().getString(R.string.b4a), R.raw.icons_filled_translate);
                }
            }
            if (!this.f192101s.D()) {
                g4Var.c(iC, 100, 0, view.getContext().getString(R.string.b3p), R.raw.icons_filled_delete);
            }
            if (nt0.s9.z(i8Var) || nt0.s9.j(i8Var) == 4) {
                g4Var.clear();
                if (!this.f192101s.D()) {
                    g4Var.c(iC, 100, 0, view.getContext().getString(R.string.b3p), R.raw.icons_filled_delete);
                }
            }
        } else if (i16 == 2) {
            g4Var.c(iC, 141, 0, view.getContext().getString(R.string.b3m), R.raw.icons_filled_copy);
            g4Var.c(iC, TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS, 0, view.getContext().getString(R.string.f48634i24), R.raw.icons_filled_share);
            oq4.l.g("favorite");
            g4Var.c(iC, TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER, 0, view.getContext().getString(R.string.hjg), R.raw.icons_filled_favorites);
            if (com.tencent.mm.app.plugin.k.a() && i8Var.l2() && i8Var.e2()) {
                g4Var.c(iC, 163, 0, view.getContext().getString(R.string.b46), R.raw.translate_off_filled);
                g4Var.c(iC, 164, 0, view.getContext().getString(R.string.lsg), R.raw.language_transfer_filled);
                g4Var.c(iC, 152, 0, view.getContext().getString(R.string.b3s), R.raw.icons_filled_feedback_error);
            }
            g4Var.c(iC, 4, 0, view.getContext().getString(R.string.f46845b44), R.raw.icons_filled_search_logo);
            return false;
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    public String Z(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var == null) {
            return null;
        }
        String strA = nt0.k2.a("" + i8Var.P0());
        nt0.i2 i2VarC = nt0.k2.d().c(strA, true);
        i2VarC.i("prePublishId", "msg_" + i8Var.P0());
        i2VarC.i("preUsername", w(this.f192101s, i8Var));
        i2VarC.i("preChatName", v(this.f192101s, i8Var));
        return strA;
    }

    @Override // com.tencent.mm.ui.chatting.a6
    public void a(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        i8Var.unsetOmittedFailResend();
        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).vb(i8Var.getMsgId(), i8Var, true);
        if (i8Var.a3() && i8Var.J0() == 1) {
            c0(i8Var);
        }
    }

    public void a0(cq cqVar, com.tencent.mm.storage.i8 i8Var, boolean z16, boolean z17, boolean z18) {
        if (z16 || z17 || z18) {
            cqVar.f190748b.setTag(R.id.nwp, Boolean.FALSE);
            cqVar.f190748b.setOnTouchListener(cqVar.f190756j);
            cqVar.f190748b.setOnLongClickListener(q(this.f192101s));
            MMNeat7extView mMNeat7extView = cqVar.f190748b;
            if (this.f192102t == null) {
                this.f192102t = new bq(this.f192101s);
            }
            mMNeat7extView.setOnClickListener(this.f192102t);
        } else {
            int i16 = nt0.s9.i(i8Var);
            int i17 = 0;
            if (i16 <= 0 || i16 >= r55.u.m(cqVar.f190748b).length()) {
                i16 = 0;
            }
            r55.t tVar = cqVar.f190755i;
            if (tVar != null) {
                tVar.b();
            }
            q0 q0VarQ = q(this.f192101s);
            r55.r rVarT = t(q(this.f192101s));
            int[] iArr = new int[2];
            MMNeat7extView mMNeat7extView2 = cqVar.f190748b;
            if (mMNeat7extView2 != null) {
                mMNeat7extView2.getLocationInWindow(iArr);
                i17 = iArr[0];
                if (i17 == 0) {
                    Rect rect = new Rect();
                    cqVar.f190748b.getGlobalVisibleRect(rect);
                    i17 = rect.left;
                }
            }
            MMNeat7extView mMNeat7extView3 = cqVar.f190748b;
            o55.r rVar = cqVar.f190754h;
            if (this.f192102t == null) {
                this.f192102t = new bq(this.f192101s);
            }
            r55.m mVar = new r55.m(mMNeat7extView3, rVar, rVarT, this.f192102t, cqVar.f190756j);
            mVar.f342633g = R.color.f35647hv;
            mVar.f342634h = 18;
            mVar.f342632f = R.color.f35645ht;
            if (i17 != 0) {
                mVar.a(i17 + com.tencent.mm.ui.lk.e(cqVar.f190748b.getContext(), R.dimen.f36490c9));
            }
            r55.t tVar2 = new r55.t(mVar);
            cqVar.f190755i = tVar2;
            cqVar.f190757k = new yp(tVar2);
            tVar2.f342662d = new qp(this);
            ArrayList arrayList = cqVar.f190758l;
            if (arrayList.size() > 0) {
                ArrayList arrayList2 = cqVar.f190755i.f342671m;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
            }
            rp rpVar = new rp(this, cqVar);
            r55.t tVar3 = cqVar.f190755i;
            tVar3.f342683y = i16;
            q0VarQ.f192130i = rpVar;
            tVar3.R = cqVar.f190757k;
        }
        cqVar.f190748b.setOnDoubleClickListener(this);
        cqVar.f190748b.setTextListener(new sp(this, cqVar));
    }

    public void b0(cq cqVar, com.tencent.mm.storage.i8 i8Var, Bundle bundle, String str, kq kqVar) throws Exception {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) && kqVar == kq.NoTransform) {
            ChattingItemTranslate chattingItemTranslate = cqVar.f190751e;
            if (chattingItemTranslate != null) {
                chattingItemTranslate.setVisibility(8);
                return;
            }
            return;
        }
        if (cqVar.f190751e == null) {
            ChattingItemTranslate chattingItemTranslate2 = (ChattingItemTranslate) cqVar.f190750d.inflate();
            cqVar.f190751e = chattingItemTranslate2;
            chattingItemTranslate2.c();
        }
        cqVar.f190751e.e(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).lb(cqVar.f190748b.getContext(), str, (int) cqVar.f190748b.getTextSize(), 1, bundle, Z(i8Var)), kqVar, i8Var.getMsgId());
        cqVar.f190751e.setBrandWording(com.tencent.mm.sdk.platformtools.x8.K0(i8Var.Z0()) ? this.f192101s.q().getString(R.string.jxn) : i8Var.Z0());
        q0 q0VarQ = q(this.f192101s);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            iq iqVar = new iq(i8Var, this.f192101s.B(), cqVar, null);
            iqVar.R = 2;
            cqVar.f190751e.getContentView().setTag(iqVar);
            ChattingItemTranslate chattingItemTranslate3 = cqVar.f190751e;
            if (this.f192102t == null) {
                this.f192102t = new bq(this.f192101s);
            }
            chattingItemTranslate3.setOnClickListener(this.f192102t);
            cqVar.f190751e.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f192101s.f315255c.a(hx4.w.class))).f186784s1);
            cqVar.f190751e.setOnDoubleClickListener(this);
            cqVar.f190751e.setVisibility(0);
        }
        if (cqVar.f190759m != null || com.tencent.mm.sdk.platformtools.x8.J0(r55.u.m(cqVar.f190751e.getContentView()))) {
            return;
        }
        nx4.c cVar = this.f192101s;
        dq.e(cVar, cqVar, i8Var, q0VarQ, t(q(cVar)));
    }

    public final void d0(com.tencent.mm.storage.i8 i8Var) {
        if (!this.f192101s.v().equals("medianote")) {
            ((lv0.b0) nt0.n8.b().x()).f(new lv0.n(i8Var.V0(), i8Var.P0()));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ResendMsgLogic", "resendTextMsg, msgId:%d", Long.valueOf(i8Var.getMsgId()));
        com.tencent.mm.ui.chatting.fb.f(i8Var);
        this.f192101s.H(true);
    }

    @Override // com.tencent.neattextview.textview.view.f
    public boolean e(View view, MotionEvent motionEvent) {
        String strL0;
        if (wb.b(view)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemTextToBase", "onDoubleTap solitaire fold double click", null);
            return true;
        }
        if (com.tencent.mm.ui.fk.f195511c.a()) {
            return true;
        }
        Intent intent = new Intent(this.f192101s.g(), (Class<?>) TextPreviewUI.class);
        intent.addFlags(67108864);
        if (view.getTag() instanceof iq) {
            final iq iqVar = (iq) view.getTag();
            long msgId = iqVar.f180291a.getMsgId();
            intent.putExtra("Chat_Msg_Id", msgId);
            intent.putExtra("Chat_User", iqVar.f180291a.V0());
            if (((com.tencent.mm.ui.chatting.component.ji) ((hx4.w1) this.f192101s.f315255c.a(hx4.w1.class))).f187615e == msgId || ((com.tencent.mm.ui.chatting.component.ji) ((hx4.w1) this.f192101s.f315255c.a(hx4.w1.class))).f187616f == msgId) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemTextToBase", "speechPlaying stop!!", null);
                ((com.tencent.mm.ui.chatting.component.ji) ((hx4.w1) this.f192101s.f315255c.a(hx4.w1.class))).s0(this.f192101s, true);
            }
            if (((com.tencent.mm.ui.chatting.component.t9) ((hx4.n0) this.f192101s.f315255c.a(hx4.n0.class))).i0(iqVar.f180291a)) {
                strL0 = ((MMNeat7extView) view).a().toString();
            } else {
                strL0 = ((com.tencent.mm.ui.chatting.component.cj) ((hx4.z1) this.f192101s.f315255c.a(hx4.z1.class))).l0(iqVar.f180291a, iqVar.R == 2);
            }
            intent.putExtra("key_chat_text", strL0);
            intent.putExtra("key_chat_from", view.getContext().getClass().getName());
            intent.putExtra("is_group_chat", this.f192101s.B());
            ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(iqVar.f180291a.V0(), 1);
            oq4.l.q(this.f192101s.f315256d, intent, 1010, new oq4.g() { // from class: com.tencent.mm.ui.chatting.viewitems.pp$$b
                @Override // oq4.g
                public final void onActivityResult(int i16, int i17, Intent intent2) throws Resources.NotFoundException {
                    pp ppVar = this.f192108a;
                    ppVar.getClass();
                    if (i16 == 1010 && i17 == 101) {
                        Object objA = m45.d.a(intent2, "kPartialQuoteContent");
                        ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) ppVar.f192101s.f315255c.a(hx4.k0.class))).k0(iqVar.f180291a, objA instanceof wn4.e ? (wn4.e) objA : null);
                    }
                }
            });
            tw4.f.h(view.getContext());
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public com.tencent.mm.storage.d8 g(com.tencent.mm.storage.i8 i8Var, Context context, nx4.p pVar) {
        return new wp(i8Var);
    }
}
