package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class h6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f126526d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6(AppCompatActivity appCompatActivity) {
        super(0);
        this.f126526d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return com.tencent.mm.ui.ad.b(this.f126526d).inflate(R.layout.b_y, (ViewGroup) null);
    }
}
