package com.tencent.mm.plugin.appbrand.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class w5 extends tw4.d5 {

    /* renamed from: c, reason: collision with root package name */
    public final Context f85071c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w5(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f85071c = context;
        setContentView(LayoutInflater.from(context).inflate(R.layout.dm_, (ViewGroup) null));
        setAnimationStyle(R.style.f49457y1);
    }
}
