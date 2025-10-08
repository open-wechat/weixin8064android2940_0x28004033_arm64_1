package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.search.FTSSearchView;

/* loaded from: classes9.dex */
public final class gb0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f126447d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb0(AppCompatActivity appCompatActivity) {
        super(0);
        this.f126447d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return new FTSSearchView((Context) this.f126447d, false);
    }
}
