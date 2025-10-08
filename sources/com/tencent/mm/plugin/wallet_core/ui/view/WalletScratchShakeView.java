package com.tencent.mm.plugin.wallet_core.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import wp4.d;
import xf4.l1;
import xf4.r1;

/* loaded from: classes10.dex */
public class WalletScratchShakeView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public r1 f170693d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f170694e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f170695f;

    /* renamed from: g, reason: collision with root package name */
    public l1 f170696g;

    public WalletScratchShakeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void a() {
        r1 r1Var = this.f170693d;
        if (r1Var != null) {
            r1Var.getClass();
            m2.j("MicroMsg.WalletScratchShakeView", "onDestroy", null);
            d dVar = r1Var.f423148u;
            if (dVar != null) {
                dVar.c();
            }
        }
    }

    public void setScratchShakeCallback(l1 l1Var) {
        this.f170696g = l1Var;
    }

    public WalletScratchShakeView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
