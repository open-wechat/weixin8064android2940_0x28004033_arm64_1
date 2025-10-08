package com.tencent.mm.plugin.finder.live.view;

import android.widget.SeekBar;

/* loaded from: classes13.dex */
public final class m2 implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveCameraOptBeautyPowerfulDetailsView f110113d;

    public m2(FinderLiveCameraOptBeautyPowerfulDetailsView finderLiveCameraOptBeautyPowerfulDetailsView) {
        this.f110113d = finderLiveCameraOptBeautyPowerfulDetailsView;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        di5.p onSeekChanging;
        FinderLiveCameraOptBeautyPowerfulDetailsView finderLiveCameraOptBeautyPowerfulDetailsView = this.f110113d;
        xb5.c selectedEffect = finderLiveCameraOptBeautyPowerfulDetailsView.getSelectedEffect();
        int iC = finderLiveCameraOptBeautyPowerfulDetailsView.c(i16, selectedEffect != null ? selectedEffect.f422269c : false, seekBar != null ? seekBar.getMax() : 0);
        xb5.c selectedEffect2 = finderLiveCameraOptBeautyPowerfulDetailsView.getSelectedEffect();
        if (selectedEffect2 != null && (onSeekChanging = finderLiveCameraOptBeautyPowerfulDetailsView.getOnSeekChanging()) != null) {
            if (!z16) {
                onSeekChanging = null;
            }
            if (onSeekChanging != null) {
                onSeekChanging.invoke(Integer.valueOf(selectedEffect2.f422267a), Integer.valueOf(iC));
            }
        }
        finderLiveCameraOptBeautyPowerfulDetailsView.setAndMoveSeekValueText(i16);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        di5.p onSeekDone;
        int iC = 0;
        FinderLiveCameraOptBeautyPowerfulDetailsView finderLiveCameraOptBeautyPowerfulDetailsView = this.f110113d;
        if (seekBar != null) {
            int progress = seekBar.getProgress();
            xb5.c selectedEffect = finderLiveCameraOptBeautyPowerfulDetailsView.getSelectedEffect();
            iC = finderLiveCameraOptBeautyPowerfulDetailsView.c(progress, selectedEffect != null ? selectedEffect.f422269c : false, seekBar.getMax());
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulDetailsView", "#onStopTrackingTouch progress=" + iC, null);
        xb5.c selectedEffect2 = finderLiveCameraOptBeautyPowerfulDetailsView.getSelectedEffect();
        if (selectedEffect2 == null || (onSeekDone = finderLiveCameraOptBeautyPowerfulDetailsView.getOnSeekDone()) == null) {
            return;
        }
        onSeekDone.invoke(Integer.valueOf(selectedEffect2.f422267a), Integer.valueOf(iC));
    }
}
