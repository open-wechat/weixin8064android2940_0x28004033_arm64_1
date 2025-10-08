package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.CropImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class pi {

    /* renamed from: a */
    public static final List f192083a;

    /* renamed from: b */
    public static final List f192084b;

    static {
        Double dValueOf = Double.valueOf(0.75d);
        Double dValueOf2 = Double.valueOf(1.3333333333333333d);
        f192083a = new ArrayList(Arrays.asList(dValueOf, Double.valueOf(1.0d), dValueOf2));
        f192084b = new ArrayList(Arrays.asList(dValueOf, dValueOf2));
    }

    public static double a(int i16, float f16, float f17) {
        if (f16 <= 0.0f || f17 <= 0.0f) {
            return 0.75d;
        }
        double d16 = f16 / f17;
        List list = f192083a;
        if (i16 == 0) {
            ArrayList arrayList = (ArrayList) list;
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dAbs = Math.abs(d16 - dDoubleValue);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                double dDoubleValue2 = ((Double) it.next()).doubleValue();
                double dAbs2 = Math.abs(d16 - dDoubleValue2);
                if (dAbs2 < dAbs) {
                    dDoubleValue = dDoubleValue2;
                    dAbs = dAbs2;
                }
            }
            return dDoubleValue;
        }
        if (i16 != 1) {
            return ((Double) ((ArrayList) list).get(0)).doubleValue();
        }
        ArrayList arrayList2 = (ArrayList) f192084b;
        double dDoubleValue3 = ((Double) arrayList2.get(0)).doubleValue();
        double dAbs3 = Math.abs(d16 - dDoubleValue3);
        Iterator it5 = arrayList2.iterator();
        double d17 = dAbs3;
        double d18 = dDoubleValue3;
        while (it5.hasNext()) {
            double dDoubleValue4 = ((Double) it5.next()).doubleValue();
            double dAbs4 = Math.abs(d16 - dDoubleValue4);
            if (dAbs4 < d17) {
                d18 = dDoubleValue4;
                d17 = dAbs4;
            }
        }
        return d18;
    }

    public static String b(String str) {
        return ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).fa(str) ? "miniProgram" : bu0.z.l(str) ? "biz" : "";
    }

    public static int c(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return 0;
        }
        if (com.tencent.mm.storage.d3.z3(str)) {
            return 2;
        }
        if (bu0.z.l(str)) {
            return 1;
        }
        return com.tencent.mm.storage.d3.L3(str) ? 3 : 0;
    }

    public static void d(Context context, String str, ImageView imageView, TextView textView) {
        if (context == null || str == null || imageView == null || textView == null) {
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
            WeakReference weakReference = new WeakReference(imageView);
            ((nt0.w6) nt0.x7.a()).a(str, "", new ni(weakReference, textView, context));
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
        if (!d3VarN.u2()) {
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

    public static void e(Context context, String str, ImageView imageView, TextView textView, boolean z16, boolean z17, boolean z18) throws Resources.NotFoundException {
        if (context == null || str == null || imageView == null || textView == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemBizUtils", "refreshSrcInfo param null", null);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemBizUtils", "refreshSrcInfo srcUsername null", null);
        }
        boolean z19 = imageView instanceof WeImageView;
        if (z19) {
            ((WeImageView) imageView).setIconColor(0);
        }
        if (z17) {
            imageView.setVisibility(0);
            imageView.setImageResource(R.raw.icons_filled_channel);
            if (z19) {
                ((WeImageView) imageView).setIconColor(context.getColor(R.color.a7));
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemBizUtils", "srcUsername null", null);
            }
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            float textSize = textView.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, "", textSize));
            textView.setVisibility(0);
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            String strC = nt0.x1.c(str);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strC)) {
                strC = str;
            }
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && (d3VarN == null || ((int) d3VarN.f61774x2) <= 0)) {
                ((nt0.w6) nt0.x7.a()).a(str, "", new oi(textView, context));
            } else if (nt0.b2.E(str)) {
                x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                float textSize2 = textView.getTextSize();
                ((w90.e) xVar2).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strC, textSize2));
            } else {
                x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
                String string = context.getResources().getString(R.string.aj6);
                float textSize3 = textView.getTextSize();
                ((w90.e) xVar3).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, string, textSize3));
            }
        } else {
            imageView.setLayerPaint(null);
            d(context, str, imageView, textView);
        }
        if (!z16) {
            imageView.setVisibility(8);
        }
        if (z18) {
            CharSequence text = textView.getText();
            Object[] objArr = new Object[2];
            objArr[0] = context.getResources().getString(R.string.ajg);
            objArr[1] = text != null ? text : "";
            textView.setText(context.getString(R.string.n3s, objArr));
        }
    }

    public static void f(ImageView imageView) {
        if (imageView != null && (imageView instanceof CropImageView)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemBizUtils", "resetBizSharePicImageViewCropWithLongPic", null);
            ((CropImageView) imageView).setCropRect(new RectF(0.0f, 0.0f, 1.0f, 1.0f));
        }
    }

    public static void g(TextView textView, rn0.q qVar, String str) {
        if (textView == null) {
            return;
        }
        if (qVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemBizUtils", "setFriendInfo, param error", null);
            textView.setText("");
            return;
        }
        rn0.f fVar = (rn0.f) qVar.x(rn0.f.class);
        if (fVar == null || fVar.f347261h != 1) {
            textView.setText("");
            return;
        }
        String string = textView.getContext().getString(R.string.gz4);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        textView.setText(string != null ? string : "");
    }

    public static boolean h(rn0.q qVar, rn0.f fVar) {
        if (fVar == null || qVar == null || com.tencent.mm.sdk.platformtools.x8.K0(qVar.f347487v)) {
            return false;
        }
        if (((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).o(qVar.f347439j)) {
            return fVar.f347255b >= 0 || fVar.f347266m == 1;
        }
        return false;
    }

    public static void i(ImageView imageView) {
        if (imageView != null && (imageView instanceof CropImageView)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemBizUtils", "updateBizSharePicImageViewCrop", null);
            ((CropImageView) imageView).setCropRect(new RectF(0.0f, 0.0f, 1.0f, 0.2f));
        }
    }
}
