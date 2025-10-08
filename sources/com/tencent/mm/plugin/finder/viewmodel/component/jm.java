package com.tencent.mm.plugin.finder.viewmodel.component;

import android.graphics.Rect;
import android.widget.TextView;

/* loaded from: classes2.dex */
public final class jm implements bo2.b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f126789d;

    public jm(TextView textView) {
        this.f126789d = textView;
    }

    @Override // bo2.b
    public Rect O1(bo2.q drawer) {
        kotlin.jvm.internal.o.g(drawer, "drawer");
        Rect rect = new Rect();
        this.f126789d.getGlobalVisibleRect(rect);
        return rect;
    }
}
