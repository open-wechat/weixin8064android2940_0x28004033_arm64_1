package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;

/* loaded from: classes2.dex */
public final class cd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f125975d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cd(AppCompatActivity appCompatActivity) {
        super(0);
        this.f125975d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (FinderLikeDrawer) this.f125975d.findViewById(R.id.edo);
    }
}
