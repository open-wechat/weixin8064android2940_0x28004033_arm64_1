package com.tencent.mm.ui.contact.item;

import android.content.Context;
import android.widget.LinearLayout;

/* loaded from: classes7.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f194015d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f194016e;

    public w(z zVar, s sVar, Context context) {
        this.f194015d = sVar;
        this.f194016e = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar = this.f194015d;
        int top = sVar.f194003d.getTop() - sVar.f194002c.getBottom();
        Context context = this.f194016e;
        int iB = top - is4.a.b(context, 4);
        if (iB < 0) {
            iB = 0;
        }
        if (sVar.f194003d.getTop() - sVar.f194002c.getBottom() == is4.a.b(context, 4)) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) sVar.f194003d.getLayoutParams();
        layoutParams.topMargin = -iB;
        sVar.f194003d.setLayoutParams(layoutParams);
    }
}
