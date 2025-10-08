package com.tencent.mm.plugin.mv.ui.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.view.MusicMvWxRecyclerView;

/* loaded from: classes10.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f142427d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(AppCompatActivity appCompatActivity) {
        super(0);
        this.f142427d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (MusicMvWxRecyclerView) this.f142427d.findViewById(R.id.lqa);
    }
}
