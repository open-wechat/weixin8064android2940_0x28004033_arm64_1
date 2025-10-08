package com.tencent.mm.ui;

import android.text.Layout;
import android.view.ViewGroup;
import android.widget.LinearLayout;

/* loaded from: classes7.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f195613d;

    public h(j jVar) {
        this.f195613d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = this.f195613d;
        ViewGroup.LayoutParams layoutParams = jVar.f195791i.getLayoutParams();
        if (-2 != layoutParams.width) {
            layoutParams.width = -2;
            jVar.f195791i.setLayoutParams(layoutParams);
        }
        ViewGroup.LayoutParams layoutParams2 = jVar.f195786d.getLayoutParams();
        if (-2 != layoutParams2.width) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ActionBarCustomArea", "fixWhenTitleTooLong, already fix title", null);
            return;
        }
        Layout layout = jVar.f195786d.getLayout();
        if (layout == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ActionBarCustomArea", "fixWhenTitleTooLong, layout is null", null);
            return;
        }
        if (layout.getEllipsisCount(0) <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ActionBarCustomArea", "fixWhenTitleTooLong, title is not too long", null);
            return;
        }
        int width = jVar.f195786d.getWidth();
        int width2 = jVar.f195790h.getWidth();
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) jVar.f195790h.getLayoutParams();
        int marginStart = layoutParams3.getMarginStart();
        int marginEnd = layoutParams3.getMarginEnd();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ActionBarCustomArea", "fixWhenTitleTooLong, titleWidth: %d, titleGotoBtnWidth: %d, titleGotoBtnMarginStart: %d, titleGotoBtnMarginEnd: %d", Integer.valueOf(width), Integer.valueOf(width2), Integer.valueOf(marginStart), Integer.valueOf(marginEnd));
        layoutParams2.width = ((width - width2) - marginStart) - marginEnd;
        jVar.f195786d.setLayoutParams(layoutParams2);
    }
}
