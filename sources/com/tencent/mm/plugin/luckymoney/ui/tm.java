package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import wq4.em3;
import wq4.fm3;

/* loaded from: classes10.dex */
public class tm implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ em3 f138852d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hn f138853e;

    public tm(hn hnVar, em3 em3Var) {
        this.f138853e = hnVar;
        this.f138852d = em3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        float f16;
        em3 em3Var = this.f138852d;
        String str = em3Var.f398296d;
        hn hnVar = this.f138853e;
        ViewGroup.LayoutParams layoutParams = hnVar.f138383v.getLayoutParams();
        ViewGroup viewGroup = hnVar.f138368J;
        layoutParams.width = viewGroup.getWidth();
        layoutParams.height = viewGroup.getHeight();
        hnVar.f138383v.setLayoutParams(layoutParams);
        int[] iArr = new int[2];
        viewGroup.getLocationOnScreen(iArr);
        int height = iArr[1] + viewGroup.getHeight();
        int[] iArr2 = new int[2];
        ImageView imageView = hnVar.f138371g;
        imageView.getLocationOnScreen(iArr2);
        int height2 = iArr2[1] + imageView.getHeight();
        imageView.getHeight();
        float height3 = imageView.getHeight() / 1200.0f;
        fm3 fm3Var = em3Var.f398299g;
        if ((fm3Var == null || com.tencent.mm.sdk.platformtools.x8.K0(fm3Var.f399184x) || fm3Var.D != 2) ? false : true) {
            f16 = 40.0f;
        } else {
            fm3 fm3Var2 = em3Var.f398299g;
            f16 = (fm3Var2 == null || com.tencent.mm.sdk.platformtools.x8.K0(fm3Var2.f399184x) || fm3Var2.D != 1) ? false : true ? 42.0f : 41.0f;
        }
        int i16 = (int) (height3 * f16);
        i13.f fVar = (i13.f) bv4.n0.c(i13.f.class);
        int width = hnVar.f138370f.getWidth();
        ((com.tencent.mm.plugin.luckymoney.model.r2) fVar).getClass();
        float f17 = width * 1.6399f;
        int iRound = Math.round(f17);
        int iRound2 = Math.round(f17 * 1.2608f);
        View view = hnVar.f138384w;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams2.width = iRound;
        layoutParams2.height = iRound2;
        layoutParams2.bottomMargin = (height - height2) + i16;
        view.setLayoutParams(layoutParams2);
    }
}
