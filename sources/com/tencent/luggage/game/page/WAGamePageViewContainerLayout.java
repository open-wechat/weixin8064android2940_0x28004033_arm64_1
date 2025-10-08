package com.tencent.luggage.game.page;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import jd.j;
import jd.k;
import mt4.a;

/* loaded from: classes8.dex */
public class WAGamePageViewContainerLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public k f28789d;

    /* renamed from: e, reason: collision with root package name */
    public Activity f28790e;

    /* renamed from: f, reason: collision with root package name */
    public j f28791f;

    public WAGamePageViewContainerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0079  */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r22, int r23, int r24, int r25, int r26) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.luggage.game.page.WAGamePageViewContainerLayout.onLayout(boolean, int, int, int, int):void");
    }

    public void setOnConfigurationChangedListener(j jVar) {
        this.f28791f = jVar;
    }

    public WAGamePageViewContainerLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f28789d = null;
        this.f28791f = null;
        this.f28790e = a.a(getContext());
    }
}
