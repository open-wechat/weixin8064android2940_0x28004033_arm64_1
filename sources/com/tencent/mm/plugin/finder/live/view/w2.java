package com.tencent.mm.plugin.finder.live.view;

import android.os.Vibrator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.seekbar.BothSidesSeekBar;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class w2 implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveCameraOptBeautyPowerfulDetailsViewV2 f110344d;

    public w2(FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2) {
        this.f110344d = finderLiveCameraOptBeautyPowerfulDetailsViewV2;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2 = this.f110344d;
        vi0.i selectedEffect = finderLiveCameraOptBeautyPowerfulDetailsViewV2.getSelectedEffect();
        int iJ = finderLiveCameraOptBeautyPowerfulDetailsViewV2.j(i16, (selectedEffect != null ? selectedEffect.f382012j : 0) < 0, seekBar != null ? seekBar.getMax() : 0);
        vi0.i selectedEffect2 = finderLiveCameraOptBeautyPowerfulDetailsViewV2.getSelectedEffect();
        if (selectedEffect2 != null) {
            di5.p onSeekChanging = finderLiveCameraOptBeautyPowerfulDetailsViewV2.getOnSeekChanging();
            if (onSeekChanging != null) {
                if (!z16) {
                    onSeekChanging = null;
                }
                if (onSeekChanging != null) {
                    onSeekChanging.invoke(selectedEffect2, Integer.valueOf(iJ));
                }
            }
            boolean zE = finderLiveCameraOptBeautyPowerfulDetailsViewV2.e(selectedEffect2, Integer.valueOf(iJ));
            if (zE) {
                if (seekBar != null && seekBar.isShown()) {
                    Object obj = finderLiveCameraOptBeautyPowerfulDetailsViewV2.B;
                    if (obj instanceof Vibrator) {
                        ((Vibrator) obj).vibrate(10L);
                    }
                }
            }
            Integer numValueOf = Integer.valueOf(finderLiveCameraOptBeautyPowerfulDetailsViewV2.getEffectItems().indexOf(selectedEffect2));
            if (!(numValueOf.intValue() != -1)) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                androidx.recyclerview.widget.h3 h3VarO0 = finderLiveCameraOptBeautyPowerfulDetailsViewV2.f109436w.o0(numValueOf.intValue());
                if (h3VarO0 != null) {
                    l3 l3Var = h3VarO0 instanceof l3 ? (l3) h3VarO0 : null;
                    View view = l3Var != null ? l3Var.f110087h : null;
                    if (view != null) {
                        int i17 = !zE ? 0 : 4;
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(Integer.valueOf(i17));
                        Collections.reverse(arrayList);
                        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$3", "onProgressChanged", "(Landroid/widget/SeekBar;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$3", "onProgressChanged", "(Landroid/widget/SeekBar;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
            }
        }
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.setAndMoveSeekValueText(i16);
        if (z16) {
            return;
        }
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.h();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulDetailsView", "#onStartTrackingTouch", null);
        FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2 = this.f110344d;
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.f109433t.a(lk.a(finderLiveCameraOptBeautyPowerfulDetailsViewV2.getContext(), 12));
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.f109433t.invalidate();
        kotlinx.coroutines.q2 q2Var = finderLiveCameraOptBeautyPowerfulDetailsViewV2.f109438y;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.A.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = finderLiveCameraOptBeautyPowerfulDetailsViewV2.A.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.setMargins(layoutParams2.leftMargin, layoutParams2.topMargin, layoutParams2.rightMargin, 0);
            finderLiveCameraOptBeautyPowerfulDetailsViewV2.A.setLayoutParams(layoutParams2);
        }
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.A.setTextSize(1, 20.0f);
        ViewGroup.LayoutParams layoutParams3 = finderLiveCameraOptBeautyPowerfulDetailsViewV2.f109439z.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams4 = layoutParams3 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams4 != null) {
            layoutParams4.width = lk.a(finderLiveCameraOptBeautyPowerfulDetailsViewV2.getContext(), 12);
            finderLiveCameraOptBeautyPowerfulDetailsViewV2.f109439z.setLayoutParams(layoutParams4);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        di5.p onSeekDone;
        FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2 = this.f110344d;
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.f109433t.a(lk.a(finderLiveCameraOptBeautyPowerfulDetailsViewV2.getContext(), 4));
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.f109433t.invalidate();
        ViewGroup.LayoutParams layoutParams = finderLiveCameraOptBeautyPowerfulDetailsViewV2.A.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.setMargins(layoutParams2.leftMargin, layoutParams2.topMargin, layoutParams2.rightMargin, -lk.a(finderLiveCameraOptBeautyPowerfulDetailsViewV2.getContext(), 20));
            finderLiveCameraOptBeautyPowerfulDetailsViewV2.A.setLayoutParams(layoutParams2);
        }
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.A.setTextSize(1, 15.0f);
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.f();
        ViewGroup.LayoutParams layoutParams3 = finderLiveCameraOptBeautyPowerfulDetailsViewV2.f109439z.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams4 = layoutParams3 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams4 != null) {
            layoutParams4.width = lk.a(finderLiveCameraOptBeautyPowerfulDetailsViewV2.getContext(), 8);
            finderLiveCameraOptBeautyPowerfulDetailsViewV2.f109439z.setLayoutParams(layoutParams4);
        }
        BothSidesSeekBar bothSidesSeekBar = finderLiveCameraOptBeautyPowerfulDetailsViewV2.f109433t;
        int iJ = 0;
        if (bothSidesSeekBar != null) {
            int progress = bothSidesSeekBar.getProgress();
            vi0.i selectedEffect = finderLiveCameraOptBeautyPowerfulDetailsViewV2.getSelectedEffect();
            iJ = finderLiveCameraOptBeautyPowerfulDetailsViewV2.j(progress, (selectedEffect != null ? selectedEffect.f382012j : 0) < 0, bothSidesSeekBar.getMax());
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulDetailsView", "#onStopTrackingTouch progress=" + iJ, null);
        vi0.i selectedEffect2 = finderLiveCameraOptBeautyPowerfulDetailsViewV2.getSelectedEffect();
        if (selectedEffect2 != null && (onSeekDone = finderLiveCameraOptBeautyPowerfulDetailsViewV2.getOnSeekDone()) != null) {
            onSeekDone.invoke(selectedEffect2, Integer.valueOf(iJ));
        }
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.h();
    }
}
