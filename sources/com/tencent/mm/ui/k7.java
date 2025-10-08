package com.tencent.mm.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class k7 {

    /* renamed from: a */
    public static final k7 f195861a = new k7();

    /* renamed from: b */
    public static final oh5.g f195862b = oh5.h.a(h7.f195628d);

    /* renamed from: c */
    public static final oh5.g f195863c = oh5.h.a(g7.f195525d);

    public final boolean a() {
        return ((Boolean) ((oh5.n) f195862b).getValue()).booleanValue() || ((Boolean) ((oh5.n) f195863c).getValue()).booleanValue();
    }

    public final View b(Context context, MainTabUI mainTabUI) {
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.doj, (ViewGroup) null);
        viewInflate.setOnClickListener(new i7(context, mainTabUI));
        viewInflate.setOnLongClickListener(new j7(context));
        return viewInflate;
    }
}
