package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes9.dex */
public abstract class b extends qj3.a {

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f146915f;

    /* renamed from: g, reason: collision with root package name */
    public final Context f146916g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ViewGroup parent, z status) {
        super(status, null, 2, null);
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        this.f146915f = parent;
        Context context = parent.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f146916g = context;
    }

    public final View a(int i16) {
        return this.f146915f.findViewById(i16);
    }
}
