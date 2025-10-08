package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import com.tencent.mm.R;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;

/* loaded from: classes7.dex */
public abstract class ae {
    public static void a(rc rcVar) {
        r55.t tVar = rcVar.f192276j;
        if (tVar != null) {
            tVar.h();
            r55.t tVar2 = rcVar.f192276j;
            tVar2.H = true;
            tVar2.I = true;
            tVar2.f();
        }
    }

    public static wn4.d b(wn4.e eVar, com.tencent.mm.storage.i8 i8Var, Context context) throws Resources.NotFoundException {
        if (i8Var == null) {
            return null;
        }
        String strK = l73.i.k(context, i8Var.getType(), i8Var.X1(), i8Var.J0() == 1);
        if (eVar != null) {
            return wn4.f.b(strK, eVar);
        }
        return null;
    }

    public static l73.l c(nx4.c cVar, float f16, com.tencent.mm.storage.i8 i8Var, com.tencent.mm.storage.i8 i8Var2, MsgQuoteItem msgQuoteItem) {
        boolean z16 = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).R;
        mv0.a aVarE0 = mv0.r0.aa().e0(cVar.v());
        int iIntValue = ((Integer) nt0.n8.b().q().l(12311, -2)).intValue();
        if ((aVarE0 == null || aVarE0.f307163b == -2) && (aVarE0 != null || iIntValue == -2)) {
            return l73.i.g(cVar.g(), f16, i8Var, i8Var2, msgQuoteItem);
        }
        int color = z16 ? cVar.g().getResources().getColor(R.color.ji) : cVar.g().getResources().getColor(R.color.a0b);
        Activity activityG = cVar.g();
        int i16 = l73.i.f296399a;
        if (i8Var2 == null) {
            return new l73.l(false, "", 0);
        }
        m73.b bVarO0 = ((j73.e) ((o50.e) bv4.n0.c(o50.e.class))).ga().O0(i8Var2.V0(), i8Var2.P0());
        if (i8Var2.getMsgId() == 0 && msgQuoteItem.f140681d == 0) {
            return new l73.l(false, activityG.getString(R.string.gzj), 0);
        }
        if ((bVarO0 != null && bVarO0.field_status == 1) || i8Var2.V2()) {
            return new l73.l(false, activityG.getString(R.string.h03), 0);
        }
        StringBuilder sb6 = new StringBuilder();
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String str = msgQuoteItem.f140685h;
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        String strD = l73.i.d(i8Var2, str);
        ((w90.e) xVar).getClass();
        sb6.append((CharSequence) com.tencent.mm.pluginsdk.ui.span.a0.j(activityG, strD, f16));
        sb6.append("\uff1a");
        int length = sb6.length();
        String strJ = l73.i.j(activityG, i8Var2.getType(), i8Var2.getType() == 34 ? i8Var2.j() : i8Var2.X1(), i8Var2.J0() == 1);
        if (bVarO0 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.msgquote.MsgQuoteHelp", "getShowSummaryWithColor() msgQute is null", null);
            if (com.tencent.mm.sdk.platformtools.x8.K0(sb6.toString())) {
                return new l73.l(false, "", 0);
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strJ)) {
            Drawable drawableI = l73.i.i(activityG, i8Var2);
            com.tencent.mm.ui.gk.f(drawableI, color);
            if (drawableI != null) {
                return new l73.l(true, ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).da(activityG, sb6, drawableI, true), length);
            }
        } else {
            Drawable drawableI2 = l73.i.i(activityG, i8Var2);
            com.tencent.mm.ui.gk.f(drawableI2, color);
            if (drawableI2 != null) {
                x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
                SpannableString spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(activityG, strJ, f16);
                ((w90.e) xVar2).getClass();
                return new l73.l(true, com.tencent.mm.pluginsdk.ui.span.a0.b(activityG, sb6, spannableStringJ, drawableI2, true, true), length);
            }
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
            sb6.append((CharSequence) com.tencent.mm.pluginsdk.ui.span.a0.j(activityG, strJ, f16));
        }
        return new l73.l(true, sb6, length);
    }
}
