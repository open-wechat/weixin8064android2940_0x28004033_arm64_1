package jp2;

import android.content.Context;
import android.view.View;
import gf5.m4;

/* loaded from: classes9.dex */
public abstract class b {

    /* renamed from: a */
    public final Context f281705a;

    /* renamed from: b */
    public final q f281706b;

    /* renamed from: c */
    public z f281707c;

    public b(Context context, q viewType, z config) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(viewType, "viewType");
        kotlin.jvm.internal.o.g(config, "config");
        this.f281705a = context;
        this.f281706b = viewType;
        this.f281707c = config;
    }

    public final String a() {
        return getClass().toString() + this.f281706b.f281759d;
    }

    public abstract View b(m4 m4Var);
}
