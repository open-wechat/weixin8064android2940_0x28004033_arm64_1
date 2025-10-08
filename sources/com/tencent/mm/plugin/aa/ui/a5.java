package com.tencent.mm.plugin.aa.ui;

import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;

/* loaded from: classes7.dex */
public class a5 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f68378d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f68379e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68380f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(LaunchAAUI launchAAUI, ImageView imageView, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        super(false);
        this.f68380f = launchAAUI;
        this.f68378d = imageView;
        this.f68379e = i1Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "choose aaByPersonMember mdoe", null);
        ImageView imageView = this.f68378d;
        if (imageView.getVisibility() == 8) {
            imageView.setVisibility(0);
        }
        LaunchAAUI launchAAUI = this.f68380f;
        launchAAUI.f68322i = 3;
        launchAAUI.f68324m = 4;
        launchAAUI.w7();
        this.f68379e.t();
    }
}
