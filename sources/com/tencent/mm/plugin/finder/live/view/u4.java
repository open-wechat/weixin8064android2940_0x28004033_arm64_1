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

/* loaded from: classes13.dex */
public final class u4 implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveCameraOptMakeupSubDetailsView f110308d;

    public u4(FinderLiveCameraOptMakeupSubDetailsView finderLiveCameraOptMakeupSubDetailsView) {
        this.f110308d = finderLiveCameraOptMakeupSubDetailsView;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        int max = seekBar != null ? seekBar.getMax() : 0;
        int i17 = FinderLiveCameraOptMakeupSubDetailsView.f109454z;
        FinderLiveCameraOptMakeupSubDetailsView finderLiveCameraOptMakeupSubDetailsView = this.f110308d;
        int iE = finderLiveCameraOptMakeupSubDetailsView.e(i16, max);
        c5 selectedEffect = finderLiveCameraOptMakeupSubDetailsView.getSelectedEffect();
        if (selectedEffect != null) {
            di5.p onSeekChanging = finderLiveCameraOptMakeupSubDetailsView.getOnSeekChanging();
            if (onSeekChanging != null) {
                if (!z16) {
                    onSeekChanging = null;
                }
                if (onSeekChanging != null) {
                    onSeekChanging.invoke(Integer.valueOf(selectedEffect.f109823a), Integer.valueOf(iE));
                }
            }
            boolean zB = finderLiveCameraOptMakeupSubDetailsView.b(selectedEffect, Integer.valueOf(iE));
            if (zB) {
                if (seekBar != null && seekBar.isShown()) {
                    Object systemService = finderLiveCameraOptMakeupSubDetailsView.getContext().getSystemService("vibrator");
                    if (systemService instanceof Vibrator) {
                        ((Vibrator) systemService).vibrate(10L);
                    }
                }
            }
            Integer numValueOf = Integer.valueOf(finderLiveCameraOptMakeupSubDetailsView.getSubMakeupItems().indexOf(selectedEffect));
            if (!(numValueOf.intValue() != -1)) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                androidx.recyclerview.widget.h3 h3VarO0 = finderLiveCameraOptMakeupSubDetailsView.f109468t.o0(numValueOf.intValue());
                if (h3VarO0 != null) {
                    f5 f5Var = h3VarO0 instanceof f5 ? (f5) h3VarO0 : null;
                    View view = f5Var != null ? f5Var.f109931h : null;
                    if (view != null) {
                        int i18 = !zB ? 0 : 4;
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(Integer.valueOf(i18));
                        Collections.reverse(arrayList);
                        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupSubDetailsView$2", "onProgressChanged", "(Landroid/widget/SeekBar;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupSubDetailsView$2", "onProgressChanged", "(Landroid/widget/SeekBar;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
            }
        }
        finderLiveCameraOptMakeupSubDetailsView.setAndMoveSeekValueText(i16);
        if (z16) {
            return;
        }
        finderLiveCameraOptMakeupSubDetailsView.d();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptMakeupDetailsView", "#onStartTrackingTouch", null);
        FinderLiveCameraOptMakeupSubDetailsView finderLiveCameraOptMakeupSubDetailsView = this.f110308d;
        finderLiveCameraOptMakeupSubDetailsView.f109467s.a(lk.a(finderLiveCameraOptMakeupSubDetailsView.getContext(), 12));
        finderLiveCameraOptMakeupSubDetailsView.f109467s.invalidate();
        kotlinx.coroutines.q2 q2Var = finderLiveCameraOptMakeupSubDetailsView.f109470v;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        finderLiveCameraOptMakeupSubDetailsView.f109472x.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = finderLiveCameraOptMakeupSubDetailsView.f109472x.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.setMargins(layoutParams2.leftMargin, layoutParams2.topMargin, layoutParams2.rightMargin, 0);
            finderLiveCameraOptMakeupSubDetailsView.f109472x.setLayoutParams(layoutParams2);
        }
        finderLiveCameraOptMakeupSubDetailsView.f109472x.setTextSize(1, 20.0f);
        ViewGroup.LayoutParams layoutParams3 = finderLiveCameraOptMakeupSubDetailsView.f109471w.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams4 = layoutParams3 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams4 != null) {
            layoutParams4.width = lk.a(finderLiveCameraOptMakeupSubDetailsView.getContext(), 12);
            finderLiveCameraOptMakeupSubDetailsView.f109471w.setLayoutParams(layoutParams4);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        di5.p onSeekDone;
        FinderLiveCameraOptMakeupSubDetailsView finderLiveCameraOptMakeupSubDetailsView = this.f110308d;
        finderLiveCameraOptMakeupSubDetailsView.f109467s.a(lk.a(finderLiveCameraOptMakeupSubDetailsView.getContext(), 4));
        finderLiveCameraOptMakeupSubDetailsView.f109467s.invalidate();
        ViewGroup.LayoutParams layoutParams = finderLiveCameraOptMakeupSubDetailsView.f109472x.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.setMargins(layoutParams2.leftMargin, layoutParams2.topMargin, layoutParams2.rightMargin, -lk.a(finderLiveCameraOptMakeupSubDetailsView.getContext(), 20));
            finderLiveCameraOptMakeupSubDetailsView.f109472x.setLayoutParams(layoutParams2);
        }
        finderLiveCameraOptMakeupSubDetailsView.f109472x.setTextSize(1, 15.0f);
        finderLiveCameraOptMakeupSubDetailsView.c();
        ViewGroup.LayoutParams layoutParams3 = finderLiveCameraOptMakeupSubDetailsView.f109471w.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams4 = layoutParams3 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams4 != null) {
            layoutParams4.width = lk.a(finderLiveCameraOptMakeupSubDetailsView.getContext(), 8);
            finderLiveCameraOptMakeupSubDetailsView.f109471w.setLayoutParams(layoutParams4);
        }
        BothSidesSeekBar bothSidesSeekBar = finderLiveCameraOptMakeupSubDetailsView.f109467s;
        int iE = finderLiveCameraOptMakeupSubDetailsView.e(bothSidesSeekBar.getProgress(), bothSidesSeekBar.getMax());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptMakeupDetailsView", "#onStopTrackingTouch progress=" + iE, null);
        c5 selectedEffect = finderLiveCameraOptMakeupSubDetailsView.getSelectedEffect();
        if (selectedEffect != null && (onSeekDone = finderLiveCameraOptMakeupSubDetailsView.getOnSeekDone()) != null) {
            onSeekDone.invoke(Integer.valueOf(selectedEffect.f109823a), Integer.valueOf(iE));
        }
        finderLiveCameraOptMakeupSubDetailsView.d();
    }
}
