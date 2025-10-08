package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.view.View;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f96231d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str) {
        super(1);
        this.f96231d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (it instanceof TextView) {
            ((TextView) it).setText(this.f96231d);
        }
        return oh5.f0.f319900a;
    }
}
