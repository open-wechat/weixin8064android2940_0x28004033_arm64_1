package com.tencent.mm.plugin.mv.ui.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.view.MusicMvLyricView;

/* loaded from: classes3.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f142324d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(AppCompatActivity appCompatActivity) {
        super(0);
        this.f142324d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (MusicMvLyricView) this.f142324d.findViewById(R.id.ggx);
    }
}
