package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.repairer.config.chatting.asyncbind.RepairerConfigChatListAsyncBind_AppMsgMsgQuote;
import com.tencent.mm.ui.chatting.TextPreviewUI;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.thumbplayer.api.TPOptionalID;
import java.util.ArrayList;
import java.util.Collections;
import wq4.bm0;
import wq4.tl0;

/* loaded from: classes7.dex */
public class tc extends a0 implements com.tencent.neattextview.textview.view.f, tz4.a {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f192655s;

    /* renamed from: u, reason: collision with root package name */
    public zd f192657u;

    /* renamed from: t, reason: collision with root package name */
    public CharSequence f192656t = "";

    /* renamed from: v, reason: collision with root package name */
    public int f192658v = -1;

    /* renamed from: w, reason: collision with root package name */
    public int f192659w = -1;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44612vc);
        rc rcVar = new rc();
        rcVar.a(ziVar, true);
        ziVar.setTag(rcVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        int iT;
        int iT2;
        int itemId = menuItem.getItemId();
        if (itemId == 102) {
            String str = rn0.q.u(nt0.g9.l(cVar.A(), i8Var.j(), i8Var.J0())).f347423f;
            com.tencent.mm.sdk.platformtools.b0.e(str);
            yo3.a.INSTANCE.C8(1, i8Var.P0() + "", com.tencent.mm.sdk.platformtools.x8.n0(str));
            return false;
        }
        if (itemId == 111) {
            Intent intent = new Intent(cVar.g(), (Class<?>) MsgRetransmitUI.class);
            intent.putExtra("Retr_Msg_content", nt0.g9.l(cVar.B(), i8Var.j(), i8Var.J0()));
            intent.putExtra("Retr_Msg_Type", 2);
            intent.putExtra("Retr_Msg_Id", i8Var.getMsgId());
            intent.putExtra("Retr_MsgTalker", i8Var.V0());
            intent.putExtra("scene_from", 17);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(cVar, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$ChattingItemAppMsgMsgQuoteFrom", "onContextItemSelected", "(Landroid/view/MenuItem;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            cVar.W((Intent) arrayList.get(0));
            ie0.a.f(cVar, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$ChattingItemAppMsgMsgQuoteFrom", "onContextItemSelected", "(Landroid/view/MenuItem;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return false;
        }
        if (itemId == 152) {
            ((com.tencent.mm.ui.chatting.component.cj) ((hx4.z1) cVar.f315255c.a(hx4.z1.class))).j0(i8Var);
        } else if (itemId == 124 || itemId == 125 || itemId == 163 || itemId == 164) {
            ((com.tencent.mm.ui.chatting.component.cj) ((hx4.z1) cVar.f315255c.a(hx4.z1.class))).n0(menuItem, i8Var);
        } else {
            switch (itemId) {
                case 141:
                    String strC1 = i8Var.c1();
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(strC1)) {
                        com.tencent.mm.sdk.platformtools.b0.e(strC1);
                    }
                    tw4.e1.S(cVar.g(), cVar.g().getString(R.string.f46332st));
                    return true;
                case TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS /* 142 */:
                    Intent intent2 = new Intent(cVar.g(), (Class<?>) MsgRetransmitUI.class);
                    String strC12 = i8Var.c1();
                    if (cVar.B() && !((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) cVar.f315255c.a(hx4.g.class))).f187075r && (iT = nt0.g9.t(strC12)) != -1) {
                        strC12 = strC12.substring(iT + 1).trim();
                    }
                    if (i8Var.W2()) {
                        intent2.putExtra("Retr_Msg_content", strC12);
                        intent2.putExtra("Retr_Msg_Type", 6);
                    } else {
                        intent2.putExtra("Retr_Msg_content", strC12);
                        intent2.putExtra("Retr_Msg_Type", 4);
                    }
                    intent2.putExtra("scene_from", 17);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent2);
                    Collections.reverse(arrayList2);
                    ie0.a.d(cVar, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$ChattingItemAppMsgMsgQuoteFrom", "onContextItemSelected", "(Landroid/view/MenuItem;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    cVar.W((Intent) arrayList2.get(0));
                    ie0.a.f(cVar, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$ChattingItemAppMsgMsgQuoteFrom", "onContextItemSelected", "(Landroid/view/MenuItem;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    return true;
                case TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER /* 143 */:
                    DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
                    String strC13 = i8Var.c1();
                    if (cVar.B() && !((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) cVar.f315255c.a(hx4.g.class))).f187075r && (iT2 = nt0.g9.t(strC13)) != -1) {
                        strC13 = strC13.substring(iT2 + 1).trim();
                    }
                    com.tencent.mm.pluginsdk.model.x1.m(doFavoriteEvent, strC13, 1);
                    dl.d4 d4Var = doFavoriteEvent.f51437g;
                    d4Var.f212566j = cVar.f315264l;
                    d4Var.f212569m = 43;
                    tl0 tl0Var = d4Var.f212557a;
                    if (tl0Var == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgMsgQuoteFrom", " transform text fav failed", null);
                        break;
                    } else {
                        bm0 bm0Var = tl0Var.f410836d;
                        if (bm0Var != null) {
                            bm0Var.e(i8Var.V0());
                            bm0Var.j(nt0.w1.s());
                            doFavoriteEvent.e();
                            return true;
                        }
                    }
                    break;
                default:
                    return false;
            }
        }
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        iq iqVar = (iq) view.getTag();
        int iC = iqVar.c();
        int i16 = iqVar.R;
        if (i16 == 1) {
            if (!nt0.s9.w(i8Var)) {
                g4Var.c(iC, 102, 0, this.f192655s.q().getString(R.string.b3m), R.raw.icons_filled_copy);
                g4Var.c(iC, 111, 0, this.f192655s.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
            }
            oq4.l.g("favorite");
            g4Var.c(iC, 116, 0, this.f192655s.q().getString(R.string.hjg), R.raw.icons_filled_favorites);
            rn0.q qVarU = rn0.q.u(i8Var.X1());
            String str = qVarU == null ? "" : qVarU.f347423f;
            if (com.tencent.mm.app.plugin.k.a() && com.tencent.mm.plugin.record.ui.k2.b(str)) {
                if (i8Var.l2() && i8Var.e2()) {
                    g4Var.c(iC, 163, 0, view.getContext().getString(R.string.b46), R.raw.translate_off_filled);
                } else {
                    g4Var.c(iC, 124, 0, view.getContext().getString(R.string.b4a), R.raw.icons_filled_translate);
                }
            }
            if (!this.f192655s.D()) {
                g4Var.c(iC, 100, 0, this.f192655s.q().getString(R.string.b3p), R.raw.icons_filled_delete);
            }
            if (nt0.s9.z(i8Var)) {
                g4Var.clear();
                if (!this.f192655s.D()) {
                    g4Var.c(iC, 100, 0, view.getContext().getString(R.string.b3p), R.raw.icons_filled_delete);
                }
            }
        } else if (i16 == 2) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgMsgQuoteFrom", "\u7ffb\u8bd1\u6d88\u606f\u53f3\u952e\u83dc\u5355", null);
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

    @Override // tz4.a
    public boolean b() {
        boolean z16 = ny4.b.f315500a;
        return qy1.d.g().c(new RepairerConfigChatListAsyncBind_AppMsgMsgQuote()) == 1;
    }

    @Override // tz4.a
    public py4.c c(nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return new sc(cVar, i8Var);
    }

    @Override // tz4.a
    public void d(final nx4.c cVar, final com.tencent.mm.storage.i8 i8Var, String str, tz4.w0 w0Var) throws Resources.NotFoundException {
        this.f192655s = cVar;
        w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.tc$$h
            @Override // tz4.r0
            public final void a(g0 g0Var) {
                rc rcVar = (rc) g0Var;
                tc tcVar = this.f192676a;
                nx4.c cVar2 = cVar;
                tcVar.f192655s = cVar2;
                com.tencent.mm.ui.chatting.component.d6 d6Var = (com.tencent.mm.ui.chatting.component.d6) ((hx4.y) cVar2.f315255c.a(hx4.y.class));
                com.tencent.mm.storage.i8 i8Var2 = i8Var;
                d6Var.j0(i8Var2);
                com.tencent.mm.ui.chatting.component.g0.u0(cVar2, rcVar.convertView, i8Var2);
                rcVar.f192268b.setTag(R.id.bon, Long.valueOf(i8Var2.getMsgId()));
                rcVar.f192268b.setTag(R.id.rfh, i8Var2.V0());
                rcVar.f192268b.setTag(R.id.bom, Boolean.TRUE);
            }
        });
        if (js4.d.b() && js4.d.f()) {
            w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.tc$$m
                @Override // tz4.r0
                public final void a(g0 g0Var) throws Resources.NotFoundException {
                    Boolean bool = Boolean.TRUE;
                    rc.b(i8Var, (rc) g0Var, cVar, bool);
                }
            });
        }
        final rn0.q qVarU = rn0.q.u(i8Var.X1());
        int iH = is4.a.h(cVar.g(), R.dimen.f36443b3);
        if (qVarU == null || qVarU.f347435i != 57) {
            return;
        }
        com.tencent.mm.storage.i8 i8VarA = wd.a(wd.b(cVar.B(), cVar.v(), i8Var.getMsgId(), i8Var.V0(), qVarU.f347482t2, "handleQuoteMsgFillingFrom"), qVarU.f347482t2);
        final l73.l lVarC = ae.c(cVar, iH, i8Var, i8VarA, qVarU.f347482t2);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Activity activityG = cVar.g();
        ((w90.e) xVar).getClass();
        final SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(activityG, lVarC.f296432b);
        final wn4.d dVarB = ae.b(qVarU.f347482t2.f140692r, i8VarA, cVar.g());
        w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.tc$$n
            @Override // tz4.r0
            public final void a(g0 g0Var) {
                rc rcVar = (rc) g0Var;
                wn4.d dVar = dVarB;
                final SpannableString spannableString = spannableStringI;
                if (dVar != null) {
                    rcVar.f192269c.setText(m55.c.a(new SpannableStringBuilder(spannableString), lVarC.f296433c, dVar.f394024a, dVar.f394025b, new di5.p() { // from class: com.tencent.mm.ui.chatting.viewitems.tc$$g
                        @Override // di5.p
                        public final Object invoke(Object obj, Object obj2) {
                            return Boolean.valueOf(((ImageSpan[]) spannableString.getSpans(((Integer) obj).intValue(), ((Integer) obj2).intValue(), ImageSpan.class)).length > 0);
                        }
                    }));
                } else {
                    rcVar.f192269c.setText(spannableString);
                }
                rcVar.f192269c.setTag(qVarU.f347482t2);
            }
        });
        final mv0.a aVarE0 = mv0.r0.aa().e0(cVar.v());
        final int iIntValue = ((Integer) nt0.n8.b().q().l(12311, -2)).intValue();
        w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.tc$$o
            @Override // tz4.r0
            public final void a(g0 g0Var) {
                rc rcVar = (rc) g0Var;
                nx4.c cVar2 = cVar;
                boolean z16 = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar2.f315255c.a(hx4.w.class))).R;
                mv0.a aVar = aVarE0;
                if ((aVar == null || aVar.f307163b == -2) && (aVar != null || iIntValue == -2)) {
                    if (z16) {
                        rcVar.f192269c.setTextColor(cVar2.g().getResources().getColor(R.color.BW_0_Alpha_0_2));
                        rcVar.f192283q.setBackgroundResource(R.drawable.apu);
                        return;
                    } else {
                        rcVar.f192269c.setTextColor(cVar2.g().getResources().getColor(R.color.f35704ji));
                        rcVar.f192283q.setBackgroundResource(R.drawable.apt);
                        return;
                    }
                }
                if (z16) {
                    rcVar.f192269c.setTextColor(cVar2.g().getResources().getColor(R.color.f35704ji));
                    rcVar.f192283q.setBackgroundResource(R.drawable.apw);
                } else {
                    rcVar.f192269c.setTextColor(cVar2.g().getResources().getColor(R.color.a0b));
                    rcVar.f192283q.setBackgroundResource(R.drawable.apv);
                }
            }
        });
        final int iO = l73.i.o(i8VarA);
        String strC1 = null;
        if (iO != -1) {
            w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.tc$$p
                @Override // tz4.r0
                public final void a(g0 g0Var) {
                    rc rcVar = (rc) g0Var;
                    rcVar.f192270d.setVisibility(0);
                    nx4.c cVar2 = cVar;
                    Activity context = cVar2.g();
                    kotlin.jvm.internal.o.g(context, "context");
                    d05.z zVar = d05.z.f207384a;
                    if (!(context instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    ((dw4.j0) zVar.a((AppCompatActivity) context).a(dw4.j0.class)).setValue("quote_img", cVar2.g().getResources().getString(R.string.b2g));
                    Activity context2 = cVar2.g();
                    kotlin.jvm.internal.o.g(context2, "context");
                    if (!(context2 instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    ((dw4.u) zVar.a((AppCompatActivity) context2).a(dw4.u.class)).setValue("quote_img", cVar2.g().getResources().getString(R.string.b2g));
                    rcVar.f192269c.setMaxWidth((int) (com.tencent.mm.ui.lk.a(cVar2.g(), 222) / is4.a.q(com.tencent.mm.sdk.platformtools.a3.f181960a)));
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) rcVar.f192269c.getLayoutParams();
                    layoutParams.removeRule(15);
                    layoutParams.addRule(10);
                    layoutParams.topMargin = com.tencent.mm.ui.lk.e(cVar2.g(), R.dimen.f36550dv);
                    layoutParams.rightMargin = 0;
                    rcVar.f192269c.setGravity(48);
                    rcVar.f192269c.setIncludeFontPadding(false);
                    rcVar.f192269c.setLayoutParams(layoutParams);
                    rcVar.f192272f.setVisibility(0);
                    if (iO == 2) {
                        rcVar.f192271e.setVisibility(0);
                    } else {
                        rcVar.f192271e.setVisibility(8);
                    }
                    rcVar.f192270d.setVisibility(0);
                    rcVar.f192270d.setImageBitmap(null);
                }
            });
            com.tencent.mm.ui.tools.l2 l2Var = new com.tencent.mm.ui.tools.l2(null);
            boolean zQ = l73.i.q(cVar.g(), null, l2Var, i8VarA, true);
            w0Var.b(l2Var, new uc(this));
            if (!zQ) {
                w0Var.d(new tc$$b());
            }
        } else {
            w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.tc$$c
                @Override // tz4.r0
                public final void a(g0 g0Var) {
                    rc rcVar = (rc) g0Var;
                    nx4.c cVar2 = cVar;
                    rcVar.f192269c.setMaxWidth((int) (com.tencent.mm.ui.lk.a(cVar2.g(), 259) / is4.a.q(com.tencent.mm.sdk.platformtools.a3.f181960a)));
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) rcVar.f192269c.getLayoutParams();
                    layoutParams.rightMargin = com.tencent.mm.ui.lk.e(cVar2.g(), R.dimen.f36550dv);
                    layoutParams.topMargin = com.tencent.mm.ui.lk.e(cVar2.g(), R.dimen.f36458bi);
                    layoutParams.removeRule(10);
                    layoutParams.addRule(15);
                    rcVar.f192269c.setGravity(19);
                    rcVar.f192269c.setLayoutParams(layoutParams);
                    rcVar.f192272f.setVisibility(8);
                    rcVar.f192270d.setVisibility(8);
                    rcVar.f192271e.setVisibility(8);
                }
            });
        }
        w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.tc$$d
            @Override // tz4.r0
            public final void a(g0 g0Var) {
                rc rcVar = (rc) g0Var;
                tc tcVar = this.f192663a;
                tcVar.getClass();
                l73.l lVar = lVarC;
                if (lVar.f296431a) {
                    rcVar.f192269c.setVisibility(0);
                    View view = rcVar.clickArea;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$ChattingItemAppMsgMsgQuoteFrom", "lambda$filling$8", "(Lcom/tencent/mm/plugin/msgquote/model/MsgQuoteHelp$QuoteSummaryResult;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$AppMsgMsgQuoteViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$ChattingItemAppMsgMsgQuoteFrom", "lambda$filling$8", "(Lcom/tencent/mm/plugin/msgquote/model/MsgQuoteHelp$QuoteSummaryResult;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$AppMsgMsgQuoteViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view2 = rcVar.clickArea;
                    nx4.c cVar2 = cVar;
                    view2.setOnLongClickListener(new wc(tcVar, rcVar, cVar2, i8Var));
                    rcVar.clickArea.setOnClickListener(new xc(tcVar, rcVar, cVar2));
                } else {
                    if (com.tencent.mm.sdk.platformtools.x8.J0(lVar.f296432b)) {
                        rcVar.f192269c.setVisibility(8);
                    }
                    View view3 = rcVar.clickArea;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$ChattingItemAppMsgMsgQuoteFrom", "lambda$filling$8", "(Lcom/tencent/mm/plugin/msgquote/model/MsgQuoteHelp$QuoteSummaryResult;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$AppMsgMsgQuoteViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$ChattingItemAppMsgMsgQuoteFrom", "lambda$filling$8", "(Lcom/tencent/mm/plugin/msgquote/model/MsgQuoteHelp$QuoteSummaryResult;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$AppMsgMsgQuoteViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                rcVar.f192268b.setClickable(true);
            }
        });
        Bundle bundleA = com.tencent.mm.pluginsdk.ui.span.k1.a(cVar.B(), vt0.d.a(i8Var.V0()));
        final SpannableString spannableStringMa = ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ma(cVar.g(), qVarU.f347423f, is4.a.h(cVar.g(), R.dimen.f36708ia), 1, bundleA, x90.x.f421566i1);
        final boolean zM = l73.i.m(i8Var);
        w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.tc$$e
            @Override // tz4.r0
            public final void a(g0 g0Var) throws Exception {
                nx4.c cVar2 = cVar;
                com.tencent.mm.storage.i8 i8Var2 = i8Var;
                boolean z16 = zM;
                rc rcVar = (rc) g0Var;
                tc tcVar = this.f192667a;
                tcVar.getClass();
                rcVar.f192268b.c(spannableStringMa, TextView.BufferType.SPANNABLE, null);
                Context context = rcVar.f192268b.getContext();
                rcVar.f192268b.setTag(R.id.nwp, Boolean.TRUE);
                if (rcVar.f192275i == null) {
                    o55.r rVar = new o55.r(context, rcVar.f192268b);
                    rcVar.f192275i = rVar;
                    rVar.L = new yc(tcVar, cVar2, rcVar, i8Var2);
                    rVar.C = true;
                    rVar.f316751y = new zc(tcVar, context, rcVar, z16, cVar2, i8Var2);
                    rVar.f316750x = new ad(tcVar, rcVar, context, cVar2, i8Var2);
                }
            }
        });
        if (nt0.s9.z(i8Var) || nt0.s9.w(i8Var)) {
            w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.tc$$i
                @Override // tz4.r0
                public final void a(g0 g0Var) {
                    rc rcVar = (rc) g0Var;
                    tc tcVar = this.f192679a;
                    tcVar.getClass();
                    rcVar.f192268b.setTag(R.id.nwp, Boolean.FALSE);
                    rcVar.f192268b.setOnTouchListener(rcVar.f192277k);
                    rcVar.f192268b.setOnLongClickListener(tcVar.q(cVar));
                    MMNeat7extView mMNeat7extView = rcVar.f192268b;
                    if (tcVar.f192657u == null) {
                        tcVar.f192657u = new zd(tcVar.f192655s);
                    }
                    mMNeat7extView.setOnClickListener(tcVar.f192657u);
                }
            });
        } else {
            w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.tc$$f
                @Override // tz4.r0
                public final void a(g0 g0Var) {
                    rc rcVar = (rc) g0Var;
                    tc tcVar = this.f192672a;
                    tcVar.getClass();
                    int i16 = nt0.s9.i(i8Var);
                    int i17 = 0;
                    if (i16 <= 0 || i16 >= r55.u.m(rcVar.f192268b).length()) {
                        i16 = 0;
                    }
                    q0 q0VarQ = tcVar.q(cVar);
                    r55.r rVarT = tcVar.t(q0VarQ);
                    r55.t tVar = rcVar.f192276j;
                    if (tVar != null) {
                        tVar.b();
                    }
                    int[] iArr = new int[2];
                    MMNeat7extView mMNeat7extView = rcVar.f192268b;
                    if (mMNeat7extView != null) {
                        mMNeat7extView.getLocationInWindow(iArr);
                        i17 = iArr[0];
                        if (i17 == 0) {
                            Rect rect = new Rect();
                            rcVar.f192268b.getGlobalVisibleRect(rect);
                            i17 = rect.left;
                        }
                    }
                    MMNeat7extView mMNeat7extView2 = rcVar.f192268b;
                    o55.r rVar = rcVar.f192275i;
                    if (tcVar.f192657u == null) {
                        tcVar.f192657u = new zd(tcVar.f192655s);
                    }
                    r55.m mVar = new r55.m(mMNeat7extView2, rVar, rVarT, tcVar.f192657u, rcVar.f192277k);
                    mVar.f342633g = R.color.a3y;
                    mVar.f342634h = 18;
                    mVar.f342632f = R.color.f35692j6;
                    if (i17 != 0) {
                        mVar.a(i17 + com.tencent.mm.ui.lk.e(rcVar.f192268b.getContext(), R.dimen.f36506cn));
                    }
                    r55.t tVar2 = new r55.t(mVar);
                    rcVar.f192276j = tVar2;
                    pd pdVar = new pd(tVar2);
                    tVar2.f342662d = new bd(tcVar);
                    q0VarQ.f192130i = new cd(tcVar, rcVar);
                    tVar2.f342683y = i16;
                    tVar2.R = pdVar;
                }
            });
        }
        w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.tc$$j
            @Override // tz4.r0
            public final void a(g0 g0Var) {
                rc rcVar = (rc) g0Var;
                tc tcVar = this.f192681a;
                tcVar.getClass();
                iq iqVar = new iq(i8Var, cVar.B(), rcVar, null);
                rcVar.f192268b.setOnDoubleClickListener(tcVar);
                rcVar.f192268b.setTag(iqVar);
                rcVar.f192268b.setTextListener(new dd(tcVar, rcVar));
                rcVar.f192268b.setMaxLines(Integer.MAX_VALUE);
            }
        });
        kq kqVarP0 = kq.NoTransform;
        if (com.tencent.mm.app.plugin.k.a()) {
            if (i8Var.l2() && i8Var.e2()) {
                strC1 = i8Var.c1();
            }
            kqVarP0 = ((com.tencent.mm.ui.chatting.component.cj) ((hx4.z1) cVar.f315255c.a(hx4.z1.class))).p0(i8Var);
        }
        final kq kqVar = kqVarP0;
        final String str2 = strC1;
        w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.tc$$k
            @Override // tz4.r0
            public final void a(g0 g0Var) throws Exception {
                String str3;
                ViewStub viewStub;
                String str4 = str2;
                rc rcVar = (rc) g0Var;
                tc tcVar = this.f192684a;
                tcVar.getClass();
                boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str4);
                kq kqVar2 = kqVar;
                if (zK0 && kqVar2 == kq.NoTransform) {
                    ChattingItemTranslate chattingItemTranslate = rcVar.f192282p;
                    if (chattingItemTranslate != null) {
                        chattingItemTranslate.setVisibility(8);
                        return;
                    }
                    return;
                }
                if (rcVar.f192282p == null && (viewStub = rcVar.f192281o) != null) {
                    ChattingItemTranslate chattingItemTranslate2 = (ChattingItemTranslate) viewStub.inflate();
                    rcVar.f192282p = chattingItemTranslate2;
                    chattingItemTranslate2.c();
                }
                x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                Context context = rcVar.f192268b.getContext();
                int textSize = (int) rcVar.f192268b.getTextSize();
                com.tencent.mm.storage.i8 i8Var2 = i8Var;
                if (i8Var2 != null) {
                    String strA = nt0.k2.a("" + i8Var2.P0());
                    nt0.i2 i2VarC = nt0.k2.d().c(strA, true);
                    i2VarC.i("prePublishId", "msg_" + i8Var2.P0());
                    i2VarC.i("preUsername", tcVar.w(tcVar.f192655s, i8Var2));
                    i2VarC.i("preChatName", tcVar.v(tcVar.f192655s, i8Var2));
                    str3 = strA;
                } else {
                    str3 = null;
                }
                SpannableString spannableStringLb = ((w90.e) xVar2).lb(context, str4, textSize, 1, null, str3);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgMsgQuoteFrom", "spannableString\uff1a%s", spannableStringLb);
                rcVar.f192282p.e(spannableStringLb, kqVar2, i8Var2.getMsgId());
                ChattingItemTranslate chattingItemTranslate3 = rcVar.f192282p;
                boolean zK02 = com.tencent.mm.sdk.platformtools.x8.K0(i8Var2.Z0());
                nx4.c cVar2 = cVar;
                chattingItemTranslate3.setBrandWording(zK02 ? cVar2.q().getString(R.string.jxn) : i8Var2.Z0());
                if (com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
                    return;
                }
                iq iqVar = new iq(i8Var2, cVar2.B(), rcVar, null);
                iqVar.R = 2;
                rcVar.f192282p.setTag(iqVar);
                ChattingItemTranslate chattingItemTranslate4 = rcVar.f192282p;
                if (tcVar.f192657u == null) {
                    tcVar.f192657u = new zd(tcVar.f192655s);
                }
                chattingItemTranslate4.setOnClickListener(tcVar.f192657u);
                rcVar.f192282p.setOnDoubleClickListener(tcVar);
                rcVar.f192282p.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar2.f315255c.a(hx4.w.class))).f186784s1);
                rcVar.f192282p.setOnLongClickListener(tcVar.q(cVar2));
                rcVar.f192282p.setVisibility(0);
            }
        });
        w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.tc$$l
            @Override // tz4.r0
            public final void a(g0 g0Var) {
                TextView textView;
                com.tencent.mm.storage.i8 i8Var2 = i8Var;
                rc rcVar = (rc) g0Var;
                LinearLayout linearLayout = rcVar.f192278l;
                if (linearLayout == null || (textView = rcVar.f192279m) == null) {
                    return;
                }
                tz4.d dVar = tz4.u.f368510x;
                nx4.c cVar2 = cVar;
                dVar.a(cVar2, linearLayout, textView, i8Var2, cVar2.g());
                String string = spannableStringMa.toString();
                String strV = cVar2.v();
                if (string == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemTextFrom", "requestAutoTranslate talker is null or msg is null!", null);
                    return;
                }
                gn.d dVar2 = gn.d.f254624a;
                if (dVar2.c(strV) == 2 && i8Var2.J0() == 0 && !i8Var2.l2() && com.tencent.mm.plugin.record.ui.k2.b(string)) {
                    if (gn.d.f254626c.containsKey(Long.valueOf(i8Var2.getMsgId()))) {
                        return;
                    }
                    dVar2.f(i8Var2);
                }
            }
        });
    }

    @Override // com.tencent.neattextview.textview.view.f
    public boolean e(View view, MotionEvent motionEvent) {
        if (com.tencent.mm.ui.fk.f195511c.a()) {
            return true;
        }
        Intent intent = new Intent(view.getContext(), (Class<?>) TextPreviewUI.class);
        intent.putExtra("key_chat_from", this.f192655s.getClass().getName());
        intent.addFlags(67108864);
        final gt gtVar = (gt) view.getTag();
        if (gtVar != null) {
            CharSequence charSequenceA = ((MMNeat7extView) view).a();
            intent.putExtra("Chat_Msg_Id", gtVar.f180291a.getMsgId());
            intent.putExtra("Chat_User", gtVar.f180291a.V0());
            intent.putExtra("key_chat_text", charSequenceA);
            nx4.c cVar = this.f192655s;
            if (cVar != null) {
                intent.putExtra("is_group_chat", cVar.B());
                oq4.l.q(this.f192655s.f315256d, intent, 1010, new oq4.g() { // from class: com.tencent.mm.ui.chatting.viewitems.tc$$a
                    @Override // oq4.g
                    public final void onActivityResult(int i16, int i17, Intent intent2) throws Resources.NotFoundException {
                        tc tcVar = this.f192660a;
                        tcVar.getClass();
                        if (i16 == 1010 && i17 == 101) {
                            Object objA = m45.d.a(intent2, "kPartialQuoteContent");
                            ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) tcVar.f192655s.f315255c.a(hx4.k0.class))).k0(gtVar.f180291a, objA instanceof wn4.e ? (wn4.e) objA : null);
                        }
                    }
                });
            } else {
                Context context = view.getContext();
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$ChattingItemAppMsgMsgQuoteFrom", "onDoubleTap", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$ChattingItemAppMsgMsgQuoteFrom", "onDoubleTap", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
            tw4.f.h(view.getContext());
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public com.tencent.mm.storage.d8 g(com.tencent.mm.storage.i8 i8Var, Context context, nx4.p pVar) {
        return new qd(i8Var, context, pVar);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) throws Resources.NotFoundException {
        d(cVar, i8Var, str, tz4.w0.a((rc) g0Var));
    }
}
