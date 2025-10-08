package com.tencent.mm.plugin.mv.ui.uic;

import android.widget.CheckBox;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f142521d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(AppCompatActivity appCompatActivity) {
        super(0);
        this.f142521d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (CheckBox) this.f142521d.findViewById(R.id.jdh);
    }
}
