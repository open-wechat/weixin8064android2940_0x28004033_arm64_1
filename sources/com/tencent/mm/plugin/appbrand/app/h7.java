package com.tencent.mm.plugin.appbrand.app;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import com.tencent.tinker.entry.ApplicationLike;
import java.util.Locale;

/* loaded from: classes6.dex */
public final class h7 extends com.tencent.mm.app.i6 implements sg0.q {
    public static void b() {
        Locale locale = Locale.getDefault(Locale.Category.FORMAT);
        Locale locale2 = Locale.ENGLISH;
        if (locale == locale2) {
            return;
        }
        Locale.setDefault(Locale.Category.FORMAT, locale2);
    }

    @Override // sg0.q
    public void Df(ApplicationLike applicationLike, Configuration configuration) {
        b();
    }

    @Override // sg0.q
    public void H3(ApplicationLike applicationLike, int i16) {
    }

    @Override // sg0.q
    public void H4(ApplicationLike applicationLike) {
    }

    @Override // com.tencent.mm.app.i6, com.tencent.mm.app.h6
    public void onActivityCreated(Activity activity, Bundle bundle) {
        b();
    }

    @Override // com.tencent.mm.app.i6, com.tencent.mm.app.h6
    public void onActivityStarted(Activity activity) {
        b();
    }

    @Override // sg0.q
    public void pc(ApplicationLike applicationLike) {
    }
}
