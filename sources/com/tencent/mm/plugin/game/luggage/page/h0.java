package com.tencent.mm.plugin.game.luggage.page;

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f131482d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f131483e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f131484f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f131485g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f131486h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ x0 f131487i;

    public h0(x0 x0Var, String str, int i16, int i17, int i18, int i19) {
        this.f131487i = x0Var;
        this.f131482d = str;
        this.f131483e = i16;
        this.f131484f = i17;
        this.f131485g = i18;
        this.f131486h = i19;
    }

    @Override // java.lang.Runnable
    public void run() {
        x0 x0Var = this.f131487i;
        b bVar = (b) ((HashMap) x0Var.K1).get(this.f131482d);
        if (bVar == null) {
            return;
        }
        View view = bVar.f443450h;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = this.f131483e;
        layoutParams.height = this.f131484f;
        view.setLayoutParams(layoutParams);
        view.setX(this.f131485g + x0Var.A.getX());
        view.setY(this.f131486h + x0Var.A.getY());
    }
}
