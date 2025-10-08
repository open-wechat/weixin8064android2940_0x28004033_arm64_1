package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.content.res.Resources;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class ri {

    /* renamed from: a */
    public static final ri f192305a = new ri();

    public final void a(Context context, String str, ImageView imageView, TextView textView) throws Resources.NotFoundException {
        if (context == null || imageView == null || textView == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemBizUtils", "param null", null);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemBizUtils", "srcUsername null", null);
        }
        if (nt0.b2.E(str)) {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ga(imageView, str);
        } else {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ga(imageView, " ");
            imageView.setImageResource(R.drawable.bgo);
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, "", textSize));
        boolean z16 = false;
        imageView.setVisibility(0);
        textView.setVisibility(0);
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        String strC = nt0.x1.c(str);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strC)) {
            strC = str;
        }
        imageView.setTag(str);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && (d3VarN == null || ((int) d3VarN.f61774x2) <= 0)) {
            imageView.setTag(str);
            ((nt0.w6) nt0.x7.a()).a(str, "", new qi(new WeakReference(imageView), textView, context));
            return;
        }
        if (!nt0.b2.E(str)) {
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            String string = context.getResources().getString(R.string.aj6);
            float textSize2 = textView.getTextSize();
            ((w90.e) xVar2).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, string, textSize2));
            return;
        }
        if (d3VarN != null && d3VarN.u2()) {
            z16 = true;
        }
        if (!z16) {
            ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).getClass();
            if (com.tencent.mm.modelavatar.g.a(str) == null) {
                ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                com.tencent.mm.modelavatar.q0 q0VarQ0 = com.tencent.mm.modelavatar.b1.ma().q0(str);
                if (q0VarQ0 != null && !com.tencent.mm.sdk.platformtools.x8.K0(q0VarQ0.d())) {
                    bk1.j.a(imageView, d3VarN, q0VarQ0.d(), true);
                }
            }
        }
        x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
        float textSize3 = textView.getTextSize();
        ((w90.e) xVar3).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strC, textSize3));
    }
}
