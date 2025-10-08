package com.tencent.mm.ui.chatting;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextPaint;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletQueryHbStatusEvent;
import dl.w10;

/* loaded from: classes7.dex */
public final class z1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f193331d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f193332e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ rn0.q f193333f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ nx4.c f193334g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.chatting.viewitems.f4 f193335h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ WalletQueryHbStatusEvent f193336i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f193337m;

    public z1(kotlinx.coroutines.x0 x0Var, String str, rn0.q qVar, nx4.c cVar, com.tencent.mm.ui.chatting.viewitems.f4 f4Var, WalletQueryHbStatusEvent walletQueryHbStatusEvent, boolean z16) {
        this.f193331d = x0Var;
        this.f193332e = str;
        this.f193333f = qVar;
        this.f193334g = cVar;
        this.f193335h = f4Var;
        this.f193336i = walletQueryHbStatusEvent;
        this.f193337m = z16;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        String str;
        String string;
        w10 w10Var;
        kotlinx.coroutines.x0 x0Var = this.f193331d;
        if (x0Var == null || !kotlinx.coroutines.y0.h(x0Var)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.C2CAppMsgUtilNew", "[doSetExclusiveHongBaoStyle] downloadScope == null || !downloadScope.isActive", null);
            return;
        }
        nx4.c cVar = this.f193334g;
        String strV = cVar.v();
        com.tencent.mm.ui.chatting.viewitems.f4 f4Var = this.f193335h;
        TextView textView = f4Var.f190982c;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        rn0.q qVar = this.f193333f;
        rn0.c cVar2 = qVar != null ? (rn0.c) qVar.x(rn0.c.class) : null;
        String string2 = this.f193332e;
        if (cVar2 == null) {
            str = string2;
        } else {
            p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
            String str2 = cVar2.f347228n;
            ((o53.a) u0Var).getClass();
            String string3 = context.getString(R.string.gjf, nt0.x1.d(str2, strV));
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            if (textView == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CAppMsgUtilNew", "[getExclusiveHongBaoTitle] titleTv == null", null);
                str = string3 + context.getString(R.string.gjg);
            } else {
                int width = textView.getWidth();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CAppMsgUtilNew", "[getExclusiveHongBaoTitle] viewWidth: %s", Integer.valueOf(width));
                if (width <= 0) {
                    width = is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36485c4);
                }
                String string4 = context.getString(R.string.gjg);
                kotlin.jvm.internal.o.f(string4, "getString(...)");
                TextPaint paint = textView.getPaint();
                kotlin.jvm.internal.o.f(paint, "getPaint(...)");
                StringBuilder sb6 = new StringBuilder();
                sb6.append((Object) string3);
                sb6.append((Object) string4);
                String string5 = sb6.toString();
                float fMeasureText = paint.measureText(string5) + is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36459bj);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CAppMsgUtilNew", "[adaptiveConcatString] originalText\uff1a%s, viewWidth\uff1a%s, originalTextWidth: %s", string5, Integer.valueOf(width), Float.valueOf(fMeasureText));
                if (width > 0) {
                    float f16 = width;
                    if (fMeasureText >= f16) {
                        String str3 = "..." + ((Object) string4);
                        float fMeasureText2 = paint.measureText(str3);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CAppMsgUtilNew", "[adaptiveConcatString] suffixTextWidth: %s", Float.valueOf(fMeasureText2));
                        if (fMeasureText2 > f16) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.C2CAppMsgUtilNew", "[adaptiveConcatString] suffixTextWidth > viewWidth", null);
                        } else {
                            string5 = ((Object) string3) + str3;
                            float fMeasureText3 = paint.measureText(string5);
                            for (int i16 = 1; fMeasureText3 > f16 && i16 < 100 && i16 < string3.length(); i16++) {
                                string5 = ((Object) string3.subSequence(0, string3.length() - i16)) + str3;
                                fMeasureText3 = paint.measureText(string5);
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CAppMsgUtilNew", "[adaptiveConcatString] finalText: %s", string5);
                        }
                    }
                }
                str = string5;
            }
        }
        WalletQueryHbStatusEvent walletQueryHbStatusEvent = this.f193336i;
        int i17 = (walletQueryHbStatusEvent == null || (w10Var = walletQueryHbStatusEvent.f52311h) == null) ? 0 : w10Var.f214438b;
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        if (i17 == 5) {
            string = context2.getString(R.string.gji);
        } else if (i17 != 4) {
            string = string2;
        } else {
            rn0.c cVar3 = qVar != null ? (rn0.c) qVar.x(rn0.c.class) : null;
            if (this.f193337m || cVar3 == null || com.tencent.mm.sdk.platformtools.x8.K0(cVar3.f347228n) || !kotlin.jvm.internal.o.b(cVar3.f347228n, nt0.w1.s())) {
                string2 = context2.getString(R.string.nyi);
                string = string2;
            } else {
                string = context2.getString(R.string.gjj);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CAppMsgUtilNew", "[doSetExclusiveHongBaoStyle] post, title:" + str + ", desc: " + string, null);
        TextView textView2 = f4Var.f190982c;
        if (textView2 != null) {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Activity activityG = cVar.g();
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str == null) {
                str = "";
            }
            float textSize = f4Var.f190982c.getTextSize();
            ((w90.e) xVar).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(activityG, str, textSize));
        }
        TextView textView3 = f4Var.f190983d;
        if (textView3 != null) {
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            Activity activityG2 = cVar.g();
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (string == null) {
                string = "";
            }
            float textSize2 = f4Var.f190983d.getTextSize();
            ((w90.e) xVar2).getClass();
            textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(activityG2, string, textSize2));
        }
        TextView textView4 = f4Var.f190983d;
        if (textView4 == null) {
            return;
        }
        textView4.setVisibility(0);
    }
}
