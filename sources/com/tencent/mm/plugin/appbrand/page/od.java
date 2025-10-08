package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.view.View;

/* loaded from: classes8.dex */
public interface od {
    default View a(Context context, Class cls) {
        return (View) cls.cast(new hn5.b(cls, cls).d(context).f263458b);
    }

    default Context b(Context context, Class cls) {
        return context;
    }
}
