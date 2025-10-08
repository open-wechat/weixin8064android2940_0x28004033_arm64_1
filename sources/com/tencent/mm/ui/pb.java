package com.tencent.mm.ui;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;

/* loaded from: classes8.dex */
public final class pb extends ContextThemeWrapper {

    /* renamed from: a, reason: collision with root package name */
    public LayoutInflater f196350a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb(Context base, int i16) {
        super(base, i16);
        kotlin.jvm.internal.o.g(base, "base");
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        if (!kotlin.jvm.internal.o.b("layout_inflater", name)) {
            return super.getSystemService(name);
        }
        if (this.f196350a == null) {
            Object systemService = super.getSystemService(name);
            this.f196350a = ad.c(systemService instanceof LayoutInflater ? (LayoutInflater) systemService : null);
        }
        return this.f196350a;
    }
}
