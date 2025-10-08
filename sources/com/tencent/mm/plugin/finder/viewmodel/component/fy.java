package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class fy extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f126402d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fy(AppCompatActivity appCompatActivity) {
        super(0);
        this.f126402d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return com.tencent.mm.ui.ad.b(this.f126402d).inflate(R.layout.b7u, (ViewGroup) null, false);
    }
}
