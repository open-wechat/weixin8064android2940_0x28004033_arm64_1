package com.tencent.mm.plugin.finder.live.widget;

import android.os.Vibrator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class u8 implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: d */
    public final /* synthetic */ p9 f113293d;

    public u8(p9 p9Var) {
        this.f113293d = p9Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        String str;
        p9 p9Var = this.f113293d;
        String str2 = p9Var.f112793c;
        StringBuilder sb6 = new StringBuilder("curSelectedFilter:");
        vi0.i0 i0Var = p9Var.f112801k;
        sb6.append(i0Var != null ? i0Var.f382021a : null);
        sb6.append(", onProgressChanged:");
        sb6.append(i16);
        sb6.append(", fromUser:");
        sb6.append(z16);
        sb6.append(", maxTranslationX:");
        sb6.append(p9Var.f112804n);
        com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
        vi0.i0 i0Var2 = p9Var.f112801k;
        if (i0Var2 == null || seekBar == null) {
            return;
        }
        p9.c(p9Var, i16);
        HashMap map = qb2.nc.f334712x;
        vi0.i0 i0Var3 = p9Var.f112801k;
        vi0.i0 i0Var4 = (vi0.i0) map.get(i0Var3 != null ? i0Var3.f382021a : null);
        if (i0Var4 != null) {
            i0Var4.f382024d = i16;
        }
        ri0.b bVar = qb2.nc.f334711w;
        if (bVar != null) {
            bVar.f346118c = i16;
        }
        p9.a(p9Var).f356117b.m(qb2.nc.f334711w);
        vi0.t0 t0Var = vi0.t0.f382084a;
        vi0.i0 i0Var5 = p9Var.f112801k;
        if (i0Var5 == null || (str = i0Var5.f382021a) == null) {
            str = "";
        }
        vi0.i0 i0VarB = t0Var.b(str);
        int i17 = i0VarB != null ? i0VarB.f382028h : 40;
        ri0.b bVar2 = qb2.nc.f334711w;
        boolean z17 = i17 == (bVar2 != null ? bVar2.f346118c : 0);
        if (z16 && p9Var.f112796f.getVisibility() == 0 && z17) {
            Object obj = p9Var.f112799i;
            if (obj instanceof Vibrator) {
                ((Vibrator) obj).vibrate(10L);
            }
        }
        Integer numValueOf = Integer.valueOf(p9Var.f112800j.indexOf(i0Var2));
        if (!(numValueOf.intValue() != -1)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            androidx.recyclerview.widget.h3 h3VarO0 = p9Var.f112797g.o0(numValueOf.intValue());
            if (h3VarO0 != null) {
                e9 e9Var = h3VarO0 instanceof e9 ? (e9) h3VarO0 : null;
                View view = e9Var != null ? e9Var.f111664g : null;
                if (view == null) {
                    return;
                }
                int i18 = !z17 ? 0 : 8;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i18));
                Collections.reverse(arrayList);
                View view2 = view;
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$3", "onProgressChanged", "(Landroid/widget/SeekBar;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$3", "onProgressChanged", "(Landroid/widget/SeekBar;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        p9 p9Var = this.f113293d;
        com.tencent.mm.sdk.platformtools.m2.j(p9Var.f112793c, "#onStartTrackingTouch", null);
        p9Var.f112795e.a(com.tencent.mm.ui.lk.a(p9Var.f112791a.getContext(), 12));
        p9Var.f112795e.setThumb(p9Var.f112791a.getContext().getDrawable(R.drawable.a0e));
        p9Var.f112795e.invalidate();
        ViewGroup.LayoutParams layoutParams = p9Var.f112794d.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.setMargins(layoutParams2.leftMargin, layoutParams2.topMargin, layoutParams2.rightMargin, com.tencent.mm.ui.lk.a(p9Var.f112791a.getContext(), 16));
            p9Var.f112794d.setLayoutParams(layoutParams2);
        }
        kotlinx.coroutines.q2 q2Var = p9Var.f112807q;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        p9Var.f112794d.setVisibility(0);
        ViewGroup.LayoutParams layoutParams3 = p9Var.f112796f.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams4 = layoutParams3 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams4 != null) {
            layoutParams4.width = com.tencent.mm.ui.lk.a(p9Var.f112791a.getContext(), 12);
            p9Var.f112796f.setLayoutParams(layoutParams4);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        p9 p9Var = this.f113293d;
        p9Var.f112795e.a(com.tencent.mm.ui.lk.a(p9Var.f112791a.getContext(), 4));
        p9Var.f112795e.setThumb(p9Var.f112791a.getContext().getDrawable(R.drawable.a0d));
        p9Var.f112795e.invalidate();
        ViewGroup.LayoutParams layoutParams = p9Var.f112794d.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.setMargins(layoutParams2.leftMargin, layoutParams2.topMargin, layoutParams2.rightMargin, 0);
            p9Var.f112794d.setLayoutParams(layoutParams2);
        }
        p9.b(p9Var);
        ViewGroup.LayoutParams layoutParams3 = p9Var.f112796f.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams4 = layoutParams3 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams4 != null) {
            layoutParams4.width = com.tencent.mm.ui.lk.a(p9Var.f112791a.getContext(), 8);
            p9Var.f112796f.setLayoutParams(layoutParams4);
        }
    }
}
