package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class fp extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f111825d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fp(Context context) {
        super(0);
        this.f111825d = context;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f111825d;
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity != null) {
            return new com.tencent.mm.plugin.finder.live.viewmodel.s1(appCompatActivity);
        }
        return null;
    }
}
