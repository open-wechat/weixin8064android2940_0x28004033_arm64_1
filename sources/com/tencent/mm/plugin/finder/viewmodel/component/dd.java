package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;

/* loaded from: classes2.dex */
public final class dd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f126099d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd(AppCompatActivity appCompatActivity) {
        super(0);
        this.f126099d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (FinderLikeDrawer) this.f126099d.findViewById(R.id.edz);
    }
}
