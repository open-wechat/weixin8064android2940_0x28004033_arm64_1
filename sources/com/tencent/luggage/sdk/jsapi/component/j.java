package com.tencent.luggage.sdk.jsapi.component;

import android.graphics.drawable.BitmapDrawable;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.za;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b f28877d;

    public j(b bVar) {
        this.f28877d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        b bVar = this.f28877d;
        za zaVar = bVar.L;
        if (zaVar == null || zaVar.getWebScrollY() == 0) {
            return;
        }
        h7 h7Var = (h7) bVar;
        FrameLayout frameLayout = (FrameLayout) h7Var.I.findViewById(R.id.ys);
        if (frameLayout == null) {
            frameLayout = new FrameLayout(h7Var.getF139119d());
            frameLayout.setId(R.id.ys);
            h7Var.I.addView(frameLayout, -1, -1);
        }
        frameLayout.setBackground(null);
        frameLayout.setVisibility(0);
        frameLayout.bringToFront();
        try {
            frameLayout.setBackground(new BitmapDrawable(h7Var.getF139119d().getResources(), h7Var.Z0()));
        } catch (OutOfMemoryError unused) {
            m2.e("MicroMsg.AppBrandPageViewLU", "showScreenshotCover oom, appId = %s, path = %s", h7Var.getAppId(), h7Var.e1());
            h7Var.W1();
        }
        bVar.L.setVerticalScrollBarEnabled(false);
        bVar.g0(new i(this));
    }
}
