package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import com.tencent.mm.plugin.finder.live.cheer.CheerCountDownView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.hh1;

/* loaded from: classes3.dex */
public final class hd0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ld0 f106863d;

    public hd0(ld0 ld0Var) {
        this.f106863d = ld0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        boolean z16;
        int color;
        int color2;
        zd2.j0 j0Var = (zd2.j0) obj;
        byte b16 = j0Var != null && j0Var.f443849b;
        ld0 ld0Var = this.f106863d;
        if (b16 == true) {
            ((zd2.v0) ld0Var.P0(zd2.v0.class)).f444223t3.f443951e = 2;
            LinkedList list = j0Var.f443848a.getList(0);
            hh1 hh1Var = j0Var.f443848a;
            ld0Var.K1(new zd2.i0(list, hh1Var.getString(1), hh1Var.getBoolean(2) ? 1 : 0));
        } else {
            ((zd2.v0) ld0Var.P0(zd2.v0.class)).f444223t3.f443951e = 0;
            ld0Var.K1(((zd2.l0) ld0Var.P0(zd2.l0.class)).f443902q);
        }
        com.tencent.mm.plugin.finder.live.widget.v30 v30Var = ld0Var.f107313z;
        v30Var.getClass();
        String str = v30Var.f113376r;
        oh5.f0 f0Var = null;
        com.tencent.mm.sdk.platformtools.m2.j(str, "showCheerAnimation data: " + j0Var, null);
        if (j0Var != null) {
            if (j0Var.f443849b) {
                hh1 hh1Var2 = j0Var.f443848a;
                LinkedList<String> list2 = hh1Var2.getList(5);
                kotlin.jvm.internal.o.f(list2, "getColor(...)");
                ArrayList arrayList = new ArrayList(ph5.d0.q(list2, 10));
                for (String str2 : list2) {
                    try {
                        color2 = Color.parseColor(str2);
                    } catch (Throwable unused) {
                        com.tencent.mm.sdk.platformtools.m2.e(str, "changeCheerLikeBg exception: " + str2, null);
                        color2 = 0;
                    }
                    arrayList.add(Integer.valueOf(color2));
                }
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BR_TL, ph5.n0.P0(arrayList));
                gradientDrawable.setGradientType(0);
                gradientDrawable.setShape(1);
                ImageView imageView = v30Var.A;
                imageView.setImageDrawable(gradientDrawable);
                CheerCountDownView cheerCountDownView = v30Var.f113384z;
                byte b17 = cheerCountDownView.getVisibility() == 8;
                kotlinx.coroutines.q2 q2Var = cheerCountDownView.f105684h;
                if (q2Var != null) {
                    kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                }
                cheerCountDownView.f105686m = 360.0f;
                LinkedList<String> list3 = hh1Var2.getList(5);
                kotlin.jvm.internal.o.d(list3);
                Collections.reverse(list3);
                cheerCountDownView.f105687n = 3.0f;
                cheerCountDownView.a();
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(list3, 10));
                for (String str3 : list3) {
                    try {
                        color = Color.parseColor(str3);
                    } catch (Throwable unused2) {
                        com.tencent.mm.sdk.platformtools.m2.e("CheerCountDownView", "setCheerCountDown exception: " + str3, null);
                        color = 0;
                    }
                    arrayList2.add(Integer.valueOf(color));
                }
                cheerCountDownView.f105682f = ph5.n0.P0(arrayList2);
                cheerCountDownView.requestLayout();
                long j16 = hh1Var2.getLong(7) * 1000;
                com.tencent.mm.plugin.finder.live.widget.l30 l30Var = new com.tencent.mm.plugin.finder.live.widget.l30(v30Var);
                com.tencent.mm.sdk.platformtools.m2.e("CheerCountDownView", "startCountDown duration: " + j16 + " lineWidth: " + cheerCountDownView.f105687n, null);
                if (j16 > 0) {
                    cheerCountDownView.f105686m = 360.0f;
                    cheerCountDownView.f105684h = kotlinx.coroutines.l.d(cheerCountDownView.f105683g, null, null, new n62.a(j16, cheerCountDownView, l30Var, null), 3, null);
                }
                if (((zd2.w) v30Var.f113375q.P0(zd2.w.class)).B3()) {
                    imageView.setAlpha(0.0f);
                    cheerCountDownView.setAlpha(0.0f);
                } else if (b17 == true) {
                    imageView.setAlpha(0.0f);
                    cheerCountDownView.setAlpha(0.0f);
                    imageView.animate().alpha(1.0f).setDuration(1000L).setListener(null).start();
                    cheerCountDownView.animate().alpha(1.0f).setDuration(1000L).setListener(null).start();
                } else {
                    cheerCountDownView.setAlpha(1.0f);
                    imageView.setAlpha(1.0f);
                }
                cheerCountDownView.setVisibility(0);
                imageView.setVisibility(0);
                z16 = true;
            } else {
                z16 = true;
                v30Var.v1(true);
            }
            f0Var = oh5.f0.f319900a;
        } else {
            z16 = true;
        }
        if (f0Var == null) {
            v30Var.v1(z16);
        }
    }
}
