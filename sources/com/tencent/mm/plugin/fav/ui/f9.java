package com.tencent.mm.plugin.fav.ui;

import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class f9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f95256d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9(AppCompatActivity appCompatActivity) {
        super(0);
        this.f95256d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (ListView) this.f95256d.findViewById(R.id.dxy);
    }
}
