package com.tencent.mm.ui;

import android.text.Layout;
import android.view.ViewGroup;
import android.widget.LinearLayout;

/* loaded from: classes7.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f195728d;

    public i(j jVar) {
        this.f195728d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = this.f195728d;
        ViewGroup.LayoutParams layoutParams = jVar.f195786d.getLayoutParams();
        if (-2 != layoutParams.width) {
            layoutParams.width = -2;
            jVar.f195786d.setLayoutParams(layoutParams);
        }
        ViewGroup.LayoutParams layoutParams2 = jVar.f195791i.getLayoutParams();
        if (-2 != layoutParams2.width) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ActionBarCustomArea", "fixWhenTitleTooLong, already fix subTitle", null);
            return;
        }
        Layout layout = jVar.f195791i.getLayout();
        if (layout == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ActionBarCustomArea", "fixWhenTitleTooLong, layout is null", null);
            return;
        }
        if (layout.getEllipsisCount(0) <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ActionBarCustomArea", "fixWhenTitleTooLong, subTitle is not too long", null);
            return;
        }
        int width = jVar.f195791i.getWidth();
        int width2 = jVar.f195793k.getWidth();
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) jVar.f195793k.getLayoutParams();
        int marginStart = layoutParams3.getMarginStart();
        int marginEnd = layoutParams3.getMarginEnd();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ActionBarCustomArea", "fixWhenTitleTooLong, subTitleWidth: %d, subTitleGotoBtnWidth: %d, subTitleGotoBtnMarginStart: %d, subTitleGotoBtnMarginEnd: %d", Integer.valueOf(width), Integer.valueOf(width2), Integer.valueOf(marginStart), Integer.valueOf(marginEnd));
        layoutParams2.width = ((width - width2) - marginStart) - marginEnd;
        jVar.f195791i.setLayoutParams(layoutParams2);
    }
}
