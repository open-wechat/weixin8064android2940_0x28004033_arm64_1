package com.tencent.liteapp.ui;

import android.app.Activity;
import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes12.dex */
public final class c implements View.OnApplyWindowInsetsListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f27654d;

    public c(Activity activity) {
        this.f27654d = activity;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View v16, WindowInsets insets) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(insets, "insets");
        boolean zIsVisible = insets.isVisible(WindowInsets.Type.ime());
        Insets insets2 = insets.getInsets(WindowInsets.Type.ime());
        kotlin.jvm.internal.o.f(insets2, "getInsets(...)");
        String str = Build.MANUFACTURER;
        if (str == null) {
            str = "";
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        if (wk5.n0.y(lowerCase, "vivo", false)) {
            Insets insets3 = insets.getInsets(256);
            kotlin.jvm.internal.o.f(insets3, "getInsets(...)");
            insets2 = Insets.max(insets2, insets3);
            kotlin.jvm.internal.o.f(insets2, "max(...)");
            zIsVisible = zIsVisible || insets.isVisible(256);
        }
        boolean z16 = zIsVisible;
        Insets insets4 = insets2;
        Insets insets5 = insets.getInsets(WindowInsets.Type.navigationBars());
        kotlin.jvm.internal.o.f(insets5, "getInsets(...)");
        Insets insetsMax = Insets.max(Insets.subtract(insets4, insets5), Insets.NONE);
        kotlin.jvm.internal.o.f(insetsMax, "max(...)");
        int i16 = insetsMax.bottom - insetsMax.top;
        Boolean boolValueOf = Boolean.valueOf(insets.isVisible(WindowInsets.Type.ime()));
        Integer numValueOf = Integer.valueOf(i16);
        Activity activity = this.f27654d;
        Set set = f.f27672a;
        rc.c.c("LiteApp.KeyBoardHeightProviderUtil", "onApplyWindowInsets %s, %s, %s ,%s , %s, %s ,%s", insets4, boolValueOf, numValueOf, activity, v16, insets, 1);
        Set set2 = f.f27672a;
        Iterator it = f.f27672a.iterator();
        while (it.hasNext()) {
            j jVar = (j) ((b) it.next());
            jVar.getClass();
            rc.c.c("LiteApp.KeyboardHeightProvider", "onNotifyKeyBoardHeightChange() called with: height = [" + i16 + "], isShow = [" + z16 + "]", new Object[0]);
            jVar.d(i16, jVar.f27700k ^ true);
        }
        Set set3 = f.f27672a;
        return v16.onApplyWindowInsets(insets);
    }
}
